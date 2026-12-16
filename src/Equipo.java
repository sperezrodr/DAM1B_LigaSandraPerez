import java.util.Objects;

public class Equipo {
    public final int NUM_MAX_JUGADORES = 22;

    private String nombre;
    private String ciudad;
    private Jugador[] listaJugadores;

    public Equipo(String nombre, String ciudad){
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public int getNumJugadores() {
        for (int i = 0; i < listaJugadores.length; i++) {
            if(listaJugadores[i] == null){ //cuando el cosillo sea null devolverá hasta el índice q ha llegado.
                return i;
            }
        }
        return NUM_MAX_JUGADORES; //si nunca es null es pq está lleno y devuelve el max yya.

//        int count = 0;
//        for (int i = 0; i < listaJugadores.length; i++) {
//            if(listaJugadores[i] != null){
//                count++;
//            }
//        }
//        return count;
    }

    public void mostrarListaJugadores(){
        System.out.println("**********" + getNombre() + "*************************");
        String formatoCabecera = "%-20s %-15s %-15s %-10s";
        String formatoFila = "%-20s %-15s %-15s %-10s";

        System.out.println(String.format(formatoCabecera, "NOMBRE", "POSICIÓN", "NACIONALIDAD", "LESIONADO"));

        for(Jugador jugador : listaJugadores){
            if (jugador != null) {
                System.out.println(String.format(formatoFila,
                        jugador.getNombre(),
                        jugador.getPosicion(),
                        jugador.getNacionalidad(),
                        jugador.getLesionado()));
            }
        }
        System.out.println("*********************************************************");
    }

    public void adquirirJugador(Jugador jugador){
        int indice = getNumJugadores();
        if (indice ==  NUM_MAX_JUGADORES) {
            System.out.println("El equipo está lleno.");
        }else {
            listaJugadores[indice] = jugador;
        }

        //no haría falta repetir t0d0 pq yasta comprobado en otro mét0do que funcione
//        for (int i = 0; i < listaJugadores.length; i++) {
//            if (listaJugadores[i] == null) {
//                listaJugadores[i] = jugador;
//            }
//        }
    }

    public void venderJugador(String nombreJugador){
        for (int i = 0; i < listaJugadores.length; i++) {
            if (listaJugadores[i] != null && listaJugadores[i].getNombre().equalsIgnoreCase(nombreJugador)/*Objects.equals(ListaJugadores[i].getNombre(), nombreJugador)*/) { //objeto.equals NO es estático (lista.equals); clase.equals SÍ lo es (String.equals)
                listaJugadores[i] = null;
                for (int j = i; j < listaJugadores.length - 1; j++) {
                    listaJugadores[j] = listaJugadores[j + 1];
                }
                listaJugadores[NUM_MAX_JUGADORES - 1] = null;
                //listaJugadores[listaJugadores.length - 1] = null;
            } else if (listaJugadores[i] == null) {
                System.out.println("Jugador no encontrado");
            }
        }
    }

    public void venderJugadorBis(String nombreJugador){
        boolean encontrado = false;
        for (int i = 0; i < getNumJugadores(); i++) {
            if (listaJugadores[i].getNombre().equalsIgnoreCase(nombreJugador)) {
                encontrado = true;
                listaJugadores[i] = null;
                for (int j = i; j < listaJugadores.length - 1; j++) {
                    listaJugadores[j] = listaJugadores[j + 1];
                }
                listaJugadores[NUM_MAX_JUGADORES - 1] = null;
                //listaJugadores[listaJugadores.length - 1] = null;
            } else if (listaJugadores[i] == null) {
                System.out.println("Jugador no encontrado");
            }
        }
        if (!encontrado){
            System.out.println("Jugador no encontrado");
        }
    }
}
