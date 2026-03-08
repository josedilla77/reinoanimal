package es.cifpcarlosiii.ed1damdist.tarea4;
/**
 * Representa un mamífero genérico dentro de la jerarquía de animales.
 * Define comportamientos comunes a todos los mamíferos.
 * @author Jose
 * @version 1.0
 */
public class Mamifero extends Animal {

    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}
