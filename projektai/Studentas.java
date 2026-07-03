package projektai;
public class Studentas {
    String vardas;
    int kursas;

    public  Studentas(String v, int k) {
        this.vardas = v;
        this.kursas = k;
    }
    
    public void pristatymas() {
        System.out.println("Sveiki, esu " +  vardas + ", mokausi " + kursas + " kurse.");
    }

    public static void main(String[] args) {
        Studentas mykolas = new Studentas("Mykolas", 1);
        mykolas.pristatymas();
    }
}