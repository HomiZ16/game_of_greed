# Game of Greed

## Overview

Game of Greed is a Java-based choice game designed to show how decisions affect outcomes. Its purpose is to give players an interactive way to experience decision-making and consequences while also demonstrating key OOP concepts in action.

### Features

- Multiple interactive scenarios
- Three option choices per scenario
- Different outcomes based on player decisions
- Simple branching path system

### Purpose

This project solves the problem of creating a clear, easy-to-understand example of how object-oriented programming can be used to build flexible, scenario-based applications.

---

## OOP Concepts Applied

### 1. Encapsulation

Encapsulation was applied by restricting direct access to class fields using the `private` access modifier. Classes such as `Player`, `Scenario`, `Choice`, and `Greed` store their data in private variables. Access to these values is controlled through public getter and setter methods. This prevents accidental modification of important game data and ensures that all updates pass through controlled methods.

### 2. Inheritance

Inheritance was implemented through the `Scenario` class and its subclass `JSONScenario`. The child class inherits shared properties and behaviors from the parent class, allowing the program to create multiple scenario types while reusing common logic. This structure reduces code duplication and makes it easier to extend the game with new scenario types.

### 3. Polymorphism

Polymorphism is demonstrated when the program handles different `Scenario` objects using the same reference type. A list of `Scenario` references stores objects of the subclass `JSONScenario`. When methods such as `displayScenario()` or `applyChoice()` are called, Java automatically determines the correct version of the method to execute based on the actual object type at runtime. This allows the game to support different scenario behaviors without modifying the main game logic.

### 4. Abstraction

Abstraction is applied by designing the `Scenario` class as a high-level representation of a game event. The main game logic interacts only with the `Scenario` type without needing to know the internal implementation details of `JSONScenario`. The `Typewriter` class also abstracts text-display behavior, providing a clean interface for printing text with effects.

---

### Program Structures

Game of Greed/
├── Greed.java # Main game controller
├── Typewriter.java # Text animation utility
├── Scenario (Abstract Class) # Base class for all scenarios
├── JSONScenario.java # Scenario implementation
├── Player.java # Player stats management
└── Choice.java # Individual choice data

Greed: Main entry point, manages game flow and user interaction

Typewriter: Handles text display with optional typing animation

Player: Stores and manages Greed, Morality, and Money stats

Scenario: Abstract base class for all moral dilemmas

JSONScenario: Concrete implementation loading scenarios from embedded data

Choice: Represents individual options within scenarios

### Project structure

```
Game of Greed/
├── Greed.java          # Main game controller (entry point)
├── Typewriter.java     # Text animation utility
├── Scenario.java       # Abstract base class for scenarios
├── JSONScenario.java   # Scenario implementation (loads data)
├── Player.java         # Player stats: Greed, Morality, Money
└── Choice.java         # Choices and their effects
```

Notes:

- Each Java file lives in the project root and uses OOP principles (encapsulation, inheritance, polymorphism).
- Add more scenario types by subclassing Scenario.

---

### How to run the program

Requirements

- Java Development Kit (JDK) 8 or newer
- javac and java must be on your PATH

Windows (Command Prompt or PowerShell)

1. Open a terminal and navigate to the project folder:
   ```
   cd "C:\Users\YourName\Downloads\Game Of Greed"
   ```
2. Compile the Java sources:
   ```
   javac *.java
   ```
3. Run the game:
   ```
   java Greed
   ```

Notes and tips

- If you prefer to compile specific files:
  ```
  javac Typewriter.java Greed.java
  ```
- If you see "javac" not found, install the JDK and add it to your PATH or set JAVA_HOME.
- Use an IDE (IntelliJ or VS Code + Java extension) for easier editing and running.

### Screenshots

Multiple images (gallery):

<p align="center">
  <img src="assets/SO1.png" alt="Screen 1" width="400" />
  <img src="assets/SO2.png" alt="Screen 2" width="400" />
  <img src="assets/SO3.png" alt="Screen 2" width="400" />
</p>

## Contributors

This project was collaboratively developed by:

- **Zedrick Tubig**
- **Raymark Atienza**
- **Adrian Wil Virgino**

We worked together with dedication and creativity to ensure that the concepts, design, and implementation of this game reflect innovation and meaningful gameplay. Each member contributed their skills, insights, and commitment throughout the development process.

---

## Acknowledgments

We would like to extend our sincere gratitude to our instructor, **Ms. Christiana Grace Alib**, for her invaluable guidance, support, and encouragement throughout the duration of this project. Her dedication, expertise, and patience greatly contributed to our understanding of the concepts applied and motivated us to perform to the best of our abilities.

We are genuinely thankful for her continuous support and for providing us with the knowledge and direction necessary to complete this work successfully. Thank you, Ma'am, for your commitment and inspiration.
