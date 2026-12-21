class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        //O(n^2)
        for(i in 0..nums.size-1) {
            for(j in 1..nums.size-1) {
                if(nums[i] + nums[j] == target && i!=j) {
                    return intArrayOf(i, j)
                } 
            }
        }

        return intArrayOf()
    }
}
