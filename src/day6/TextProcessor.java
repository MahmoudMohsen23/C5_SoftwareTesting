package day6;

public class TextProcessor {
    public static void main(String[] args) {
        countAndPrintWords("I Love Route Academy");
        reverseText("Ahmed");
        addSpaces("IloveRouteAcademy");
    }



    public static void countAndPrintWords(String text){
        String [] words = text.split(" ");
        System.out.println("your text contains" +words.length+ " words");
        System.out.println(String.format("Your text contains %d words",words.length));
        for (String word:words){
            System.out.println(word);
        }
    }

    public  static void reverseText(String text){
        for (int i = text.length(); i >=0 ; i--) {
            System.out.print(text.charAt(i));
        }
    }

    public  static void addSpaces(String text){
        StringBuilder modifiedText = new StringBuilder(text);
        for (int i = 1; i < modifiedText.length() ; i++) {
            if(Character.isUpperCase(modifiedText.charAt(i))){
                modifiedText.insert(i," ");
                i++;
            }
        }
        System.out.println(modifiedText);
    }
}
