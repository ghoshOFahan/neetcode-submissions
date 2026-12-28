class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> obj = new HashMap<>();
        for(int i:nums){
            obj.put(i,obj.getOrDefault(i,0)+1);
        }
        // for(Map.Entry<Integer,Integer> entry: obj.entrySet()){
        //int num=entry.getKey();
        //int num=entry.getValue();
        //}
        List<Integer>[] bucket = new List[nums.length+1];
        for(int i:obj.keySet()){
            int freq=obj.get(i);
            if(bucket[freq]==null){
                bucket[freq]=new ArrayList<>();
            }
            bucket[freq].add(i);
        }
        int k1=k;
        int idx=0;
        // ArrayList<Integer> result = new ArrayList<>();
        int result[]= new int[k];
        for(int ele=bucket.length-1;ele>=0;ele--){
            if( bucket[ele]!=null && k1>0){
                for(int num:bucket[ele]){
                    result[idx++]=num;
                k1--;
                }
            }
        }
        return result;
    }
}
