package com.exemplo.scripts;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class TaskManager {
    private static final Path DATA_FILE = Paths.get("tasks.json");
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .enable(SerializationFeature.INDENT_OUTPUT)
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    private static List<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        loadTasks();
        System.out.println("Task Manager - digite 'help' para ver comandos.");
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("> ");
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(" ", 2);
                String command = parts[0].toLowerCase();
                try {
                    switch (command) {
                        case "add" -> {
                            if (parts.length < 2) {
                                System.out.println("Uso: add <descrição>");
                                break;
                            }
                            addTask(parts[1]);
                        }
                        case "list" -> listTasks();
                        case "done" -> markDone(parts.length > 1 ? parts[1] : "");
                        case "delete" -> deleteTask(parts.length > 1 ? parts[1] : "");
                        case "help" -> showHelp();
                        case "exit" -> {
                            saveTasks();
                            System.out.println("Tchau!");
                            return;
                        }
                        default -> System.out.println("Comando desconhecido. Digite 'help'.");
                    }
                } catch (Exception e) {
                    System.err.println("Erro: " + e.getMessage());
                }
            }
        }
    }

    private static void addTask(String description) {
        Task task = new Task(UUID.randomUUID().toString().substring(0, 8), description, false,
                LocalDateTime.now(), null);
        tasks.add(task);
        saveTasks();
        System.out.println("Tarefa adicionada: " + task.getId() + " - " + task.getDescription());
    }

    private static void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Nenhuma tarefa.");
            return;
        }
        tasks.stream()
                .sorted(Comparator.comparing(Task::isDone).thenComparing(Task::getCreatedAt))
                .forEach(t -> System.out.printf("[%s] %s - %s (criada em %s)%n",
                        t.isDone() ? "X" : " ", t.getId(), t.getDescription(),
                        t.getCreatedAt().toString()));
    }

    private static void markDone(String id) {
        Task task = findTask(id);
        if (task == null) {
            System.out.println("Tarefa não encontrada: " + id);
            return;
        }
        task.setDone(true);
        task.setCompletedAt(LocalDateTime.now());
        saveTasks();
        System.out.println("Tarefa concluída: " + task.getId());
    }

    private static void deleteTask(String id) {
        Task task = findTask(id);
        if (task == null) {
            System.out.println("Tarefa não encontrada: " + id);
            return;
        }
        tasks.remove(task);
        saveTasks();
        System.out.println("Tarefa removida: " + id);
    }

    private static Task findTask(String id) {
        return tasks.stream()
                .filter(t -> t.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    private static void showHelp() {
        System.out.println("""
                Comandos disponíveis:
                  add <descrição>   - adiciona nova tarefa
                  list              - lista tarefas
                  done <id>         - conclui tarefa
                  delete <id>       - remove tarefa
                  help              - mostra esta ajuda
                  exit              - salva e sai
                """);
    }

    private static void loadTasks() {
        if (!Files.exists(DATA_FILE)) return;
        try {
            tasks = MAPPER.readValue(Files.readAllBytes(DATA_FILE), new TypeReference<List<Task>>() {});
        } catch (IOException e) {
            System.err.println("Erro ao carregar tasks.json: " + e.getMessage());
            tasks = new ArrayList<>();
        }
    }

    private static void saveTasks() {
        try {
            MAPPER.writeValue(DATA_FILE.toFile(), tasks);
        } catch (IOException e) {
            System.err.println("Erro ao salvar tasks.json: " + e.getMessage());
        }
    }

    public static class Task {
        private String id;
        private String description;
        private boolean done;
        private LocalDateTime createdAt;
        private LocalDateTime completedAt;

        public Task() {}

        public Task(String id, String description, boolean done, LocalDateTime createdAt, LocalDateTime completedAt) {
            this.id = id;
            this.description = description;
            this.done = done;
            this.createdAt = createdAt;
            this.completedAt = completedAt;
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public boolean isDone() { return done; }
        public void setDone(boolean done) { this.done = done; }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
        public LocalDateTime getCompletedAt() { return completedAt; }
        public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
    }
}