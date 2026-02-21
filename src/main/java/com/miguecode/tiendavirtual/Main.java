package com.miguecode.tiendavirtual;

import java.util.Arrays;
import java.util.Scanner;
import java.util.function.Function;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    /*
    Crear un programa que simule una tienda virtual donde los usuarios pueden comprar productos. El programa
    almacenará una lista de productos y sus precios en arrays bidimensionales.
    Se deberá crear un menú principal con 5 opciones, cuando se termine el proceso dentro de una de las opciones se debe
    volver al menú principal para así dar la sensación de que el programa nunca termina:
    Ítems del menú:
    1. Mostrar Catálogo de Productos:
    Se mostrará el catálogo de productos disponibles con sus nombres y precios, previamente ingresados. Ejemplo:
    2. Agregar producto al catálogo: Para agregar un producto al catálogo se tendrá que digitar su nombre y luego su
    precio.
    3. Agregar Productos al Carrito:
    Los usuarios podrán agregar productos a su carrito de compras indicando el número correspondiente al
    producto en el catálogo. Luego se le pedirá la cantidad de productos que desea comprar. Adicionalmente, el
    programa debe permitir que los usuarios agreguen múltiples productos mediante la pregunta: ¿quiere agregar
    otro producto al carrito?, de ser negativa la respuesta volveremos al menú principal.
    4. Ver Resumen del Carrito:
    Los usuarios podrán ver el resumen de su carrito de compras, que incluye los productos agregados, sus precios
    individuales, la cantidad de cada uno y el subtotal(Precio unitario x cantidad).  Además, en la parte de abajo
    mostrará el total de la compra sumando cada uno de los subtotales.
    5. Salir:
    Permite salir y finalizar el programa.
     */

    // Con data de prueba
