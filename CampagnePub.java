
public class CampagnePub {

    String id;
    String NomClient;
    double budgetBase;
    String typeMedia;
    boolean estActive;

    public String id() {
        return id;
    }

    public void id(String id) {
        this.id = id;
    }

    public String NomClient() {
        return NomClient;
    }

    public void nomClient(String nomClient) {
        this.NomClient = nomClient;
    }

    public double budgetBase() {
        return budgetBase;
    }

    public void BudgetBase(double budgetBase) {
        if (budgetBase > 0) {
            this.budgetBase = budgetBase;
        } else {
            System.out.println(" Budget invalide ");
            this.budgetBase = 100.0;
        }
    }

    public String typeMedia() {
        return typeMedia;
    }

    public void typeMedia(String typeMedia) {
        this.typeMedia = typeMedia;
    }

    public boolean estActive() {
        return estActive;
    }

    public void estActive(boolean estActive) {
        this.estActive = estActive;
    }

    public CampagnePub(String id, String nomClient, double budgetBase, String typeMedia) {
        this.id = id;
        this.NomClient = nomClient;
        this.typeMedia = typeMedia;
        this.estActive = true;
        BudgetBase(budgetBase);
    }

    public CampagnePub(String id, String nomClient) {
        this(id, nomClient, 200.00, "social");
    }

    public double calculerCoutTotal() {

        double cout;

        switch (typeMedia) {
            case "Social":
                cout = budgetBase * 1.15;
                break;

            case "Search":
                cout = budgetBase * 1.20;
                break;

            case "Display":
                cout = budgetBase * 1.10;
                break;

            default:
                cout = budgetBase * 1.05;
        }
        return cout;
    }

    public void afficher() {
        System.out.println("Id : " + id +
                "Client : " + NomClient +
                "Media : " + typeMedia +
                "budget de base : " + budgetBase +
                "Cout total: " + calculerCoutTotal() +
                "Active: " + estActive);
    }
}
