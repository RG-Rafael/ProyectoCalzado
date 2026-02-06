package Dominio;

public class Zapatos {

	private String marca;
	private float precio;
	private float numero;

	public Zapatos(String marca, float precio, float numero) {
		this.marca = marca;
		this.precio = precio;
		this.numero = numero;
	}

	@Override
	public String toString() {
		return "Zapatos [marca=" + marca + ", precio=" + precio + ", numero=" + numero + "]";
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public float getPrecio() {
		return precio;
	}

	public void setPrecio(float precio) {
		this.precio = precio;
	}

	public float getNumero() {
		return numero;
	}

	public void setNumero(float numero) {
		this.numero = numero;
	}

}
