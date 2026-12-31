class Solution {
    public int search(int[] nums, int target) {
        return bSearch(0, nums.length-1, nums, target);                
    }
    public int bSearch(int l, int h, int[] nums, int target) {
        if (l > h) return -1;

        int mid = l+(h-l)/2;

        if (target == nums[mid]) {
            return mid;
        }
        if (target > nums[mid]) {
            return bSearch(mid+1, h, nums, target);
        }
        else {
            return bSearch(l, mid-1, nums, target);
        }
    }
}
