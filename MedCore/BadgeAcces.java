package MedCore;

public class BadgeAcces {
    protected int codeSecurite;
    protected int niveauAcces;

    public BadgeAcces(int codeSecurite, int niveauAcces) {
        this.codeSecurite = codeSecurite;
        this.niveauAcces = niveauAcces;
    }

    public int getCodeSecurite() {
        return codeSecurite;
    }

    public int getNiveauAcces() {
        return niveauAcces;
    }
}
