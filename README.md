<div align="center">

<img src="https://img.shields.io/badge/Produtividade%20%C2%B7%20CLI-F97316?style=for-the-badge" alt="Produtividade · CLI">

# Task Manager

**Gerenciador de tarefas via linha de comando com persistência em JSON.**

[![Java](https://img.shields.io/badge/Java-17-blue)](https://adoptium.net/)
[![Maven](https://img.shields.io/badge/Maven-3.9.6-red)](https://maven.apache.org/)

[Portfólio de ScxttZarek](https://github.com/ScxttZarek) · [Código-fonte](https://github.com/ScxttZarek/task-manager)

</div>

---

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

## 💾 Dados e backup

O arquivo `tasks.json` fica no diretório atual de execução. Para preservar suas tarefas, faça uma cópia dele antes de reinstalar, trocar de pasta ou editar os dados manualmente. Não envie esse arquivo ao GitHub se ele contiver informações pessoais.

Se for exibido um erro de leitura do JSON, interrompa o programa com Ctrl+C sem adicionar, remover ou concluir tarefas e restaure uma cópia válida antes de continuar. O comando `exit` também grava os dados, então evite usá-lo após um erro de carregamento.

## 📄 Licença

MIT

---

<div align="center">Projeto de <a href="https://github.com/ScxttZarek">ScxttZarek</a></div>
