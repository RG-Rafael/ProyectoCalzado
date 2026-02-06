package Implementacion;

import java.util.ArrayList;
import java.util.List;

import Dominio.Zapatos;
import Interface.Metodos;

public class LogicaMetodos implements Metodos {

	private List<Zapatos> lista= new ArrayList<Zapatos>();
	
	//Polimorfismo de sobre escritura
	@Override
	public void guardar(Zapatos zapato) {
		// TODO Auto-generated method stub
		lista.add(zapato);

	}

	@Override
	public List<Zapatos> mostrar() {
		// TODO Auto-generated method stub
		List<Zapatos> listaNueva=lista;
		
		return listaNueva;
	}

	@Override
	public Zapatos buscar(int indice) {
		// TODO Auto-generated method stub
		Zapatos zapatoEncontra = lista.get(indice);
		
		return zapatoEncontra;
	}

	@Override
	public void editar(int indice, Zapatos zapato) {
		// TODO Auto-generated method stub
		lista.set(indice, zapato);

	}

	@Override
	public void eliminar(int indice) {
		// TODO Auto-generated method stub
		lista.remove(indice);

	}

}
