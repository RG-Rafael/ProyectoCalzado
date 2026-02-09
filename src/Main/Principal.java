package Main;

import Dominio.Zapatos;
import Implementacion.LogicaMetodos;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Hola mundo");
		System.out.println("Tienes un 100");
		// Declarar los objetos
		Zapatos zapato = new Zapatos("Nike", 3500, 27.5f);
		Zapatos zapato2 = new Zapatos("Adidas", 2500, 25);
		Zapatos zapato3 = new Zapatos("Nike", 3500, 26.5f);

		// Instancia de clase --- objeto--- ya se tiene acceso a todo lo que contenga
		// esa clase
		LogicaMetodos imp = new LogicaMetodos();

		// Guardar
		imp.guardar(zapato);
		imp.guardar(zapato2);
		imp.guardar(zapato3);

		// Mostrar
		System.out.println(imp.mostrar());

		// Buscar
		Zapatos zapatoEnco = null;

		zapatoEnco = imp.buscar(1);
		System.out.println("Se encontro el registro" + zapatoEnco);
		
		//Editar
		zapatoEnco= imp.buscar(0);
		System.out.println("Se encontro el zapato para editar"+ zapatoEnco.getMarca());
		
		//Actualizar objeto
		zapatoEnco.setNumero(26);
		zapatoEnco.setPrecio(3000);
		
		//Actualizar en la lista
		imp.editar(0, zapatoEnco);
		
		//Mostrar
		System.out.println(imp.mostrar());
		
		//Eliminar
		imp.eliminar(2);
		
		//Mostrar
		System.out.println(imp.mostrar());
	}

}
