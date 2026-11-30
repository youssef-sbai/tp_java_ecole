package ecole;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant(
            "Ali", "Ben Salah",
            "ali@gmail.com", "E001"
        );

        Etudiant e2 = new Etudiant(
            "Sara", "Trabelsi",
            "sara@gmail.com", "E002"
        );

        e1.ajouterNote(15);
        e1.ajouterNote(17);
        e1.ajouterNote(13);

        e2.ajouterNote(18);
        e2.ajouterNote(16);
        e2.ajouterNote(14);

        Enseignant ens1 = new Enseignant(
            "Mohamed", "Ali",
            "mohamed@gmail.com",
            "Informatique", 20
        );

        Enseignant ens2 = new Enseignant(
            "Amira", "Haddad",
            "amira@gmail.com",
            "Gestion", 18
        );

        Personne[] personnes = {
            e1, e2, ens1, ens2
        };

        for (int i = 0; i < personnes.length; i++) {

            System.out.println("----------------------");

            personnes[i].afficherInfos();
        }
    }
}