
package ecole;

public class main {

    public static void main(String[] args) {

        // Creation de deux etudiants
        Etudiant e1 = new Etudiant(
            "Rafrafi", "Nour",
            "nour@gmail.com", "ET001"
        );

        Etudiant e2 = new Etudiant(
            "Ben Ali", "Sara",
            "sara@gmail.com", "ET002"
        );

        // Ajouter les notes
        e1.ajouterNote(15);
        e1.ajouterNote(17);
        e1.ajouterNote(14);

        e2.ajouterNote(12);
        e2.ajouterNote(16);
        e2.ajouterNote(18);

        // Creation de deux enseignants
        Enseignant ens1 = new Enseignant(
            "Trabelsi", "Ahmed",
            "ahmed@gmail.com", "Java", 20
        );

        Enseignant ens2 = new Enseignant(
            "Mansouri", "Leila",
            "leila@gmail.com", "Bases de donnees", 15
        );

        // Tableau polymorphique
        Personne[] personnes = {
            e1, e2, ens1, ens2
        };

        // Parcourir le tableau
        for (Personne p : personnes) {

            System.out.println("\n----------------------");

            p.afficherInfos();
        }
    }
}
