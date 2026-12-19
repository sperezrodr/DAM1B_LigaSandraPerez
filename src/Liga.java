public class Liga {
    public static final int NUM_MAX_EQUIPOS = 20;

    private String pais;
    private Equipo[] listadoEquipos;

    public Liga(String pais) {
        this.pais = pais;
        this.listadoEquipos = null;
    }

    public void mostrarListadoEquipos(){

    }

    public int getNumEquipos(){
        for (int i = 0; i < listadoEquipos.length - 1; i++) {
            if (listadoEquipos != null) {
                return i;
            }
        }
        return NUM_MAX_EQUIPOS;
    }

    public Equipo getEquipo(String nombreEquipo){
        if(nombreEquipo == null){
            return null;
        }
        for(Equipo equipo : this.listadoEquipos){
            if(equipo.getNombre().equalsIgnoreCase(nombreEquipo)){
                return equipo;
            }
        }
        return null;
    }

    public String getPais() {
        return pais;
    }

    public void añadirEquipo(Equipo equipo){
        for (int i = 0; i < listadoEquipos.length; i++) {
            if (listadoEquipos == null) {
                this.listadoEquipos = new Equipo[]{equipo};
            }
        }
    }
}
