package programs;


public class ReverseString {

    static void main(String[] args) {

        //Using Logical Method

        String name = "Gopinath";
        String reveseName ="";

        for (int i= name.length() -1; i >=0 ; i--){
            reveseName = reveseName+ name.charAt(i);
        }
        System.out.println(reveseName);


        //Using StringBuffer method

        StringBuffer sb = new StringBuffer(name);
        sb.reverse();
        System.out.println(sb);
    }

}
