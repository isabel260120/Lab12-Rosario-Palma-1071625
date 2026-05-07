import java.util.ArrayList;

public class MyProductMap {
    private ArrayList<Producto> [] tabla; //arreglo de listas
    private int tamaño=10;

    public MyProductMap() {
        tabla=new ArrayList[tamaño];
        for (int i = 0; i < tamaño; i++) {
            tabla[i]=new ArrayList();
        }
    }

    private int hash(int key) {
        return key % tamaño;
    }

    public void put(int key, String nombre, double precio) {
        int indice=hash(key);
        ArrayList<Producto> bucket= tabla[indice];

        for(Producto p:bucket){
            if(p.getKey()==key){
                p.setNombre(nombre);
                p.setPrecio(precio);
                return;
            }
        }
        Producto nuevo=new Producto(key, nombre, precio);
        bucket.add(nuevo); //manejo de colisiones con encadenamiento
    }
    public boolean containsKey(int key){
        int indice=hash(key);
        ArrayList<Producto> bucket= tabla[indice];
        for(Producto p:bucket){
            if(p.getKey()==key){
                return true;
            }
        }
        return false;
    }
    public String get(int key){
        int indice=hash(key);
        ArrayList<Producto> bucket= tabla[indice];
        for(Producto p:bucket){
            if(p.getKey()==key){
                return p.toString();
            }
        }
        return "No encontrado";
    }

    public void  remove(int key){
        int indice=hash(key);
        ArrayList<Producto> bucket= tabla[indice];
        for(int i=0;i<bucket.size();i++){
            if(bucket.get(i).getKey()==key){
                bucket.remove(i);
                return;
            }
        }
    }

    public void printAll(){
        System.out.println("--Inventario de la tienda--");
        for(int i=0;i<tamaño;i++){
            if(!tabla[i].isEmpty()){
                for(Producto p:tabla[i]){
                    System.out.println(p);
                }
            }
        }
    }
}


