import java.util.ArrayList;
import java.util.List;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//coleccion de objetos
		///Como crear un objeto en java: NombreClase nombreObjeto = new Constructor ();
		/*indice 0*/Autos auto = new Autos("Toyota", "Tacoma", 350000, 2025);
		/*indice 1*/Autos auto2 = new Autos("Toyota", "Corolla", 250000, 2023);
		/*indice 2*/Autos auto3 = new Autos("Nissan", "Kicsk", 150000, 2022);
		
		//Declarar lista --- coleccion de elementos, el indice inicia en el 0...no tiene final
		List<Autos> listaAutos = new ArrayList<Autos>();
		
		//Metodos del crud basico: Agregar, Mostrar, Buscar, Editar y Eliminar
		
		//metodo.add(elemento)
		listaAutos.add(auto);
		listaAutos.add(auto2);
		listaAutos.add(auto3);
		
		//Mostrar
		System.out.println(listaAutos);
		
		//Buscar .get(indice)
		Autos autoEncontrad = null; //Reserva de espacio en memoria
		autoEncontrad = listaAutos.get(2);
		System.out.println("Se encontro "+autoEncontrad);
		
		//Para editar primero hay que buscar
		autoEncontrad = listaAutos.get(1);
		System.out.println("Se encontro el registro a editar "+ autoEncontrad.getMarca());
		
		//Actualizacion
		autoEncontrad.setMarca("Dodge");
		autoEncontrad.setModelo("Attitud");
		
		//Mostrar
		System.out.println(listaAutos);
		
		//Eliminar .remove(indice)
		listaAutos.remove(0);
		
		//Mostrar
		System.out.println(listaAutos);
		
	}

}