//    static String[][] products = new String[][] {
//        {"Teclado", "10.25"}, {"Nintendo Switch", "1000.00"}, {"XBOX Series X", "2000.12"}
//    };
    static String[][] products = new String[0][0];
    static Integer[][] cart = new Integer[0][0];
    public static void main() {
        short op;

        System.out.println("---- Bienvenido a tu tienda virtual ----");
        do {
            printMenu();
            op = readFromConsole("Seleccione una opcion: ", Short::parseShort);
            redirectCase(op);
        }while (op != 5);
    }

    public static void redirectCase(short op) {
        switch (op) {
            case 1:
                showProducts();
                break;
            case 2:
                addProduct();
                break;
            case 3:
                addProductsToCart();
                break;
            case 4:
                showCartSummary();
                break;
            case 5:
                System.out.println("---- Ha salido de su tienda virtual ----");
                break;
            default:
                System.out.println("---- Valor incorrecto ----");
        }
    }

    public static void showCartSummary() {
        System.out.printf("%-24sresumen del carrito\n","");
        System.out.println("-----------------------------------------------------------------------");
        System.out.printf("%-30s %-10s %-10s %-10s\n", "Producto", "Valor", "Cantidad", "Subtotal");
        System.out.println("-----------------------------------------------------------------------");
        double total = 0;
        for(Integer[] cartItem: cart) {
            double price = Double.parseDouble(products[cartItem[0]][1]);
            double subtotal = getSubtotal(cartItem[1], price);
            total+=subtotal;
            System.out.printf("%-30s $%-9.2f %-10s $%-10.2f\n", products[cartItem[0]][0], price, cartItem[1], subtotal);
        }
        System.out.println("-----------------------------------------------------------------------");
        System.out.printf("%-52s $%-10.2f\n", "TOTAL:", total);
        System.out.println("-----------------------------------------------------------------------");
    }

    public static double getSubtotal(Integer quantity, double price) {
        return roundPrice(quantity*price, (short) 2);
    }

    public static void addProductsToCart() {
        System.out.println("---- Agregar productos al carritos ----");
        int productIndex, quantity, cartIndex;

        if (products.length == 0) {
            System.out.println("No hay productos registrados");
            return;
        }

        String keyExit = "s";
        do {
            showProducts();
            productIndex = readFromConsole("Ingrese el numero del producto que sea agregar al carrito: ", Integer::parseInt);
            if (productIndex < 1 || productIndex > products.length) {
                System.out.println("Error: Ingrese un numero valido del producto segun el menu anterior");
                continue;
            }
            quantity = readFromConsole("Ingrese la cantidad de productos que sea agregar al carrito: ", Integer::parseInt);
            if (quantity < 1) {
                System.out.println("Error: debe ingresar una cantidad mayor a 0");
                continue;
            }
            cartIndex = existProductIntoCart(productIndex-1);
            if (cartIndex != -1) {
                String resultKey = readFromConsole(
                        "Esta intentando agregar un producto existente en el carrito, realizar esta operación aumentara la cantidad existente. si desea realizar " +
                                "la acción presione la tecla [S], de lo contrario presione cualquier tecla: ",
                        String::toString
                );
                if (!resultKey.equalsIgnoreCase("s")) {
                    continue;
                }
                cart[cartIndex][1]+=quantity;

            } else {
                cartIndex = cart.length;
                cart = cloneArray(cart);
                cart[cartIndex] = new Integer[]{ productIndex-1,  quantity};
            }
            System.out.println("---- Producto agregado correctamente al carrito ----");
            keyExit = readFromConsole(
                    "Si desea agregar otro producto al carrito presione la tecla [S], de lo contrario presione cualquier otra tecla: ",
                    String::toString
            );
        } while (keyExit.equalsIgnoreCase("s"));
    }

    public static int existProductIntoCart(int productIndex) {
        for(int i=0; i<cart.length; i++) {
            if (cart[i][0] == productIndex) {
                return i;
            }
        }
        return -1;
    }

    public static void addProduct() {
        String product;
        double price;
        int length = products.length;
        product = readFromConsole("Ingrese el nombre del producto: ", String::toString);
        price = readFromConsole("Ingrese el precio del producto: ", Double::parseDouble);
        products = cloneArray(products);
        products[length] = new String[]{product,String.valueOf(roundPrice(price, (short) 2))};

        System.out.println("---- Producto agregado correctamente ----");
    }

    public static double roundPrice(double price, short decimals) {
        return Math.round(price * Math.pow(10,decimals)) /Math.pow(10,decimals);
    }

    public static void showProducts() {
        System.out.printf("%-24sCatalogo de productos\n","");

        if (products.length == 0) {
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("Aun no se encuentran productos registrados");
            return;
        }
        System.out.println("-----------------------------------------------------------------------");
        System.out.printf("%-5s %-55s $%-10s\n", "#","Producto", "Valor");
        System.out.println("-----------------------------------------------------------------------");

        for (int i = 0; i < products.length; i++) {
            System.out.printf("%-5s %-55s %-10.2f\n", (i+1),products[i][0], Double.parseDouble(products[i][1]));
        }
    }

    public static void printMenu () {
        System.out.println("\n---- Ingrese la operación a realizar ----");
        System.out.println("1. Mostrar Catálogo de Productos");
        System.out.println("2. Agregar producto al catálogo");
        System.out.println("3. Agregar Productos al Carrito");
        System.out.println("4. Ver Resumen del Carrito");
        System.out.println("5. Salir");
    }

    public static <T>T[][] cloneArray(T[][]array) {
        return Arrays.copyOf(array, array.length + 1);
        //        T [][] newArray = new T[array.length+1][3];
//        if (array.length > 0) {
//            int i = 0;
//            for (T[] data: array) {
//                newArray[i] = data;
//                i++;
//            }
//        }
//        return newArray;
    }

    public static <T> T readFromConsole(String mensaje, Function<String, T> parser) {
        Scanner entrada  = new Scanner(System.in);
        T valor = null;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print(mensaje);
                valor = parser.apply(entrada.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("---- Valor incorrecto, intenta de nuevo ----");
            }
        }
        return valor;
    }
}
