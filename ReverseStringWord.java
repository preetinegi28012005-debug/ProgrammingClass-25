
class ReverseStringWord {
    
    public static void main(String[] args) {
        String s = "My name is Preeti";
        String rev = " ";
        String word = " ";

        for(int i=s.length()-1; i>=0; i--){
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
