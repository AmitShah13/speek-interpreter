# 🗣️ Speek Interpreter

> A custom-built programming language interpreter written in Java — from scratch.

[![Language](https://img.shields.io/badge/Language-Java-orange?style=flat-square&logo=java)](https://www.java.com/)
[![License](https://img.shields.io/badge/License-Open%20Source-blue?style=flat-square)](#)
[![Status](https://img.shields.io/badge/Status-Active%20Development-brightgreen?style=flat-square)](#)
[![Repo Size](https://img.shields.io/badge/Commits-19-informational?style=flat-square)](#)

---

## 📖 What is Speek?

**Speek** is a custom-designed, interpreted programming language — and this repository contains its full interpreter, built from the ground up in Java.

The interpreter takes Speek source code as input and executes it directly, walking through every stage of language processing: from raw text, all the way to running output. This project demonstrates a deep understanding of how programming languages work under the hood — an area that sits at the intersection of computer science fundamentals and practical software engineering.

---

## 🧠 Why This Project Matters

Building a language interpreter from scratch is one of the most comprehensive programming challenges a developer can undertake. It requires solid command of:

- **Compiler theory** — lexing, parsing, abstract syntax trees
- **Object-oriented design** — clean separation of interpreter phases into well-defined modules
- **Data structures & algorithms** — symbol tables, recursive descent parsing, expression evaluation
- **Java proficiency** — leveraging Java's type system and OOP to model a language runtime

This is not a tutorial follow-along — it is an original implementation that reflects genuine problem-solving ability and engineering depth.

---

## ⚙️ How It Works

The Speek interpreter follows the classic pipeline of a language processor:

```
Source Code (.speek)
        │
        ▼
   [ Lexer / Tokenizer ]
   Breaks raw text into meaningful tokens
   (keywords, identifiers, literals, operators)
        │
        ▼
   [ Parser ]
   Builds an Abstract Syntax Tree (AST)
   representing the program's structure
        │
        ▼
   [ Interpreter / Evaluator ]
   Walks the AST and executes
   each node to produce output
```

---

## 🗂️ Project Structure

```
speek-interpreter/
├── src/
│   └── project/          # All Java source files
│       ├── Lexer.java     # Tokenization logic
│       ├── Parser.java    # Grammar and AST construction
│       ├── Interpreter.java  # AST evaluation and execution
│       └── ...            # Supporting classes (tokens, nodes, environments)
├── .gitignore             # IntelliJ IDEA & build artifact exclusions
└── README.md
```

> The project follows a standard Java package layout and is compatible with IntelliJ IDEA and VS Code.

---

## 🚀 Getting Started

### Prerequisites

- **Java JDK 11+** — [Download here](https://adoptium.net/)
- **IntelliJ IDEA** (recommended) or any Java IDE / `javac` on the command line

### Running Locally

**Clone the repository:**
```bash
git clone https://github.com/AmitShah13/speek-interpreter.git
cd speek-interpreter
```

**Compile the project:**
```bash
javac -d out src/project/*.java
```

**Run the interpreter:**
```bash
java -cp out project.Main
```

> You can pass a `.speek` source file as input, or use the interactive REPL mode if available.

---

## 💡 Sample Speek Syntax

```speek
// Variable declaration and output
let name = "World"
print("Hello, " + name)

// Arithmetic
let result = 10 + 5 * 2
print(result)   // → 20

// Conditional
if result > 15 {
    print("Greater!")
} else {
    print("Smaller.")
}
```

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java (100%) |
| Build Environment | IntelliJ IDEA / `javac` |
| Architecture | Multi-phase interpreter (Lexer → Parser → Evaluator) |
| Version Control | Git / GitHub |

---

## 🤝 Contributing

Contributions are welcome! If you'd like to extend the language, add new features, or fix a bug:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m 'Add: your feature description'`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

---

## 👤 Author

**Amit Shah**
- GitHub: [@AmitShah13](https://github.com/AmitShah13)

---

## 📄 License

This project is open-source and available for educational and personal use.

---

<p align="center">Built with curiosity, caffeine, and a love for how languages work ☕</p>
