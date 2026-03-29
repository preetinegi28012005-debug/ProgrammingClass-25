
class ReverseWord {
    
    public static void main(String[] args) {
        String s = "My name is Preeti";
        String rev = " ";
        String word = " ";

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
                if(ch != ' '){
                    word = word + ch;
                }
                else{
                    word = word + ch;
                    rev = word + rev;
                    word = " ";
                } 
        }
        rev = word + rev;

        System.out.println(rev);
    }
}
