package MedCore;

public abstract class PersonnelMedical {

    protected String matricule;
    protected String nom;
    protected int heuresTravaillées;
    protected static int effectifTotal = 0;

    public PersonnelMedical(String matricule, String nom, int heuresTravaillées) {
        this.matricule = matricule;
        this.nom = nom;
        this.heuresTravaillées = heuresTravaillées;
        effectifTotal += 1;
        // BadgeAcces badge = new BadgeAcces();
        // badge.getCodeSecurite();
        // badge.getNiveauAcces();
    }

    public PersonnelMedical(String matricule, String nom) {
        this.matricule = matricule;
        this.nom = nom;
        heuresTravaillées = 0;
        effectifTotal += 1;
    }

    public void enregistrerGarde(int heures) {
        if (heures <=0) {
            System.err.println("Pas bon les heures négatifs ou null");
            return;
        }
        heuresTravaillées += heures;
    }

    public abstract int calculerSalaireMensuel();

    public static int getEffectifTotal() {return effectifTotal;}
}