/*class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        int maxi = 0;

        for (int i = 0; i < n - maxi; i++) {
            int z = 0;
            int o = 0;

            for (int j = i; j < n; j++) {
                if (nums[j] == 0) {
                    z++;
                } else {
                    o++;
                }

               
                if (z > (n - i) / 2 || o > (n - i) / 2) {
                    break;
                }

                if (z == o) {
                    int current = j - i + 1;
                    maxi = Math.max(maxi, current);
                }
            }
        }

        return maxi;
    }
}*/

class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        int z = 0;
        int o = 0;
        int maxi = 0;

        int[] seen = new int[2 * n + 1];
        seen[n] = 1; // Represents position "before index 0"

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                z++;
            } else {
                o++;
            }

            int diff = (o - z) + n;

            if (seen[diff] > 0) {
                int current = (i + 2) - seen[diff]; // Changed i + 1 to i + 2
                maxi = Math.max(maxi, current);
            } else {
                seen[diff] = i + 2;                 // Changed i + 1 to i + 2
            }
        }

        return maxi;
    }
}

