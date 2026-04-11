public class Ksiazka {
    private String tytul;
    private String autor;
    private int liczbaStron;
    private boolean dostepna;

    public Ksiazka(String tytul, String autor, int liczbaStron, boolean dostepna) {
        this.tytul = tytul;
        this.autor = autor;
        this.liczbaStron = liczbaStron;
        this.dostepna = dostepna;
    }

    public void wypiszInfo() {
        System.out.println("Tytuł: " + tytul + ", Autor: " + autor + ", Stron: " + liczbaStron + ", Dostępna: " + dostepna);
    }

    public void wypozycz() {
        if (dostepna) {
            dostepna = false;
        } else {
            System.out.println("Książka jest już wypożyczona.");
        }
    }

    public void zwroc() {
        dostepna = true;
    }

    public String getTytul() {return tytul;}
    public boolean isDostepna() {return dostepna;}
}