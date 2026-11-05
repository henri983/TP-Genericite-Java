import java.util.Objects;

public abstract class Media {

    private String titre;
    private int anneePublication;

    // Constructeur par défaut
    public Media() {
        this.titre = "Inconnu";
        this.anneePublication = 0;
    }

    // Constructeur paramétré
    public Media(String titre, int anneePublication) {
        this.titre = titre;
        this.anneePublication = anneePublication;
    }

    public String getTitre() {
        return titre;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public abstract String getDescription();

    // Méthode non abstraite
    public void afficherDetails() {
        System.out.println(toString() + " - " + getDescription());
    }

    @Override
    public String toString() {
        return titre + " (" + anneePublication + ")";
    }

    // Permet d'éviter les doublons dans un Set de médias
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Media media = (Media) obj;
        return anneePublication == media.anneePublication
                && Objects.equals(titre, media.titre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), titre, anneePublication);
    }
}
