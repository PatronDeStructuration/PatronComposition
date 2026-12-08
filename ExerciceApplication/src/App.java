import Model.Fichier;
import Model.Repertoire;
import Model.Enumeration.TypeElement;

public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("Hello, World!");

        Repertoire racine = new Repertoire("racine");
        Repertoire projet = new Repertoire("projet");
        racine.ajouter(new Fichier("cours.txt", TypeElement.TXT));
        racine.ajouter(projet);
        projet.ajouter(new Fichier("rapport.pdf", TypeElement.PDF));
        projet.ajouter(new Fichier("notes.txt", TypeElement.TXT));
        racine.decrire();
    }
}
