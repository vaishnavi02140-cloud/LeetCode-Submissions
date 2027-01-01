class Solution {
    public int compress(char[] chars) {
        int index = 0;
        char[] ch = new char[chars.length];
        for(int i=0; i<chars.length; i++){
            int count = 1;
            while(i<chars.length-1 && chars[i] == chars[i+1]){
                count++;
                i++;
            }
            ch[index++] = chars[i];
             if(count > 1){
                String s = String.valueOf(count);
                for(int j=0; j<s.length(); j++){
                    ch[index++] = s.charAt(j);
                }
            }
        }
        for(int i=0; i<index; i++){
        chars[i] = ch[i];
        }
        return index;
    }
}