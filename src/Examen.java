public class Examen {
    public int id;
    public String title;
    public Cours cours;
    public int coefficient;

    public Examen(int id, String title, Cours cours, int coefficient) {
        this.id = id;
        this.title = title;
        this.cours = cours;
        this.coefficient = coefficient;
    }
}
