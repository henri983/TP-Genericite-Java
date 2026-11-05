import java.util.*;
import java.util.function.Predicate;

public class GestionCollections {

    // 1. Afficher une liste générique
    public static <T> void afficherListe(List<T> liste) {

        for (T element : liste) {
            System.out.println(element);
        }
    }

    // 2. Filtrer une liste avec Predicate
    public static <T> List<T> filtrer(
            List<T> liste, Predicate<T> critere) {

        List<T> resultat = new ArrayList<>();

        for (T element : liste) {
            if (critere.test(element)) {
                resultat.add(element);
            }
        }

        return resultat;
    }

    // 3. Copier une collection sans perdre le type
    public static <T> void copierCollection(
            Collection<T> source,
            Collection<T> destination) {

        destination.addAll(source);
    }

    // 4. Comparateur des médias
    public static Comparator<Media> comparateurMedia =
            Comparator.comparingInt(Media::getAnneePublication)
                    .reversed()
                    .thenComparing(Media::getTitre);

    // 5. Comparateur des livres
    public static Comparator<Livre> comparateurLivre =
            Comparator.comparing(Livre::getAuteur)
                    .thenComparing(Media::getTitre);
}
