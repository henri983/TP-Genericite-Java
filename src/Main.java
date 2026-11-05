
import java.util.*;

public class Main {

    public static void main(String[] args) {

        // ETAPE 1 : CREATION DES MEDIAS

        Livre livre1 = new Livre(
                "Java pour les debutants", 2020,
                "Jean Dupont", 350);

        Livre livre2 = new Livre(
                "Python avance", 2018,
                "Alice Martin", 280);

        Livre livre3 = new Livre(
                "Programmation Java", 2023,
                "Paul Bernard", 420);

        CD cd1 = new CD(
                "Thriller", 1982,
                "Michael Jackson", 42);

        CD cd2 = new CD(
                "Random Access Memories", 2013,
                "Daft Punk", 74);

        // ETAPE 2 : CREATION DES MEMBRES

        Membre membre1 = new Membre("Alice", 1);
        Membre membre2 = new Membre("Ahmed", 2);
        Membre membre3 = new Membre("Paul", 3);

        // ETAPE 3 : COLLECTIONS

        List<Media> mediasDisponibles = new ArrayList<>();

        mediasDisponibles.add(livre1);
        mediasDisponibles.add(livre2);
        mediasDisponibles.add(livre3);
        mediasDisponibles.add(cd1);
        mediasDisponibles.add(cd2);

        Set<Membre> membres = new HashSet<>();

        membres.add(membre1);
        membres.add(membre2);
        membres.add(membre3);

        // Test des doublons
        membres.add(new Membre("Alice", 1));

        // Map des emprunts
        Map<Membre, List<Media>> emprunts = new HashMap<>();

        // Emprunts des membres
        membre1.emprunterMedia(livre1);
        membre1.emprunterMedia(cd1);

        membre2.emprunterMedia(livre2);
        membre2.emprunterMedia(cd2);

        membre3.emprunterMedia(livre3);

        // Association membre / emprunts
        emprunts.put(membre1, membre1.getMediasEmpruntes());
        emprunts.put(membre2, membre2.getMediasEmpruntes());
        emprunts.put(membre3, membre3.getMediasEmpruntes());

        // ETAPE 4 : METHODES GENERIQUES

        System.out.println("\n=== TOUS LES MEDIAS ===");

        GestionCollections.afficherListe(mediasDisponibles);

        // Filtrer les médias après 2010
        System.out.println("\n=== MEDIAS APRES 2010 ===");

        List<Media> mediasRecents =
                GestionCollections.filtrer(
                        mediasDisponibles,
                        m -> m.getAnneePublication() > 2010
                );

        GestionCollections.afficherListe(mediasRecents);

        // Filtrer les membres dont le nom commence par A
        System.out.println("\n=== MEMBRES COMMENCANT PAR A ===");

        List<Membre> membresA =
                GestionCollections.filtrer(
                        new ArrayList<>(membres),
                        m -> m.getNom().startsWith("A")
                );

        GestionCollections.afficherListe(membresA);

        // ETAPE 5 : TRI ET COMPARATEURS

        System.out.println("\n=== MEDIAS TRIES ===");

        mediasDisponibles.sort(
                GestionCollections.comparateurMedia
        );

        GestionCollections.afficherListe(mediasDisponibles);

        // Tri spécifique des livres
        System.out.println("\n=== LIVRES TRIES PAR AUTEUR ===");

        List<Livre> livres = new ArrayList<>();

        for (Media media : mediasDisponibles) {
            if (media instanceof Livre) {
                livres.add((Livre) media);
            }
        }

        livres.sort(GestionCollections.comparateurLivre);

        GestionCollections.afficherListe(livres);

        // ETAPE 6 : DEFIS AVANCES

        // 1. Copier une collection
        System.out.println("\n=== COPIE DES MEDIAS ===");

        List<Media> copieMedias = new ArrayList<>();

        GestionCollections.copierCollection(
                mediasDisponibles, copieMedias
        );

        GestionCollections.afficherListe(copieMedias);

        // 2. Recuperer tous les medias empruntes
        System.out.println("\n=== MEDIAS EMPRUNTES SANS DOUBLONS ===");

        Set<Media> tousLesEmprunts = new HashSet<>();

        for (Map.Entry<Membre, List<Media>> entree
                : emprunts.entrySet()) {

            tousLesEmprunts.addAll(entree.getValue());
        }

        GestionCollections.afficherListe(
                new ArrayList<>(tousLesEmprunts)
        );

        // 3. Filtrage polymorphe : uniquement les livres
        System.out.println("\n=== FILTRAGE POLYMORPHE : LIVRES ===");

        List<Media> uniquementLivres =
                GestionCollections.filtrer(
                        mediasDisponibles,
                        m -> m instanceof Livre
                );

        GestionCollections.afficherListe(uniquementLivres);

        // ETAPE 7 : POLYMORPHISME

        System.out.println("\n=== DETAILS DES MEDIAS ===");

        for (Media media : mediasDisponibles) {
            media.afficherDetails();
        }

        // Test de l'interface Empruntable
        System.out.println("\n=== INTERFACE EMPRUNTABLE ===");

        livre1.emprunter();
        cd1.emprunter();

        System.out.println("\n=== FIN DU PROGRAMME ===");
    }
}

