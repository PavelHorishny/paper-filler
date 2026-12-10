package app.paper_filler.form;

import app.paper_filler.common.CaseUtils;
import app.paper_filler.translit.TransliterationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final TransliterationService transliterationService;
    public Address fillAddress(Address address, Citizenship citizenship) {
    // Address filledAddress = new Address();
    return Address.builder()
        .region(cleanInput(address.getRegion(), citizenship))
        .commune(cleanInput(address.getCity(), citizenship))
        .district(cleanInput(address.getCity(), citizenship))
        .city(cleanInput(address.getCity(), citizenship))
        .street(cleanInput(address.getStreet(), citizenship))
        .house(address.getHouse())
        .apartment(address.getApartment())
        .postalCode(address.getPostalCode())
        .build();
    }

    public Address fillHomeAddress(Address address, Citizenship citizenship) {
        Address filled = new Address();
        if(address.getRegion() != null && !address.getRegion().isEmpty()) filled.setRegion(cleanInput(address.getRegion(), citizenship));
        if(address.getDistrict() != null && !address.getDistrict().isEmpty()){
            filled.setDistrict(cleanInput(address.getDistrict(), citizenship));
        }else {
            filled.setDistrict(cleanInput(address.getCity(), citizenship));
        }
        if(address.getCommune() != null && !address.getCommune().isEmpty()){
            filled.setCommune(cleanInput(address.getCommune(), citizenship));
        }else {
            filled.setCommune(cleanInput(address.getCity(), citizenship));
        }
        if(address.getStreet() != null && !address.getStreet().isEmpty()) filled.setStreet(cleanInput(address.getStreet(), citizenship));
        filled.setHouse(address.getHouse());
        filled.setApartment(address.getApartment());
        filled.setCity(cleanInput(address.getCity(), citizenship));
        filled.setPostalCode(address.getPostalCode());
        return filled;
    }

    public Address fillLocalAddress(Address address) {
        Address filled = new Address();
        if(address.getRegion() != null && !address.getRegion().isEmpty()) {
            filled.setRegion(cleanInput(address.getRegion(), Citizenship.PL));
        }else {
            filled.setRegion("Zachodniopomorskie");
        }
        if(address.getDistrict() != null && !address.getDistrict().isEmpty()){
            filled.setDistrict(cleanInput(address.getDistrict(), Citizenship.PL));
        }else {
            filled.setDistrict(cleanInput(address.getCity(), Citizenship.PL));
        }
        if(address.getCommune() != null && !address.getCommune().isEmpty()){
            filled.setCommune(cleanInput(address.getCommune(), Citizenship.PL));
        }else {
            filled.setCommune(cleanInput(address.getCity(), Citizenship.PL));
        }
        if(address.getStreet() != null && !address.getStreet().isEmpty()) filled.setStreet(cleanInput(address.getStreet(),Citizenship.PL));
        filled.setHouse(address.getHouse()!= null ? address.getHouse() : "");
        filled.setApartment(address.getApartment()!= null ? address.getApartment() : "");
        filled.setCity(cleanInput(address.getCity(),Citizenship.PL));
        filled.setPostalCode(address.getPostalCode()!= null ? address.getPostalCode() : "");
        return filled;
    }

    private String cleanInput(String text, Citizenship citizenship){
        return CaseUtils.capitalize(transliterationService.transliterate(text,citizenship));
    }
}
