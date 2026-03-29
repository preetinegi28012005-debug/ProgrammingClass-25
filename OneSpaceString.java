public class OneSpaceString {
    public static void main(String[] args) {

        String str = "Hello    world   Java";
        String result = "";

        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == ' ') {
                result += " ";
                while(i < str.length() && str.charAt(i) == ' ') {
                    i++;
                }
                i--; // adjust index
            } else {
                result += str.charAt(i);
            }
        }

        System.out.println(result);
    }
}