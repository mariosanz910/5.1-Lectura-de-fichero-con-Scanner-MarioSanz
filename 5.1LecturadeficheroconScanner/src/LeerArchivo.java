import java.io.*;
import java.util.*;
import java.util.Scanner;

public class LeerArchivo {

    public void leerYMostrar(String nombreArchivo) {
        ArrayList<Producto> lista = new ArrayList<>();
        File f = new File(nombreArchivo);

        if (!f.exists()) {
            System.out.println("El archivo: " + nombreArchivo + " no existe.");
            return;
        }

        System.out.println("Tamaño del archivo: " + f.length() + " bytes");

        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] partes = linea.split(";");

                String categoria = partes[0];
                String nombre = partes[1];
                double precio = Double.parseDouble(partes[2]);
                int stockproductopartes = Integer.parseInt(partes[3]);

                Producto p = new Producto(categoria, nombre, precio, stockproductopartes);
                lista.add(p);
            }
        } catch (FileNotFoundException e) {
                    System.out.println("Error al leer el archivo: " + e.getMessage());
                    return;
        }

        // Mostrar productos y calcular totales
        double sumaPrecios = 0;
        double sumaTotal = 0;

        for (Producto p : lista) {
            p.mostrar();
            sumaPrecios += p.precioproducto;
            sumaTotal += p.precioproducto * p.stockproducto;
        }

        System.out.println();
        System.out.println("Número total de artículos: " + lista.size());

        if (lista.size() > 0) {
            double promedio = sumaPrecios / lista.size();
            System.out.printf("Promedio de precios: %.2f €%n", promedio);
        }

        System.out.printf("Importe total (precio*stock): %.2f €%n", sumaTotal);
    }
}
