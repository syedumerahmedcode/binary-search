public class Solution {

    public int search(int[] nums, int target) {
        /**
         * We need left and right pointers to keep track of index when we reduce the
         * input in half while checking.
         */
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            /**
             *  
             */
            int middle = left + (right - left) / 2;

            /**
             * Checking conditions
             * nums[middle] == target--> We have found our number so just return the index
             * position.
             * nums[middle] < target--> Given middle pointer is smaller than the target
             */
            if (nums[middle] == target) {
                return middle;
            } else if (nums[middle] < target) {
                /**
                 * Why middle + 1? Because the current middle can also be elemeninated as it
                 * does not contain the answer.
                 */
                left = middle + 1;
            } else {
                /**
                 * Why middle - 1? Same reason as before but now in the other direction.
                 */
                right = middle - 1;
            }
        }

        /**
         * Target not found
         */
        return -1;

    }

}
