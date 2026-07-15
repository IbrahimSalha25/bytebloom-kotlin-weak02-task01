/**
 * File: ContainerParser.kt
 * * ============================================================================
 * JVM Call Stack Operations (Stack Frames Trace):
 * ============================================================================
 * 1. Frame Creation (Push): Every time 'parseRecursive' calls itself,
 * the JVM pauses the current function state and creates a new "Stack Frame"
 * on top of the memory stack. This frame holds the local variables
 * (index, currentToken, depth).
 * * 2. Waiting State: The paused frame cannot finish yet because it must wait
 * for the result of the new recursive call to perform the list addition (+).
 * * 3. Base Case: When 'index' reaches the end of the string, the recursion stops.
 * The top-most active stack frame returns the final list.
 * * 4. Frame Destruction (Pop): As each recursive call finishes, its stack frame
 * is destroyed (popped off the stack), and its result is passed down to the
 * waiting frame below it.
 * * 5. Unwinding: This unwinding process continues until the very first call
 * finishes, adding all lists together, and returns the final flattened list.
 * ============================================================================
 */

// Edge Case 5: Custom Domain Exception for structural mismatch
class UnbalancedContainerException(message: String) : Exception(message)

/**
 * Main function to start the parsing process.
 */
fun parseContainer(input: String): List<String> {
    // Start recursion at index 0, empty token, and depth 0
    return parseRecursive(input, 0, "", 0)
}

/**
 * Pure structural recursive parser.
 * No mutable lists, no regex, no loops.
 */
private fun parseRecursive(input: String, index: Int, currentToken: String, depth: Int): List<String> {

    // Base Case: Reached the end of the string
    if (index >= input.length) {
        // Check for missing closing brackets
        if (depth > 0) {
            throw UnbalancedContainerException("Parsing error: Missing closing bracket ']'")
        }
        return createListIfValid(currentToken)
    }

    val char = input[index]

    return when {
        // Edge Case 1 & 4: Handle spaces and consecutive commas
        char.isWhitespace() || char == ',' -> {
            val foundIds = createListIfValid(currentToken)
            // Recursive call: move to next char, reset token to empty
            foundIds + parseRecursive(input, index + 1, "", depth)
        }

        // Entering a new container
        char == '[' -> {
            val foundIds = createListIfValid(currentToken)
            // Recursive call: increase depth by 1
            foundIds + parseRecursive(input, index + 1, "", depth + 1)
        }

        // Exiting a container
        char == ']' -> {
            // Check for extra closing brackets
            if (depth <= 0) {
                throw UnbalancedContainerException("Parsing error: Extra closing bracket ']' without opening")
            }
            val foundIds = createListIfValid(currentToken)
            // Recursive call: decrease depth by 1
            foundIds + parseRecursive(input, index + 1, "", depth - 1)
        }

        // Normal characters: keep building the current word letter by letter
        else -> {
            parseRecursive(input, index + 1, currentToken + char, depth)
        }
    }
}

/**
 * Helper function to handle Edge Case 2 & 3.
 * Filters out structural noise like 'Crate' or 'Box' and handles empty tokens.
 */
private fun createListIfValid(token: String): List<String> {
    // Only accept tokens that exactly start with "PKG-"
    return if (token.startsWith("PKG-")) {
        listOf(token)
    } else {
        // Returns an empty list which disappears when added to another list
        emptyList()
    }
}