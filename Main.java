import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Naruto Naruto = new Naruto("Naruto", 20000, 200, "10000");
        Sasuke Sasuke = new Sasuke("Sasuke", 30000, 1500, "5000");
        Sakura Sakura = new Sakura("Sakura", 1000, 800000, "1000");

        ArrayList<Personaje> listaPersonajes = new ArrayList<>();
        listaPersonajes.add(Naruto);
        listaPersonajes.add(Sasuke);
        listaPersonajes.add(Sakura);

        listaPersonajes.forEach(personaje -> {
            personaje.MostrarInformacion();
            personaje.Secreto();
            personaje.Atacar();
            System.out.println("________________");
        });
    }
}