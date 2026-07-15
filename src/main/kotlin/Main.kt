package org.example

import parseContainer
import UnbalancedContainerException

fun main() {
    println("=== Starting Container Parser Tests ===\n")

    // Edge Cases 1 & 2: Whitespace Irregularity and Structural Noise
    val test1 = " Crate [ Box [ PKG-101 ] , PKG-102 ] "
    println("Test 1: Whitespace & Structural Noise")
    println("Input:  $test1")
    println("Output: ${parseContainer(test1)}")
    println("Expected: [PKG-101, PKG-102]\n")
    println("--------------------------------------------------")

    // Edge Case 3: Empty Brackets
    val test2 = "Crate[Box[],PKG-202]"
    println("Test 2: Empty Brackets")
    println("Input:  $test2")
    println("Output: ${parseContainer(test2)}")
    println("Expected: [PKG-202]\n")
    println("--------------------------------------------------")

    // Edge Case 4: Mismatched Elements (Consecutive Commas)
    val test3 = "Container[PKG-301,, , PKG-302]"
    println("Test 3: Mismatched Elements (Consecutive Commas)")
    println("Input:  $test3")
    println("Output: ${parseContainer(test3)}")
    println("Expected: [PKG-301, PKG-302]\n")
    println("--------------------------------------------------")

    // Edge Case 5: Structural Mismatch - Missing Closing Bracket
    val test4 = "Box[PKG-404"
    println("Test 4: Structural Mismatch (Missing Closing Bracket)")
    println("Input:  $test4")
    print("Output: ")
    try {
        parseContainer(test4)
        println("Fail: Should have thrown an exception!")
    } catch (e: UnbalancedContainerException) {
        println("Success! Caught Exception -> ${e.message}")
    }
    println("\n--------------------------------------------------")

    // Edge Case 5: Structural Mismatch - Extra Closing Bracket
    val test5 = "Crate[PKG-500]]"
    println("Test 5: Structural Mismatch (Extra Closing Bracket)")
    println("Input:  $test5")
    print("Output: ")
    try {
        parseContainer(test5)
        println("Fail: Should have thrown an exception!")
    } catch (e: UnbalancedContainerException) {
        println("Success! Caught Exception -> ${e.message}")
    }
    println("\n==================================================")
}