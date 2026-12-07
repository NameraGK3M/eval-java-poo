package MedCore;

public class DirectionClinique {
    protected PersonnelMedical p[];

    public DirectionClinique() {}

    public void recruter(PersonnelMedical p) {}

    public int calculerMasseSalariale() {
        return PersonnelMedical.getEffectifTotal() * heuresTravaillées;
    }

    public int calculerMasseSalariale(tauxChargesPatronales) {
        return calculerMasseSalariale() + tauxChargesPatronales;
    }

    public void auditerCertifications() {
        for (PersonnelMedical personnelMedical : p) {
            if (verifierConformite() == false) {
                return renouvelerCertification();
            }
        }
    }
}
