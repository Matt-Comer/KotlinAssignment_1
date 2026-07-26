package com.raywenderlich.kotlinassignment_1
import android.util.Log
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.raywenderlich.kotlinassignment_1.ui.theme.KotlinAssignment_1Theme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.unit.dp
// Main Activity fore the application.
class MainActivity : ComponentActivity() {

    // Called when yhe app starts.//
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //  Enables edge-to-edge display.
        enableEdgeToEdge()
        // Sets the user interface using the app's theme.
        setContent {
            KotlinAssignment_1Theme {
                // Main screen layout.
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Assignment title.
                    Text(
                        text = "Kotlin Assignment 1",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    // Displays the result for Challenge A.
                    Text(
                        text = "Challenge A: ${calculateTotal(5)}",
                        fontSize = 40.sp
                    )
                    // Displays the result for Challenge B.
                    Text(
                        text = "Challenge B: ${calculateFactorial(5)}",
                        fontSize = 40.sp
                    )
                    // Displays the result for Challenge C.
                    Text(
                        text = "Challenge C: ${calculateFactorialLambda(5)}",
                        fontSize = 40.sp
                    )
                    // Displays the result for Challenge D.
                    Text(
                        text = "Challenge D: ${calculateFactorialRecursive(5)}",
                        fontSize = 40.sp
                    )
                }
            }
        }
    }
    // Challenge A.
    // This function adds all integers from 1 up to the maximum.

    fun calculateTotal(maximumNumber: Int): Int {
        // Variable to store the running total.
        var total = 0
        // Loop through every number from 1 to the maximum number.
        for (number in 1..maximumNumber) {
            // Add the current number to the running total.
            total += number
        }
        // Return the completed total.
        return total
    }

    // Challenge B.
    // This function calculates the factorial of a specified integer using a loop.
    fun calculateFactorial(number: Int): Int {
        // Variable used to store the factorial result.
        var factorial = 1
        // Multiplies each integer from 1 up to the specified number.
        for (currentNumber in 1..number) {
            factorial *= currentNumber
        }
        // Returns the completed factorial result.
        return factorial
    }

    // Challenge C.
    // This lambda function calculates the factorial of a specified integer.
    val calculateFactorialLambda: (Int) -> Int = { number ->
        var factorial = 1
        for (currentNumber in 1..number) {
            factorial *= currentNumber
        }
        factorial
    }

    // Challenge D.
    // This function calculates the factorial using recursion.
    fun calculateFactorialRecursive(number: Int): Int {
        // Stops the function when the number reaches 1.
        if (number <= 1) {
            return 1
        }
        // Calls the function again using the next smaller number.
        return number * calculateFactorialRecursive(number - 1)
    }
}
