import java.util.Collection;

public class TestPharmacie {
    public static void main(String[] args) {
        DossierPharmacie maPharmacie = new DossierPharmacie("Pharmacie de la Gare");
        System.out.println("--- Ajout de patients ---");
        maPharmacie.nouveauPatient("Alice", new String[]{"Doliprane", "Aspegic"});
        maPharmacie.nouveauPatient("Bob", new String[]{"Doliprane", "Vicks"});
        maPharmacie.nouveauPatient("ALICE", new String[]{"Sirop"}); 
        maPharmacie.affiche();
        System.out.println("\n--- Ajout d'un médicament à Bob ---");
        boolean ok = maPharmacie.ajoutMedicament("bob", "Smecta");
        System.out.println("Ajout réussi ? " + ok);
        maPharmacie.affichePatient("Bob");
        System.out.println("\n--- Patients prenant Doliprane ---");
        Collection<String> quiPrend = maPharmacie.affichePatientAvecMedicament("Doliprane");
        System.out.println(quiPrend);
    }
}
