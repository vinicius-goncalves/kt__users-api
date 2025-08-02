package utils

import kotlin.random.Random

fun <T> List<T>.randomize(): List<T> {
    val mutableList = this.toMutableList()

    for(i in mutableList.size - 1 downTo 1) {
        val rIdx = Random.nextInt(i + 1)
        val temp = mutableList[i]
        mutableList[i] = mutableList[rIdx]
        mutableList[rIdx] = temp
    }

    return mutableList.shuffled()
}

