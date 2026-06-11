package com.example.c9_102_a1

fun main(){
    val fullName: String = "Wendell Richards"
    val birthday: String = "Sept 16 1985"
    val age = 40
    val address = "5010 Foot Wedge"
    val username = "w.richards"
    val isVerified = false

    println(
        "Hi, My nane is ${fullName} an I am ${age} years old. \n" +
        "My birthday is ${birthday} the party will be at ${address}\n"+
        "Also add me on snapchat, my username is ${username} but only add me if you're verified.\n\n"+
        "My Verification Status: ${isVerified}."

    )
}