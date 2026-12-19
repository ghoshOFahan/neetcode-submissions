class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty()) return "";

        HashMap<Character,Integer> window = new HashMap<>();
        HashMap<Character,Integer> T = new HashMap<>();

        for(int i=0;i<t.length();i++){
            T.put(t.charAt(i),T.getOrDefault(t.charAt(i),0)+1);
        }

        int left=0;
        int count=t.length();
        int matched=0;
        int min=Integer.MAX_VALUE;
        int res[]={0,-1};

        for(int right=0;right<s.length();right++){

            window.put(s.charAt(right),
                window.getOrDefault(s.charAt(right),0)+1);

            if(T.containsKey(s.charAt(right)) &&
               window.get(s.charAt(right))<=T.get(s.charAt(right))){
                matched++;
            }

            while(count==matched){

                if(right-left+1<min){
                    min=right-left+1;
                    res[0]=left;
                    res[1]=right;
                }

                char ch=s.charAt(left);
                window.put(ch,window.get(ch)-1);

                if(T.containsKey(ch) && window.get(ch)<T.get(ch)){
                    matched--;
                }

                left++;
            }
        }

        if(res[1]==-1) return "";
        return s.substring(res[0],res[1]+1);
    }
}