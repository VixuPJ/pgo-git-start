public class Main {
    public static void main(String[] args) {
    
        Ksiazka ksiazka1 = new Ksiazka("Wiedźmin", "Andrzej Sapkowski", 350, true);
        Ksiazka ksiazka2 = new Ksiazka("Lalka", "Bolesław Prus", 680, true);
        Ksiazka ksiazka3 = new Ksiazka("Dziady", "Adam Mickiewicz", 200, false);
        
        System.out.println("Wypisz info: ");
        ksiazka1.wypiszInfo();
        ksiazka2.wypiszInfo();
        ksiazka3.wypiszInfo();
        
        System.out.println("Test wypożyczania książki: ");
        ksiazka1.wypozycz();
        ksiazka1.wypiszInfo();
        
        System.out.println("Drugi test wypożyczenia książki: ");
        ksiazka1.wypozycz();
        
        System.out.println("Test funkcji zwroc: ");
        ksiazka1.zwroc();
        ksiazka1.wypiszInfo();

        // TEST KLASY CZYTELNIK

        Czytelnik czytelnik1 = new Czytelnik("Jan", "Kowalski", "KART-001");
        Czytelnik czytelnik2 = new Czytelnik("Anna", "Nowak", "KART-002");
        
        System.out.println("Dane czytelników:");
        czytelnik1.wypiszDane();
        czytelnik2.wypiszDane();
        
        System.out.println("Test wypozyczenia przez Jana: ");
        czytelnik1.zwiekszLiczbeWypozyczen();
        czytelnik1.zwiekszLiczbeWypozyczen();
        czytelnik1.wypiszDane();
        
        System.out.println("Zwrot ksiazek przez Jana: ");
        czytelnik1.zmniejszLiczbeWypozyczen();
        czytelnik1.wypiszDane(); 
        
        System.out.println("Proba zwrotu ksiazki bez wypozyczenia: ");
        czytelnik2.zmniejszLiczbeWypozyczen();
        czytelnik2.wypiszDane();

        // TEST BIBLIOTEKI
        
        Biblioteka biblioteka = new Biblioteka(5);
        Ksiazka ksiazka = new Ksiazka("Wiedźmin", "Andrzej Sapkowski", 350, true);
        Czytelnik czytelnik = new Czytelnik("Jan", "Kowalski", "KART-001");

        biblioteka.dodajKsiazke(ksiazka);
        System.out.println("Dostepne ksiazki: ");
        biblioteka.wypiszDostepneKsiazki();

        System.out.println("Jan wypozycza ksiazke: ");
        biblioteka.wypozyczKsiazke("Wiedźmin", czytelnik);
        System.out.println("Sprawdzenie dostepnosci po wypozyczeniu: ");
        biblioteka.wypiszDostepneKsiazki(); 

        System.out.println("Jan zwraca ksiazke: ");
        biblioteka.zwrocKsiazke("Wiedźmin", czytelnik);
        
        System.out.println("Ponowne sprawdzenie dostepnosci");
        biblioteka.wypiszDostepneKsiazki();
    }
}
