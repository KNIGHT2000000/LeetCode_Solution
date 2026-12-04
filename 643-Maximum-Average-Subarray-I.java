class Solution {
    public double findMaxAverage(int[] nums, int k) {
    //Compute sum of the initial window of size k
        int currentSum = 0;
        for (int i = 0; i < k; i++) {
            currentSum += nums[i];
        }
        
        int maxSum = currentSum;
        
        // Slide the window from index k to the end of the array
        for (int i = k; i < nums.length; i++) {
            // Add incoming right element, subtract outgoing left element when you get it 
            currentSum += nums[i] - nums[i - k];
            maxSum = Math.max(maxSum, currentSum);
        }
        return (double) maxSum / k;
    }
}
