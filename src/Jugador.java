public class Jugador {
    private String nombre;
    private String nacionalidad;
    private int edad;
    private String[] posicion = {"POR", "DEF", "CTC", "DEL"};
    private boolean lesionado;

    public Jugador(String nombre, String nacionalidad, int edad, String posicion){
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.edad = edad;
        this.posicion = new String[]{posicion};
        this.lesionado  = false;
    }

    //getter
    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public int getEdad() {
        return edad;
    }

    public String[] getPosicion() {
        return posicion;
    }

    public boolean getLesionado() {
        return lesionado;
    }

    //setter
    public void Lesionarse() {
        this.lesionado = true;
    }

    public void Recuperarse() {
        this.lesionado = false;
    }
}
