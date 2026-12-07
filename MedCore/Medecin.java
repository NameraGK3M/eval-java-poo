package MedCore;

public class Medecin extends PersonnelMedical implements Prescripteur, Certifiable{
    protected String specialite;
    protected int tauxHoraire;

    public Medecin(String matricule, String nom, String specialite, int tauxHoraire) {
        super(matricule, nom);
        this.specialite = specialite;
        this.tauxHoraire = tauxHoraire;
    }

    public Medecin(String matricule, String nom, String specialite, int tauxHoraire, int heuresTravaillées) {
        super(matricule, nom, heuresTravaillées);
        this.specialite = specialite;
        this.tauxHoraire = tauxHoraire;
    }

    @Override
    public int calculerSalaireMensuel() {
        if (heuresTravaillées >= 160) {
            return heuresTravaillées * tauxHoraire + 500;
        }
        return heuresTravaillées * tauxHoraire;
    }

    @Override
    public String emettreOrdonnance(String nomPatient, String medicament) {
        return "Pour : " + nomPatient + ", il faut : " + medicament;
    }

    @Override
    public boolean verifierConformite() {
        if (heuresTravaillées <= 220) {
            return true;
        }
        return false;
    }

    @Override
    public String renouvelerCertification() {
        return "La conformité est " + verifierConformite();
    }
}
