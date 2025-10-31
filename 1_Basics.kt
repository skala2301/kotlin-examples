/**
 * You can edit, run, and share this code.
 * play.kotlinlang.org
 * 
 * 
 * Ejercicio 5
*Escriba un procedimiento que dadas dos listas construya otra con los elementos comunes,
*suponiendo que: a) Las listas están desordenadas y la lista resultante debe quedar ordenada. b)
*Las listas están ordenadas y la lista resultante debe mantenerse ordenada.
 */



fun main() {
    val arrayA = arrayOf(2,4,5,1,7,2,8,3,4,1)
    
    
    orderArray(arrayA)
    println(orderArray(arrayA))
    println(printShit())
}

fun orderArray(array: Array<Int> ): Set<Int>{
    val mySet  = sortedSetOf(*array)
    return mySet
}


/*
Use the val keyword when the value doesn't change. 
Use the var keyword when the value can change.
When you define a function, you define the parameters that can be passed to it. 
When you call a function, you pass arguments for the parameters.
*/


fun printShit(): String {
    return "Use the val keyword when the value doesn't change."+
            "\nUse the var keyword when the value can change."+
            "\nWhen you define a function, you define the parameters that can be passed to it."+
            "\nWhen you call a function, you pass arguments for the parameters."   
}