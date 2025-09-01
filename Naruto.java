class Naruto extends Personaje {
    public Naruto(String Nombre, Integer Salud, Integer Inteligencia, String Fuerza) {
        super(Nombre, Salud, Inteligencia, Fuerza);
    }

    @Override
    public void Secreto() {
        System.out.println("Modo Sabio de los 6 Caminos.");
    }

    @Override
    public void Atacar() {
        System.out.println("Rasengan.");
    }
}