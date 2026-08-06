# AFS — Student Module

The Student module from an academic file system built as a university group project
in Java. The full application serves five roles — Admin, Academic Leader, Lecturer,
and Student — over a shared file-based data store.

This repository contains **only the Student module, which I built**.

## Screens

- **Student Dashboard** — entry point after login, navigation to all student functions
- **Student Profile** — view and edit personal and academic details
- **Register Class** — browse available modules and enrol
- **Results** — view grades and academic performance
- **Comments** — submit feedback on modules and lecturers

Each screen is a Java Swing form built in NetBeans, with a `.java` file holding the
logic and a paired `.form` file describing the layout.

## Implementation notes

Event-driven input handling throughout — key and action listeners validate entries
before they reach the data layer, and navigation between forms preserves the logged-in
student's session.

## Built with

Java · Swing · NetBeans IDE

## Note on scope

This is an extract, not a runnable application. Shared classes (login, data store,
and the other roles' modules) were written by teammates and are not included here.
The code is published to show my own implementation.

---

Built by [Mohammed Nabil Farhan](https://github.com/mnf855807-dev)
