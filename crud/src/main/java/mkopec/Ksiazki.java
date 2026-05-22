package mkopec;

public class Ksiazki {
    public int id;
    public int id_ksiazki;
    public String autor;
    public String tytul;

    
    public Ksiazki(int id, int id_ksiazki, String autor, String tytul) {
        this.id = id;
        this.id_ksiazki = id_ksiazki;
        this.autor = autor;
        this.tytul = tytul;
    }
    public Ksiazki() {
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getId_ksiazki() {
        return id_ksiazki;
    }
    public void setId_ksiazki(int id_ksiazki) {
        this.id_ksiazki = id_ksiazki;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public String getTytul() {
        return tytul;
    }
    public void setTytul(String tytul) {
        this.tytul = tytul;
    }
    @Override
    public String toString() {
        return "Ksiazki [id=" + id + ", id_ksiazki=" + id_ksiazki + ", autor=" + autor + ", tytul=" + tytul + "]";
    }

    
}
