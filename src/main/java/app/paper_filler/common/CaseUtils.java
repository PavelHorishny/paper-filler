package app.paper_filler.common;

import java.util.Locale;

public final class CaseUtils {
    private CaseUtils() {
    }

    public static String applyCase(String latin, String text, int i){
        if(!Character.isUpperCase(text.charAt(i))){
            return latin;
        }
        boolean nextUpper = i + 1 < text.length() && Character.isUpperCase(text.charAt(i + 1));
        boolean prevUpper = i > 0 && Character.isUpperCase(text.charAt(i - 1));
        if(nextUpper || prevUpper){
            return latin.toUpperCase();
        }
        return Character.toUpperCase(latin.charAt(0)) + latin.substring(1);
    }

    public static boolean isApostrophe(char c){
        return c == '\'' || c == '’' || c == 'ʼ' || c == '`';
    }

    public static String capitalize(String text){
        if(text == null || text.isBlank()) return text;

        boolean allUpper = text.equals(text.toUpperCase());
        boolean allLower = text.equals(text.toLowerCase());
        if(!allLower && !allUpper) return text;

        StringBuilder result = new StringBuilder();
        boolean newWord = true;
        for (char c : text.toLowerCase().toCharArray()){
            if(c == ' ' || c == '-'){
                result.append(c);
                newWord = true;
            }else {
                result.append(newWord ? Character.toUpperCase(c) : c );
                newWord = false;
            }
        }
        return result.toString();
    }
}
