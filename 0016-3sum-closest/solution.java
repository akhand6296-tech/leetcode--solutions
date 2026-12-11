class Solution {
    public int threeSumClosest(int[] arr, int target) {
        Arrays.sort(arr);

        int n = arr.length;
        int smallestDiff = Integer.MAX_VALUE;
        int answer = arr[0] + arr[1] + arr[2];

        for (int i = 0; i < n - 2; i++) {

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = arr[i] + arr[left] + arr[right];
                int diff = Math.abs(target - sum);

                if (diff < smallestDiff) {
                    smallestDiff = diff;
                    answer = sum;
                }

                if (sum < target) {
                    left++;
                }
                else if (sum > target) {
                    right--;
                }
                else {
                    return sum; 
                }
            }
        }

        return answer;
    }
}
