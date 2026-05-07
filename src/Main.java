//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyProductMap inventario = new MyProductMap();
        inventario.put(10,"Leche",45.30);
        inventario.put(20,"Arroz",27.60);
        inventario.put(3,"Salsa de tomate",20.20);
        inventario.put(15,"Huevos",30.50);
        inventario.put(33,"Manzanas",27.15);

        System.out.println("\nEstado Incial");
        inventario.printAll();

        System.out.println("\nPrueba de busqueda");
        System.out.println("Buscar ID: 33 " + inventario.get(33));
        System.out.println("Buscar ID: 10 " + inventario.get(10));
        System.out.println("Buscar ID: 19 " + inventario.get(19));
        System.out.println("Buscar ID: 25 " + inventario.get(25));

        System.out.println("\nEliminando producto con ID:20");
        inventario.remove(20);

        System.out.println("\nInventario final");
        inventario.printAll();
    }
}
//1. ¿Qué es una colisión?
//    Es cuando dos claves diferentes generan el mismo índice mediante la función hash.
//
// 2. ¿Cómo la resolvió en su implementación?
//    Mediante encadenamiento (chaining), usando una lista (ArrayList) en cada posición del
//    arreglo para guardar múltiples objetos en el mismo índice.
//
// 3. ¿Cuál es la complejidad promedio de búsqueda?
//    Es constante O(1) en promedio, asumiendo una buena distribución de los datos ya que al colocar el tamaño del arreglo su complejidad tanto
//    de espacio como de tiempo es la misma y no cambia.
//
// 4. ¿Qué pasaría si la tabla se llena demasiado?
//    El rendimiento bajaria hacia O(n) porque las listas en cada bucket se harían
//    muy largas, convirtiendo la tabla prácticamente en una búsqueda lineal