class Solution {
    public int[] sortArray(int[] nums) {
    quickSort(nums, 0, nums.length - 1);
    return nums;
}

private void quickSort(int[] nums, int lo, int hi) {
    if (lo >= hi) {
        return;
    }
    int r = lo + (int) (Math.random() * (hi - lo + 1));
    int t = nums[lo];
    nums[lo] = nums[r];
    nums[r] = t;

    int pivot = nums[lo];
    int i = lo;
    int j = hi + 1;
    while (true) {
        do { i++; } while (i <= hi && nums[i] < pivot);
        do { j--; } while (nums[j] > pivot);
        if (i >= j) {
            break;
        }
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    int temp = nums[lo];     // put the pivot in its final place
    nums[lo] = nums[j];
    nums[j] = temp;

    quickSort(nums, lo, j - 1);
    quickSort(nums, j + 1, hi);
}
}
