class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        var outputArray = intArrayOf()

        //O(n^2)
        loop@ for(i in 0..nums.size-1) {
            for(j in 1..nums.size-1) {
                if(nums[i] + nums[j] == target && i!=j) {
                    outputArray = intArrayOf(i, j)
                    break@loop
                } 
            }
        }

        return outputArray
    }
}
