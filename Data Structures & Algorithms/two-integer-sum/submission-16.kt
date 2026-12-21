class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        //O(n^2) brute force solution
        /*for(i in 0..nums.size-1) {
            for(j in 1..nums.size-1) {
                if(nums[i] + nums[j] == target && i!=j) {
                    return intArrayOf(i, j)
                } 
            }
        }*/

        //Sorting + Two Pointer 

        val numsCopy = nums.mapIndexed {index, num -> num to index}.toMutableList()
        println(numsCopy)
        numsCopy.sortBy {it.first}
        println(numsCopy)
        var i = 0
        var j = nums.size-1

        while(i < j) {
            var currSum = numsCopy[i].first + numsCopy[j].first
            if(currSum == target) {
                return intArrayOf(
                    minOf(numsCopy[i].second, numsCopy[j].second),
                    maxOf(numsCopy[i].second, numsCopy[j].second)
                )
            } else if(currSum < target) {
                i++
            } else {
                j--
            }
        }

        return intArrayOf()
    }
}
