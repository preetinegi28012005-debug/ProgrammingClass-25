class StringReverse {
    
    public static void main (String [] args)
    {
        String s = "Preeti";
        String rev = "";

        for(int i=s.length()-1; i>=0; i--){
            char c = s.charAt(i);
            rev = rev +c;
        }
        System.out.print(rev);
    }
}
