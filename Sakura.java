class Sakura extends Personaje {
    public Sakura(String Nombre, Integer Salud, Integer Inteligencia, String Fuerza) {
        super(Nombre, Salud, Inteligencia, Fuerza);
    }

    @Override
    public void Secreto() {
        System.out.println("No tengo nada soy muy debil :(");
    }

    @Override
    public void Atacar() {
        System.out.println("Golpe Cerezo.");
    }
}