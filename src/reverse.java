public class reverse {

    public static void reverse(String up,String p) {
        //base condition to reverse the string
        if (up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch= up.charAt(0);
        reverse(up.substring(1),ch+p);
    }

    public static void main(String[] args) {
       //1.  reverse("hello","");

        //2. now reversing the string by using loops
        //String up="hello";
       // String p="";
       // for (int i = up.length()-1; i >=0; i--) {
          //  p= p + up.charAt(i);
        //}
        //System.out.println(p);

        //3. by converting the string to character array
       // String up="hello";
        //char[] array=up.toCharArray();

        //for (int i = array.length-1; i >=0 ; i--) {
          //  System.out.print(array[i]);
        //}

        //4. now by using stringBuilder method
        String up="hello";
        StringBuilder sb= new StringBuilder(up);
        sb.reverse();
        System.out.println(sb);
    }
}
