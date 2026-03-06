package Problema2;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Paciente {
    //atributos
    private  String nombre;
    private  int edad;
    private String RFC;
    private LocalDate fechaDeNacimiento;
    private List<Consulta> listaDeConsultas;

    //constructor
    public Paciente(String nombre, String RFC, LocalDate fechaDeNacimiento){
        this.nombre=nombre;
        this.edad=edad;
        this.RFC=RFC;
        this.fechaDeNacimiento=fechaDeNacimiento;
        this.listaDeConsultas=new ArrayList<>();
    }

    //metodos
    public void agregarConsulta(Consulta consulta){
        listaDeConsultas.add(consulta);
    }
    public int calcularEdad(){
        int añoActual = LocalDate.now().getYear();
        int añoNacimiento = fechaDeNacimiento.getYear();
        return añoActual - añoNacimiento;
    }
    public List<Consulta> obtenerListaConsultas() {
        return listaDeConsultas;
    }
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
    public LocalDate getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }
    public String getRFC() {
        return RFC;
    }

    //getlistadeconsultas
    public List<Consulta> obtenerListaDeConsultas() {
        return listaDeConsultas;
    }

    @Override
    public String toString() {
        return "Nombre del Paciente: "+nombre+"\n"+"Rfc:"+RFC+"\n"+"Edad: "+calcularEdad()+"años";
    }
}
