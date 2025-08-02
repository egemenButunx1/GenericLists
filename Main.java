public class Main {
    public static void main(String[] args) {
        MyList<String> liste = new MyList<>();

        liste.add("Ali");
        liste.add("Veli");
        liste.add("Ayşe");
        liste.add("Fatma");

        System.out.println("Liste: " + liste);
        System.out.println("Size: " + liste.size());
        System.out.println("Capacity: " + liste.getCapacity());

        liste.remove(1);
        System.out.println("Veli silindi → " + liste);
        liste.set(1, "Zeynep");
        System.out.println("2. eleman Zeynep oldu → " + liste);

        System.out.println("İçeriyor mu (Ali)? " + liste.contains("Ali"));
        System.out.println("İçeriyor mu (Veli)? " + liste.contains("Veli"));

        MyList<String> altListe = liste.sublist(0, 2);
        System.out.println("Alt Liste: " + altListe);

        liste.clear();
        System.out.println("Liste temizlendi → " + liste);
    }
}
