package app.paper_filler.documents;

import app.paper_filler.config.AppProperties;
import app.paper_filler.form.ClientForm;
import app.paper_filler.translit.TransliterationService;
import com.deepoove.poi.XWPFTemplate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;


@Service
@RequiredArgsConstructor
public class DocumentGenerator {

    private static final Pattern TAG = Pattern.compile("\\{\\{(\\w+)}}");
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final AppProperties properties;
    private final TransliterationService translit;

    private static final DateTimeFormatter MONTH = DateTimeFormatter.ofPattern("MMMM", Locale.forLanguageTag("pl"));

    public byte[] generateZip(ClientForm form,List<String> docIds) throws IOException{
        Map<String,Object> data = buildData(form);

        ByteArrayOutputStream zipBytes = new ByteArrayOutputStream();
        try(ZipOutputStream zip = new ZipOutputStream(zipBytes)){
            for(DocumentDef doc : properties.documents()){
                if(!docIds.contains(doc.id())) continue;

                Path template = properties.templatesDir().resolve(doc.template());
                ByteArrayOutputStream docBytes = new ByteArrayOutputStream();
                try(XWPFTemplate tpl = XWPFTemplate.compile(template.toString()).render(data)){
                    tpl.write(docBytes);
                }

                String name = (doc.outputName() !=null ? fileName(doc.outputName(),data) : doc.id()) + ".docx";
                if (doc.company() != null) {
                    name = doc.company() + "/" + name;
                }
                zip.putNextEntry(new ZipEntry(name));
                zip.write(docBytes.toByteArray());
                zip.closeEntry();
            }
        }
        return zipBytes.toByteArray();
    }

    private String fileName(String pattern, Map<String, Object> data) {
        String name = TAG.matcher(pattern).replaceAll(m->
                Matcher.quoteReplacement(String.valueOf(data.getOrDefault(m.group(1),""))));
        return name.replaceAll("[\\\\/:*?\"<>|]", "_");
    }

    private Map<String,Object> buildData(ClientForm form){
        Map<String, Object> data = new HashMap<>();/*
        data.put("name", form.getName());
        data.put("surname", form.getSurname());
        data.put("fulfilmentDate", formatDate(form.getFulfilmentDate()));
        data.put("location", "Szczecin");
        data.put("pesel", form.getPesel());
        data.put("homeAddress", form.getHomeAddress().shortAddress());
        data.put("localAddress", form.getLocalAddress().shortAddress());
        data.put("viber", text(form.getViber()));
        data.put("tel", text(form.getPhoneNumber()));
        data.put("email", text(form.getEmail()));
        data.put("birthDate", formatDate(form.getBirthDate()));
        data.put("birthPlace", text(form.getBirthPlace()));
        data.put("label", form.getCitizenship().getCountry());
        data.put("series", form.getPassport().getSeries());
        data.put("number", form.getPassport().getNumber());
        data.put("locRegion", form.getLocalAddress().getRegion());
        data.put("homeRegion", form.getHomeAddress().getRegion());
        data.put("locDistrict", form.getLocalAddress().getDistrict());
        data.put("homeDistrict", form.getHomeAddress().getDistrict());
        data.put("locCommune", form.getLocalAddress().getCommune());
        data.put("homeCommune", form.getHomeAddress().getCommune());
        data.put("locStreet", form.getLocalAddress().getStreet());
        data.put("homeStreet", form.getHomeAddress().getStreet());
        data.put("locHouse", form.getLocalAddress().getHouse());
        data.put("homeHouse", form.getHomeAddress().getHouse());
        data.put("locApartment", form.getLocalAddress().getApartment());
        data.put("homeApartment", form.getHomeAddress().getApartment());
        data.put("locPostal", form.getLocalAddress().getPostalCode());
        data.put("homePostal", form.getHomeAddress().getPostalCode());
        //data.put(getTag(TagShortening.LOCAL_CITY,form.getLocalAddress().getCity()), form.getLocalAddress().getCity());
        data.put("lCityLab",getTag(TagShortening.LOCAL_CITY,form.getLocalAddress().getCity()));
        data.put(TagShortening.LOCAL_CITY.tag,form.getLocalAddress().getCity());
        data.put("hCityLab",getTag(TagShortening.HOME_CITY,form.getHomeAddress().getCity()));
        data.put("homeCity", form.getHomeAddress().getCity());
        data.put("taxOffice", form.getTaxOffice() != null ? form.getTaxOffice().getAddress() : "");
        data.put("account", formatAccount(form.getAccount()));
        data.put("schoolName", text(form.getSchoolName()));
        data.put("month", form.getFulfilmentDate().format(MONTH));
        data.put("stanowisko", "magazynier");
        data.put("bank", text(form.getBank()));*/
        collectData(data,form);
        return data;
    }

    private static String text(String value){
        return value == null ? "" : value.strip();
    }

    private static String formatDate(LocalDate date){
        return date == null ? "": date.format(DATE);
    }

