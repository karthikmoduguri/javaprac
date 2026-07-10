import java.util.*;
public class firstcode {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        // 1. Remove leading/trailing spaces
        // String res = firstcode(s);
        // System.out.println(res);

        // 2. Convert email to lowercase
        // String res = seccode(s);
        // System.out.println(res);

        // 3. Validate email
        // String res = thirdcode(s);
        // System.out.println(res);

        // 4. Validate Employee ID
        // String res = fourthcode(s);
        // System.out.println(res);

        // 5. Generate Username
        // String res = generateUsername(s);
        // System.out.println(res);

        // 6. Count Words
        // int res = countWords(s);
        // System.out.println(res);

        // 7. Password Strength
        // String res = passwordStrength(s);
        // System.out.println(res);

        // 8. Mask Email
        // String res = maskemail(s);
        // System.out.println(res);

        // 9. Find Duplicate Emails
        // String res = duplicateEmails(s);
        // System.out.println(res);

        // 10. Extract Domain
        // String res = extractdomain(s);
        // System.out.println(res);

        // 11. Count Vowels
        // int res = countVowels(s);
        // System.out.println(res);

        // 12. Count Uppercase / Lowercase / Digits / Special Characters
        // countCharacters(s);

        // 13. Reverse Employee Name
        // String res = reverseName(s);
        // System.out.println(res);

        // 14. Palindrome Check
        // String res = palindrome(s);
        // System.out.println(res);

        // 15. First Non-Repeated Character
        // char res = firstNonRepeated(s);
        // System.out.println(res);

        // 16. Most Frequent Character
        // char res = mostFrequent(s);
        // System.out.println(res);

        // 17. Replace Spaces with Underscores
        // String res = replaceSpaces(s);
        // System.out.println(res);

        // 18. Compare Two Names
        // compareNames();

        // 19. Sort Names
        // sortNames(s);

        // 20. Generate Employee Code
        // String empId = sc.nextLine();
        // String res = employeeCode(s, empId);
        // System.out.println(res);
    }

    public static String firstcode(String s1){
        String s=s1;
        s=s.trim();
        return s;
    }

    public static String  seccode(String s1){

        String mail=s1;
        return  mail.toLowerCase();
    }

    public static String  thirdcode(String s1){

        String mail=s1;
        String regex="^[A-Za-z0-9+._-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if(mail.matches(regex)) return "valid";
        else return "invalid";
    }
    public static String fourthcode(String empId){

        String regex = "^EMP-\\d{4}$";

        if(empId.matches(regex))
            return "Valid";

        return "Invalid";
    }
    public static String generateUsername(String name){

        name = name.trim().toLowerCase();

        return name.replace(" ", ".");
    }
    public static int countWords(String s){

        s = s.trim();

        if(s.isEmpty())
            return 0;

        String words[] = s.split("\\s+");

        return words.length;
    }
    public static String passwordStrength(String password){

        String regex =
                "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";

        if(password.matches(regex))
            return "Strong";

        return "Weak";
    }

    public  static String maskemail(String email){
        int index=email.indexOf('@');
        String username=email.substring(0,index);
        String domain=email.substring(index);
        String firsttwo=email.substring(0,2);
        return firsttwo+"******"+domain;
    }

    public static String duplicateEmails(String s){

        String emails[] = s.split(",");

        HashSet<String> set = new HashSet<>();

        for(String email : emails){

            email = email.trim();

            if(!set.add(email))
                return email;
        }
        return "no duplicates";
    }

    public  static String extractdomain(String email){
        int index=email.indexOf('@');
        return email.substring(index);
        //return domain;
    }
    public static int countVowels(String s){

        int count = 0;

        s = s.toLowerCase();

        for(int i=0;i<s.length();i++){

            char ch = s.charAt(i);

            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
                count++;
        }

        return count;
    }

    //12
    public static void countCharacters(String s){

        int upper=0,lower=0,digit=0,special=0;

        for(int i=0;i<s.length();i++){

            char ch=s.charAt(i);

            if(Character.isUpperCase(ch))
                upper++;

            else if(Character.isLowerCase(ch))
                lower++;

            else if(Character.isDigit(ch))
                digit++;

            else
                special++;
        }

        System.out.println("Uppercase : "+upper);
        System.out.println("Lowercase : "+lower);
        System.out.println("Digits : "+digit);
        System.out.println("Special : "+special);
    }

    //13
    public static String reverseName(String s){

        String rev="";

        for(int i=s.length()-1;i>=0;i--){

            rev += s.charAt(i);
        }

        return rev;
    }
    //14
    public static String palindrome(String s){

        String original=s.toLowerCase();

        String rev="";

        for(int i=original.length()-1;i>=0;i--){

            rev += original.charAt(i);
        }

        if(original.equals(rev))
            return "Palindrome";

        return "Not Palindrome";
    }

    //15
    public static char firstNonRepeated(String s){

        for(int i=0;i<s.length();i++){

            if(s.indexOf(s.charAt(i))==s.lastIndexOf(s.charAt(i)))
                return s.charAt(i);
        }

        return '-';
    }
    //16

    public static char mostFrequent(String s){

        int max=0;
        char ans=' ';

        for(int i=0;i<s.length();i++){

            int count=0;

            for(int j=0;j<s.length();j++){

                if(s.charAt(i)==s.charAt(j))
                    count++;
            }

            if(count>max){

                max=count;
                ans=s.charAt(i);
            }
        }

        return ans;
    }

    //17
    public static String replaceSpaces(String s){

        return s.replace(" ","_");
    }
    //18
    public static void compareNames(){

        String s1="Java";

        String s2=new String("Java");

        System.out.println(s1.equals(s2));

        System.out.println(s1==s2);

    }
    //19
    public static void sortNames(String s){

        String arr[]=s.split(",");

        for(int i=0;i<arr.length;i++)
            arr[i]=arr[i].trim();

        Arrays.sort(arr);

        for(String name:arr)
            System.out.println(name);
    }
    //20
    public static String employeeCode(String name,String empId){

        String words[]=name.trim().split("\\s+");

        String initials="";

        for(String word:words){

            initials += Character.toUpperCase(word.charAt(0));
        }

        String number=empId.substring(empId.indexOf("-")+1);

        return initials+number;
    }


}
