# Task Manager

[![Java](https://img.shields.io/badge/Java-17-blue)](https://adoptium.net/)
[![Maven](https://img.shields.io/badge/Maven-3.9.6-red)](https://maven.apache.org/)

Gerenciador de tarefas via linha de comando com persistência em JSON.

## 🚀 Funcionalidades

- Adicionar, listar, concluir e deletar tarefas
- Persistência automática em `tasks.json`
- Ordenação inteligente (pendentes primeiro)
- IDs curtos gerados automaticamente

## 📦 Como rodar

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.exemplo.scripts.TaskManager"
```

## 🧪 Exemplo de uso

```
> add Estudar Java
Tarefa adicionada: a1b2c3d4 - Estudar Java
> list
[ ] a1b2c3d4 - Estudar Java (criada em 2026-08-15T10:00:00)
> done a1b2c3d4
Tarefa concluída: a1b2c3d4
> exit
```

## 📄 Licença

MIT
