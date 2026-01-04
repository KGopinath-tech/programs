package programs;

public class FirstNonRepeatedCharacter {
    static void main(String[] args) {
        String name = "mama";
        System.out.println("Given String: "+ name);

        for (int i =0; i<name.length();i++){
            boolean unique = false;

            for (int j=0; j< name.length(); j++){
                if (i!=j && name.charAt(i)==name.charAt(j)){
                    unique = true;
                    break;
                }
            }
            if (!unique){
                System.out.println(name.charAt(i));
                break;
            }else {
                System.out.print("No repeated characters found in name: ");
                break;
            }
        }
    }
}
