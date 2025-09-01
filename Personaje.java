public class Personaje {
    private String Nombre;
    private Integer Salud;
    private Integer Inteligencia;
    private String Fuerza;

    public Personaje (String Nombre, Integer Salud, Integer Inteligencia, String Fuerza) {
        this.Nombre = Nombre;
        this.Salud = Salud;
        this.Inteligencia = Inteligencia;
        this.Fuerza = Fuerza;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public Integer getSalud() {
        return Salud;
    }

    public void setSalud(Integer Salud) {
        this.Salud = Salud;
    }

    public Integer getInteligencia() {
        return Inteligencia;
    }

    public void setInteligencia(Integer Inteligencia) {
        this.Inteligencia = Inteligencia;
    }

    public String getFuerza() {
        return Fuerza;
    }

    public void setFuerza(String Fuerza) {
        this.Fuerza = Fuerza;
    }

    public void MostrarInformacion() {
        System.out.println("Nombre: " + Nombre);
        System.out.println("Salud: " + Salud);
        System.out.println("Inteligencia: " + Inteligencia);
        System.out.println("Fuerza: " + Fuerza);
    }

    public void Secreto(){
        System.out.println("Di tu secreto.");
    }

    public void Atacar(){
        System.out.println("Ataquen.");
    }
}