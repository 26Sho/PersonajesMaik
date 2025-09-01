class Sasuke extends Personaje {
    public Sasuke(String Nombre, Integer Salud, Integer Inteligencia, String Fuerza) {
        super(Nombre, Salud, Inteligencia, Fuerza);
    }

    @Override
    public void Secreto() {
        System.out.println("Tengo el Rinnegan.");
    }
    @Override
    public void Atacar() {
        System.out.println("Chidori.");
    }
}