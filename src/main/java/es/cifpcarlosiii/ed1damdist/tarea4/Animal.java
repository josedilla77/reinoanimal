package es.cifpcarlosiii.ed1damdist.tarea4;
/**
 * Representa un animal genérico del que heredarán el resto de animales.
 * Contiene el nombre del animal y métodos comunes como comer, dormir, etc.
 * @autor Jose luis
 * @version 1.0
 */
public class Animal {
    @Override
    public String toString() {
        return "Animal{" +
                "nombre='" + getNombre() + '\'' +
                '}';
    }

    private String nombre;

    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
