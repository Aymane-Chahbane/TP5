package exercice_4;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Capacité de la bibliothèque : ");
        int n = sc.nextInt();
        sc.nextLine();  

        Bibliotheque b = new Bibliotheque(n);

        b.ajouter(new Roman("Les Misérables", "Victor Hugo", 600, 120.0));
        b.ajouter(new Dictionnaire("Larousse", "Français"));

        int choix;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Ajouter document");
            System.out.println("2. Afficher documents");
            System.out.println("3. Supprimer document");
            System.out.println("4. Chercher document");
            System.out.println("5. Afficher auteurs");
            System.out.println("0. Quitter");

            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("Type de document ?");
                    System.out.println("1. Roman");
                    System.out.println("2. Manuel");
                    System.out.println("3. Revue");
                    System.out.println("4. Dictionnaire");
                    int type = sc.nextInt();
                    sc.nextLine();

                    String titre, auteur, niveau, mois, langue;
                    int pages, annee;
                    double prix;

                    switch (type) {

                        case 1:
                            System.out.print("Titre : ");
                            titre = sc.nextLine();
                            System.out.print("Auteur : ");
                            auteur = sc.nextLine();
                            System.out.print("Pages : ");
                            pages = sc.nextInt();
                            System.out.print("Prix : ");
                            prix = sc.nextDouble();
                            sc.nextLine();
                            b.ajouter(new Roman(titre, auteur, pages, prix));
                            break;

                        case 2:
                            System.out.print("Titre : ");
                            titre = sc.nextLine();
                            System.out.print("Auteur : ");
                            auteur = sc.nextLine();
                            System.out.print("Pages : ");
                            pages = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Niveau : ");
                            niveau = sc.nextLine();
                            b.ajouter(new Manuel(titre, auteur, pages, niveau));
                            break;

                        case 3:
                            System.out.print("Titre : ");
                            titre = sc.nextLine();
                            System.out.print("Mois : ");
                            mois = sc.nextLine();
                            System.out.print("Année : ");
                            annee = sc.nextInt();
                            sc.nextLine();
                            b.ajouter(new Revue(titre, mois, annee));
                            break;

                        case 4:
                            System.out.print("Titre : ");
                            titre = sc.nextLine();
                            System.out.print("Langue : ");
                            langue = sc.nextLine();
                            b.ajouter(new Dictionnaire(titre, langue));
                            break;
                    }
                    break;

                case 2:
                    b.afficherDocuments();
                    break;

                case 3:
                    System.out.print("Numéro du document à supprimer : ");
                    int num = sc.nextInt();
                    Document d = b.document(num);
                    if (d != null && b.supprimer(d))
                        System.out.println("Supprimé !");
                    else
                        System.out.println("Document introuvable.");
                    break;

                case 4:
                    System.out.print("Numéro du document à chercher : ");
                    num = sc.nextInt();
                    d = b.document(num);
                    if (d != null)
                        System.out.println(d);
                    else
                        System.out.println("Document introuvable.");
                    break;

                case 5:
                    b.afficherAuteurs();
                    break;
            }

        } while (choix != 0);

        System.out.println("Fin du programme.");
        sc.close();
    }
}