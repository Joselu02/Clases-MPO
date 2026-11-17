package POO_Fechas;

public class Fecha {
    private int dia;
    private int mes;
    private int anio;

    //Constructores
    public Fecha(){}

    public Fecha(int dia,int mes,int anio){
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    private boolean esBisiesto(){
        boolean bisiesto = false;
        if(anio % 4 == 0 && anio % 100 != 0 || anio % 400 == 0){
            bisiesto = true;
        }

        return bisiesto;
    }
}
