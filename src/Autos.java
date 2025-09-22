
public class Autos {
	private String marca;
	private String modelo;
	private float precio;
	private int anio;
	
	public Autos(String marca, String modelo, float precio, int anio) {
		this.marca = marca;
		this.modelo = modelo;
		this.precio = precio;
		this.anio = anio;
	}

	@Override
	public String toString() {
		return "Autos [marca=" + marca + ", modelo=" + modelo + ", precio=" + precio + ", anio=" + anio + "] \n";
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public float getPrecio() {
		return precio;
	}

	public void setPrecio(float precio) {
		this.precio = precio;
	}

	public int getAnio() {
		return anio;
	}

	public void setAnio(int anio) {
		this.anio = anio;
	}
}
