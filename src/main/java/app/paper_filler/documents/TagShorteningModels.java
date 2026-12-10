package app.paper_filler.documents;

import lombok.Getter;

@Getter
public enum TagShorteningModels {
    HOME_CITY("hCityLab","Miejscowość","Mść.","M.",24,Tags.HOME_CITY_LABEL),
    LOCAL_CITY("lCityLab","Miejscowość","Mść.","M.",24, Tags.LOCAL_CITY_LABEL),
    LOCAL_REGION("lRLab", "Województwo", "Woj.", "W.", 24, Tags.LOCAL_REGION_LABEL ),
    HOME_REGION("hRLab","Województwo", "Woj.", "W.", 24, Tags.HOME_REGION_LABEL ),
    HOME_DISTRICT("hDLab","Powiat","Pow.","P.",24,Tags.HOME_DISTRICT_LABEL),
    LOCAL_DISTRICT("lDLab", "Powiat","Pow.","P.",24,Tags.LOCAL_DISTRICT_LABEL),
    HOME_COMMUNE("hCLab","Gmina","Gmn.","G.",24,Tags.HOME_COMMUNE_LABEL),
    LOCAL_COMMUNE("lCLab","Gmina","Gmn.","G.",24,Tags.LOCAL_COMMUNE_LABEL),
    HOME_STREET("hSLab","Ulica","Ul.", "U.", 24, Tags.HOME_STREET_LABEL),
    LOCAL_STREET("lSLab","Ulica","Ul.", "U.", 24, Tags.LOCAL_STREET_LABEL);

final String label;
final String full;
final String shorter;
final String shortest;
final int maxLength;
final Tags tag;

    TagShorteningModels(String label, String full, String shorter, String shortest, int maxLength, Tags tag) {
        this.label = label;
        this.full = full;
        this.shorter = shorter;
        this.shortest = shortest;
        this.maxLength = maxLength;
        this.tag = tag;
    }

public static final TagShorteningModels[] values = new TagShorteningModels[]{HOME_CITY,LOCAL_CITY};


/*    TagShortening shortening(Tags tags){
        return  Arrays.stream(values).filter(t->t.tags.equals(tags)).findFirst()
                ;
    }*/
}
