class Solution {
    public String capitalizeTitle(String str) {
        String words[] = str.split(" ");
        StringBuilder sb = new StringBuilder("");

        for(int i=0; i<words.length; i++){
            if(words[i].length() <= 2){
                sb.append(words[i].toLowerCase());
            } else{
                sb.append(Character.toUpperCase(words[i].charAt(0)));
                for(int j=1; j<words[i].length(); j++){
                    sb.append(Character.toLowerCase(words[i].charAt(j)));
                }
            }
            if(i<words.length-1){
                sb.append(" ");
            }
        }    
        return sb.toString();
    }
}