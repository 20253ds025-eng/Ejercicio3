package mx.edu.utez.integradora_poo_2026.model;

public class Contacto {

    private int ID;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String telefonoAlternativo;
    private String correo;
    private String redSoscial;

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getTelefonoAlternativo() {
        return telefonoAlternativo;
    }

    public void setTelefonoAlternativo(String telefonoAlternativo) {
        this.telefonoAlternativo = telefonoAlternativo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getRedSoscial() {
        return redSoscial;
    }

    public void setRedSoscial(String redSoscial) {
        this.redSoscial = redSoscial;
    }

    public String toString() {
        return ID + ',' + nombres + ',' + apellidos + ',' + telefono
                + ',' + telefonoAlternativo + ',' + correo + ',' + redSoscial;
    }

}


