class Solution {
    public String reverseVowels(String s) {
        int left = 0;
        int right = s.length()-1;
        char[] arr = s.toCharArray();

        while (left < right) { 
            
            while (left < right && !vowels(arr[left])) {
                left++;
            }
            while (left < right && !vowels(arr[right])) {
                right--;
            }
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        return new String(arr);
    }

    public boolean vowels(char ch){
        if(ch == 'a'|| ch == 'e'|| ch == 'i' || ch=='o'|| ch == 'u'||
            ch == 'A'|| ch == 'E'|| ch == 'I' || ch=='O'|| ch == 'U'){
                return true;
            }
            return false;
    }

}