public class AgenceMarketing {

    String nomAgence;
    CampagnePub[] catalogue;
    int nbCampagnes;

    public AgenceMarketing(String nomAgence, int capaciteMax) {
        this.nomAgence = nomAgence;
        catalogue = new CampagnePub[capaciteMax];
        nbCampagnes = 0;
    }

    public boolean ajouterCampagne(CampagnePub c) {
        if (nbCampagnes < catalogue.length) {
            catalogue[nbCampagnes] = c;
            nbCampagnes++;
            return true;
        } else {
            System.out.println("erreur ");
            return false;
        }
    }

    public CampagnePub rechercherPremiereInactive() {
        int i = 0;

        while (i < nbCampagnes) {

            if (catalogue[i].estActive() == false) {
                return catalogue[i];
            }

            i++;
        }

        return null;
    }

    public int compterCampagnesJusquauPlafond(double plafondTotal) {

        int i = 0;
        int compteur = 0;
        double total = 0;

        if (nbCampagnes == 0) {
            return 0;
        }

        do {

            double cout = catalogue[i].calculerCoutTotal();

            if (total + cout <= plafondTotal) {
                total = total + cout;
                compteur++;
                i++;
            } else {
                break;
            }

        } while (i < nbCampagnes);

        return compteur;
    }

    public void afficherToutesLesCampagnes() {

        for (int i = 0; i < nbCampagnes; i++) {
            catalogue[i].afficher();
        }

    }

}
