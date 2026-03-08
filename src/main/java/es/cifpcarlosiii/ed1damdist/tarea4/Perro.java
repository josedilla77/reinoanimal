package es.cifpcarlosiii.ed1damdist.tarea4;
/**
 * Representa un perro, que es un mamífero concreto dentro de la jerarquía de animales.
 * Añade comportamientos específicos como ladrar y gruñir.
 * @author Jose
 * @version 1.0
 */
public class Perro extends Mamifero {

    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }

    String ToString() {
        return this.getNombre();
    }

}
