package Interface;
import java.util.List;

import Dominio.Zapatos;

//interface es una plantilla que permite declarar metodos vacios(abstractos)
public interface Metodos {

	// Metodos:
	// 1-- Procedimientos --- no tiene valor de retorno
	// modificadorAcceso void(vacio) nombreProcedi (parametros o argumentos)

	// 2--Funciones --- siempre tienen valor de retorno
	// modificadorAcceso tipoRetorno nombreFuncion(parametros o argumentos)

	public void guardar(Zapatos zapato);
	
	public List<Zapatos> mostrar();
	
	public Zapatos buscar(int indice);
	
	public void editar(int indice, Zapatos zapato);
	
	public void eliminar(int indice);
	
	
}
