package com.example.myspecial.application

import org.junit.Test

// TODO: Create the multiply function with `left` and `right`
fun multiply(left: Int, right: Int = 1) : Int { // making the left in to a set number of that equal to 1 
    return left * right // Make the fuction work 
}

/* fun mutiply(left: int, right: Int = 1) : int { 
return left * right */



class FunctionsTest {

    /* The function only works with >
    
    fun mutiply(left: int, right: Int) : int { 
return left * right */


    @Test
    fun functionCreation() {
        // TODO: print the results of the multiply function
        println(multiply(2, 3)) // But in the Android Studio will show left: to right:

        // TODO: print the results of the multiply function with named
        println(multiply(left = 2, right = 3)) // Another way to do it with a named function
    }

    /* fun mutiply(left: int, right: Int = 1) : int { 
return left * right */

    @Test
    fun functionDefaultValues() {
        // TODO: print the results of the multiply function with defaults
        println(multiply(2))

        // TODO: print the results of the multiply function with named defaults
        println(multiply(left = 2))
    }
}
