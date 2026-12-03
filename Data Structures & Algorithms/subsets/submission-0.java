class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        // [1,2,3] =[[],[1],[2],[1,2]
            List<List<Integer>> result = new ArrayList<>();
            result.add(new ArrayList<>());

            for (int i =0;i<nums.length; i++){

                int size = result.size();
                for (int j=0; j<size; j++){
                    List<Integer> simple = new ArrayList<>(result.get(j));
                    simple.add(nums[i]);
                    result.add(simple);

                }


            }

          return result;


    }
}
