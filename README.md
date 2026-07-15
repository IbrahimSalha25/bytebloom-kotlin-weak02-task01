# The Recursive Container Parser

A Kotlin project that extracts package IDs from nested container strings. This project is built to demonstrate pure structural recursion and functional programming concepts.

## Features
* **Pure Recursion:** Uses functional recursion without `for` or `while` loops.
* **No Mutable State:** Avoids global variables and mutable lists.
* **Edge Case Handling:** * Ignores random spaces and structural noise (like "Crate" or "Box").
    * Safely skips empty brackets `[]` and consecutive commas `, ,`.
    * Throws a custom `UnbalancedContainerException` for missing or extra closing brackets.

## How to Run in IntelliJ IDEA
1. Open the project in **IntelliJ IDEA**.
2. Navigate to `src/main/kotlin/Main.kt`.
3. Click the green **Run** button next to the `fun main()` function.
4. The test cases will execute, and the output will be displayed in the Run window below.