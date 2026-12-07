import MedCore.DirectionClinique;
import MedCore.Infirmier;
import MedCore.Medecin;
import MedCore.PersonnelMedical;
import MedCore.Prescripteur;

public class Main {
    public static void main(String[] args) {
        // DirectionClinique directionClinique = new DirectionClinique();

        PersonnelMedical medecin = new Medecin("jsp", "test", "oui", 65, 230);
        PersonnelMedical infirmier = new Infirmier("null", "null", 2, 0, 40);

        DirectionClinique.recruter(Medecin, Infirmier);

        Medecin.emettreOrdonnance("oui", "doliprane");

        Medecin.auditerCertifications();
        Infirmier.auditerCertifications();
    }
}