    private static String fullName(ClientForm form){
        return (text(form.getName()) + " " + text(form.getSurname())).strip();
    }
    private static String formatAccount(String digits) {
        if(digits == null || digits.length()<2) return text(digits);
        StringBuilder result = new StringBuilder(digits.substring(0,2));
        for(int i = 2; i < digits.length(); i+=4){
            result.append(' ').append(digits,i,Math.min(i+4,digits.length()));
        }
        return result.toString();
    }

    private String getTag(TagShorteningModels tags, String name){
        if(name.length()+tags.full.length()<=tags.maxLength){
            return tags.full;
        }else{
            if(name.length()+tags.shorter.length()<=tags.maxLength){
                return tags.shorter;
            }else {
                return tags.shortest;
            }
        }
    }

    private String getShorts(Tags tag, String value){
        TagShorteningModels model = Arrays.stream(TagShorteningModels.values()).filter(m -> m.tag==tag).findFirst().orElse(null);
        if (model == null) return tag.value;
        //if (value.isEmpty()) return model.full;
        if(value==null || value.length() + model.full.length() < model.maxLength-1){
            return model.full;
        }else {
            if(value.length()+model.shorter.length() < model.maxLength-1){
                return model.shorter;
            }else {
                return model.shortest;
            }
        }
    }

    private void collectData(Map<String, Object> data, ClientForm form){
        for(Tags tag : Tags.values()){
            Object value = switch (tag){
                case NAME -> form.getName();
                case SURNAME -> form.getSurname();
                case FULFILMENT_DATE -> formatDate(form.getFulfilmentDate());
                case LOCATION -> "Szczecin";
                case PESEL -> form.getPesel();
                case HOME_ADDRESS -> form.getHomeAddress().shortAddress();
                case LOCAL_ADDRESS -> form.getLocalAddress().shortAddress();
                case VIBER -> text(form.getViber());
                case PHONE -> text(form.getPhoneNumber());
                case MAIL -> text(form.getEmail());
                case BIRTH_DATE -> formatDate(form.getBirthDate());
                case BIRTH_PLACE -> text(form.getBirthPlace());
                case CITIZENSHIP -> form.getCitizenship().getCountry();
                case PASSPORT_SERIES -> form.getPassport().getSeries();
                case PASSPORT_NUMBER -> form.getPassport().getNumber();
                case HOME_REGION_LABEL -> getShorts(tag,form.getHomeAddress().getRegion());
                case LOCAL_REGION_LABEL -> getShorts(tag,form.getLocalAddress().getRegion());
                case LOCAL_REGION -> form.getLocalAddress().getRegion();
                case HOME_REGION -> form.getHomeAddress().getRegion();
                case LOCAL_DISTRICT_LABEL -> getShorts(tag,form.getLocalAddress().getDistrict());
                case LOCAL_DISTRICT -> form.getLocalAddress().getDistrict();
                case HOME_DISTRICT_LABEL -> getShorts(tag,form.getHomeAddress().getDistrict());
                case HOME_DISTRICT -> form.getHomeAddress().getDistrict();
                case LOCAL_COMMUNE_LABEL -> getShorts(tag,form.getLocalAddress().getCommune());
                case LOCAL_COMMUNE -> form.getLocalAddress().getCommune();
                case HOME_COMMUNE_LABEL -> getShorts(tag,form.getHomeAddress().getCommune());
                case HOME_COMMUNE -> form.getHomeAddress().getCommune();
                case LOCAL_STREET_LABEL -> getShorts(tag,form.getLocalAddress().getStreet());
                case LOCAL_STREET -> form.getLocalAddress().getStreet();
                case HOME_STREET_LABEL -> getShorts(tag,form.getHomeAddress().getStreet());
                case HOME_STREET -> form.getHomeAddress().getStreet();
                case LOCAL_HOUSE -> form.getLocalAddress().getHouse();
                case HOME_HOUSE -> form.getHomeAddress().getHouse();
                case LOCAL_APARTMENT -> form.getLocalAddress().getApartment();
                case HOME_APARTMENT -> form.getHomeAddress().getApartment();
                case LOCAL_POSTAL_CODE -> form.getLocalAddress().getPostalCode();
                case HOME_POSTAL_CODE -> form.getHomeAddress().getPostalCode();
                case LOCAL_CITY_LABEL -> getShorts(tag,form.getLocalAddress().getCity());
                case LOCAL_CITY -> form.getLocalAddress().getCity();
                case HOME_CITY_LABEL -> getShorts(tag,form.getHomeAddress().getCity());
                case HOME_CITY -> form.getHomeAddress().getCity();
                case TAX_OFFICE -> form.getTaxOffice() != null ? form.getTaxOffice().getAddress() : "";
                case BANK_ACCOUNT -> formatAccount(form.getAccount());
                case SCHOOL_NAME -> text(form.getSchoolName());
                case MONTH -> form.getFulfilmentDate().format(MONTH);
                case ROLE -> "magazynier";
                case BANK_NAME -> text(form.getBank());
            };
            data.put(tag.value,value);
        }
    }
}
