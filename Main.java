/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author ANGEL
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Tarea> listaTareas = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n   MENU  ");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Ver tareas");
            System.out.println("3. Eliminar tarea");
            System.out.println("4. Buscar tarea");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");
            String opcion = in.nextLine();

            switch (opcion) {
                case "1":
                    System.out.print("Título: ");
                    String titulo = in.nextLine();
                    System.out.print("Descripción: ");
                    String descripcion = in.nextLine();
                    listaTareas.add(new Tarea(titulo, descripcion));
                    System.out.println(" Tarea agregada.");
                    break;

                case "2":
                    System.out.println("\n Lista de tareas:");
                    if (listaTareas.isEmpty()) {
                        System.out.println("No hay tareas.");
                    } else {
                        for (int i = 0; i < listaTareas.size(); i++) {
                            System.out.println((i +1) +". " + listaTareas.get(i));
                        }
                    }
                    break;

                case "3":
                    System.out.print("Ingresa el índice de la tarea a eliminar: ");
                    try {
                        int indice = Integer.parseInt(in.nextLine());
                        if (indice >= 0 && indice < listaTareas.size()) {
                            listaTareas.remove(indice);
                            System.out.println(" Tarea eliminada.");
                        } else {
                            System.out.println("️ Índice fuera de rango.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("️ Debes ingresar un número.");
                    }
                    break;

                case "4":
                    System.out.print("Palabra clave: ");
                    String clave = in.nextLine().toLowerCase();
                    boolean encontrada = false;
                    for (Tarea tarea : listaTareas) {
                        if (tarea.getTitulo().toLowerCase().contains(clave) || tarea.getDescripcion().toLowerCase().contains(clave)) {
                            System.out.println(tarea);
                            encontrada = true;
                        }
                    }
                    if (!encontrada) {
                        System.out.println("No se encontró ninguna tarea con esa palabra.");
                    }
                    break;

                case "5":
                    continuar = false;
                    System.out.println(" Hasta luego ");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }

        in.close();
    }
}

