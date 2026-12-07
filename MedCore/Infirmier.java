package MedCore;

public class Infirmier extends PersonnelMedical implements Certifiable{
    protected int indiceGrade;
    protected int heuresNuit = 0;

    public Infirmier(String matricule, String nom, int indiceGrade, int heuresNuit) {
        super(matricule, nom);
        this.indiceGrade = indiceGrade;
        this.heuresNuit = heuresNuit;
    }

    public Infirmier(String matricule, String nom, int indiceGrade, int heuresNuit, int heuresTravaillées) {
        super(matricule, nom, heuresTravaillées);
        this.indiceGrade = indiceGrade;
        this.heuresNuit = heuresNuit;
    }

    @Override
    public void enregistrerGarde(int heures) {
        super.enregistrerGarde(heures);
        heuresNuit += 2;
    }

    @Override
    public int calculerSalaireMensuel() {
        return (heuresTravaillées * 22 * indiceGrade) + (heuresNuit * 15);
    }

    @Override
    public boolean verifierConformite() {
        return true;
    }

    @Override
    public String renouvelerCertification() {
        return "La conformité est " + verifierConformite();
    }
}
