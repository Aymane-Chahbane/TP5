package exercice_4;

public class Bibliotheque {

    private Document[] documents;
    private int nbDocuments;

    public Bibliotheque(int capacite) {
        documents = new Document[capacite];
        nbDocuments = 0;
    }

    public void afficherDocuments() {
        if (nbDocuments == 0) {
            System.out.println("Aucun document dans la bibliothèque.");
            return;
        }

        for (int i = 0; i < nbDocuments; i++) {
            System.out.println(documents[i]);
        }
    }

    public boolean ajouter(Document doc) {
        if (nbDocuments >= documents.length) {
            return false;
        }
        documents[nbDocuments] = doc;
        nbDocuments++;
        return true;
    }

    public boolean supprimer(Document doc) {
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i].getNumEnreg() == doc.getNumEnreg()) {

                documents[i] = documents[nbDocuments - 1];
                documents[nbDocuments - 1] = null;

                nbDocuments--;
                return true;
            }
        }
        return false;
    }

    public Document document(int numEnreg) {
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i].getNumEnreg() == numEnreg) {
                return documents[i];
            }
        }
        return null;
    }

    public void afficherAuteurs() {
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i] instanceof Livre) {
                Livre l = (Livre) documents[i];
                System.out.println(l.getAuteur());
            }
        }
    }
}