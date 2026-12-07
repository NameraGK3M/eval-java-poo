package MedCore;

import java.util.ArrayList;

public class ServiceHospitalier {
    protected String nomService;
    protected PersonnelMedical p[];

    public ServiceHospitalier(String nomService) {
        this.nomService = nomService;
    }

    public void affecterPersonnel(PersonnelMedical p) {
        ArrayList<String> personnel = new ArrayList<String>();
        personnel.add(nomService);
    }
}
