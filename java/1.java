// 1. Majority Element
// Divide and conquer: O(n log n) time, O(log n) stack space.
class Task1 {
    static int majorityElement(int[] nums) {
        return majority(nums, 0, nums.length - 1);
    }

    private static int majority(int[] nums, int left, int right) {
        if (left == right) return nums[left];

        int mid = left + (right - left) / 2;
        int leftCandidate = majority(nums, left, mid);
        int rightCandidate = majority(nums, mid + 1, right);
        if (leftCandidate == rightCandidate) return leftCandidate;

        int leftCount = count(nums, leftCandidate, left, right);
        int rightCount = count(nums, rightCandidate, left, right);
        return leftCount > rightCount ? leftCandidate : rightCandidate;
    }

    private static int count(int[] nums, int value, int left, int right) {
        int count = 0;
        for (int i = left; i <= right; i++) {
            if (nums[i] == value) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(majorityElement(new int[]{3, 2, 3})); // 3
        System.out.println(majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2})); // 2
    }
}
