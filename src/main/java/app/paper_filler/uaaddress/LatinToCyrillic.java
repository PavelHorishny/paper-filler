package app.paper_filler.uaaddress;

public final class LatinToCyrillic {
    private LatinToCyrillic(){}

    private static final String[][] RULES = {
            {"zgh", "зг"}, {"shch", "щ"},
            {"zh", "ж"}, {"kh", "х"}, {"ts", "ц"}, {"ch", "ч"}, {"sh", "ш"},
            {"yu", "ю"}, {"ya", "я"}, {"ye", "є"},
            {"iu", "ю"}, {"ia", "я"}, {"ie", "є"},
            {"a", "а"}, {"b", "б"}, {"v", "в"}, {"h", "г"}, {"g", "ґ"}, {"d", "д"},
            {"e", "е"}, {"z", "з"}, {"y", "и"}, {"i", "і"}, {"k", "к"}, {"l", "л"},
            {"m", "м"}, {"n", "н"}, {"o", "о"}, {"p", "п"}, {"r", "р"}, {"s", "с"},
            {"t", "т"}, {"u", "у"}, {"f", "ф"}
    };

    public static String convert(String latin) {
        String result = latin.toLowerCase();
        for (String[] rule : RULES) {
            result = result.replace(rule[0], rule[1]);
        }
        return result;
    }
}
