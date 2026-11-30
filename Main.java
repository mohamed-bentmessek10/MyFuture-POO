public class Main {

    public static void main(String[] args) {

        AgenceMarketing a = new AgenceMarketing("Agence", 5);

        CampagnePub c1 = new CampagnePub("C1", "S2T", 250, "Media");

        CampagnePub c2 = new CampagnePub("C2", "Amaris", 500, "Search");

        c2.estActive(false);

        a.ajouterCampagne(c1);
        a.ajouterCampagne(c2);

        a.afficherToutesLesCampagnes();

        CampagnePub c = a.rechercherPremiereInactive();

        if (c != null)
            System.out.println("Campagne inactive : " + c.id());

        System.out.println("Nombre de campagnes : " + a.compterCampagnesJusquauPlafond(900));
    }
}
