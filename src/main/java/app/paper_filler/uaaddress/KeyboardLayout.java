package app.paper_filler.uaaddress;

public final class KeyboardLayout {
    private KeyboardLayout(){}

    private static final String LATIN = "qwertyuiop[]asdfghjkl;'zxcvbnm,.";
    private static final String CYRILLIC = "йцукенгшщзхїфівапролджєячсмитьбю";

    public static String toCyrillic (String text){
        StringBuilder result = new StringBuilder();
        for(char ch : text.toLowerCase().toCharArray()){
            int index = LATIN.indexOf(ch);
            result.append(index>=0 ? CYRILLIC.charAt(index) : ch);
        }
        return result.toString();
    }
}
