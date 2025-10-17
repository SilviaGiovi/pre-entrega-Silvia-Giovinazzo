//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

  static Scanner entrada = new Scanner(System.in);

  public static void main(String[] args) {
    ArrayList<Producto> productosDB = obtenerProductos();
    int opcionUsuario;

    System.out.println("🛒 BIENVENIDOS A TIENDA AMERICA ,su tienda online 🛒");

    menu:
    while (true) {
      mostrarMenu();
      System.out.print("👉 Ingrese una opción: ");

      if (!entrada.hasNextInt()) {
        System.out.println("❌ Opción inválida. Debe ser un número.");
        entrada.nextLine(); // limpiar buffer
        continue;
      }

      opcionUsuario = entrada.nextInt();
      entrada.nextLine(); // limpiar buffer

      switch (opcionUsuario) {
        case 0 -> {
          System.out.println("👋 ¡GRACIAS POR SU COMPRA los esperamos nuevamente.");
          break menu;
        }
        case 1 -> crearProducto(productosDB);
        case 2 -> listarProductos(productosDB);
        case 3 -> buscarProductoPorNombre(productosDB);
        case 4 -> editarProducto(productosDB);
        case 5 -> borrarProducto(productosDB);
        case 6 -> crearPedido(productosDB);
        default -> System.out.println("❌ Opción incorrecta, intente de nuevo.");
      }
    }
  }

  public static void mostrarMenu() {
    System.out.println("\n***************** 📋 MENÚ PRINCIPAL *******************");
    System.out.println(" 0️⃣  - SALIR");
    System.out.println(" 1️⃣  - CREAR Producto");
    System.out.println(" 2️⃣  - LISTAR Productos");
    System.out.println(" 3️⃣  - BUSCAR por Nombre");
    System.out.println(" 4️⃣  - EDITAR Producto");
    System.out.println(" 5️⃣  - BORRAR Producto");
    System.out.println(" 6️⃣  - CREAR Pedido");
    System.out.println("************************************************************");
  }

  // Métodos de crear, listar, buscar, editar, borrar

  public static void crearProducto(ArrayList<Producto> productos) {
    System.out.println("\n🆕 CREAR NUEVO PRODUCTO");
    System.out.print("Ingrese el nombre del nuevo producto: ");
    String nombre = entrada.nextLine().trim();

    if (nombre.isEmpty()) {
      System.out.println("❌ El nombre no puede estar vacío.");
      pausa();
      return;
    }

    System.out.print("Ingrese el precio: ");
    double precio = leerDouble();

    System.out.print("Ingrese el stock: ");
    int stock = leerInt();

    Producto nuevoProducto = new Producto(nombre, precio, stock);
    productos.add(nuevoProducto);

    System.out.println("✅ Producto \"" + nombre + "\" agregado con éxito.");
    pausa();
  }

  public static void listarProductos(ArrayList<Producto> productos) {
    System.out.println("\n📦 LISTA DE PRODUCTOS DISPONIBLES");
    System.out.println("*************************************************************");

    if (productos == null || productos.isEmpty()) {
      System.out.println("⚠️  No hay productos para mostrar.");
    } else {
      int contador = 1;
      for (Producto producto : productos) {
        System.out.printf("%2d️⃣  - %s | Precio: $%.2f | Stock: %d%n",
            contador++, producto.getNombre(), producto.getPrecio(), producto.getStock());
      }
    }

    System.out.println("*****************************************************************");
    pausa();
  }

  public static void buscarProductoPorNombre(ArrayList<Producto> productos) {
    System.out.println("\n🔍 BÚSQUEDA DE PRODUCTO");
    System.out.print("Ingrese parte del nombre a buscar: ");
    String busqueda = entrada.nextLine();
    ArrayList<Producto> encontrados = new ArrayList<>();

    for (Producto producto : productos) {
      if (producto.getNombre().toLowerCase().contains(busqueda.toLowerCase())) {
        encontrados.add(producto);
      }
    }

    if (encontrados.isEmpty()) {
      System.out.println("❌ No se encontraron productos que coincidan.");
    } else {
      listarProductos(encontrados);
    }
    pausa();
  }

  public static void editarProducto(ArrayList<Producto> productos) {
    System.out.println("\n✏️ EDITAR PRODUCTO");
    listarProductos(productos);
    System.out.print("Ingrese el número del producto a editar: ");

    int index = leerInt();

    if (index < 1 || index > productos.size()) {
      System.out.println("❌ Número fuera de rango.");
      pausa();
      return;
    }

    Producto productoEditar = productos.get(index - 1);

    System.out.println("Producto actual: " + productoEditar);
    System.out.print("Nuevo nombre (ENTER para mantener): ");
    String nuevoNombre = entrada.nextLine().trim();
    if (!nuevoNombre.isEmpty()) {
      productoEditar.setNombre(nuevoNombre);
    }

    System.out.print("Nuevo precio (ENTER para mantener): ");
    String inputPrecio = entrada.nextLine().trim();
    if (!inputPrecio.isEmpty()) {
      try {
        double nuevoPrecio = Double.parseDouble(inputPrecio);
        productoEditar.setPrecio(nuevoPrecio);
      } catch (NumberFormatException e) {
        System.out.println("❌ Precio inválido, no se modificó.");
      }
    }

    System.out.print("Nuevo stock (ENTER para mantener): ");
    String inputStock = entrada.nextLine().trim();
    if (!inputStock.isEmpty()) {
      try {
        int nuevoStock = Integer.parseInt(inputStock);
        productoEditar.setStock(nuevoStock);
      } catch (NumberFormatException e) {
        System.out.println("❌ Stock inválido, no se modificó.");
      }
    }

    System.out.println("✅ Producto actualizado: " + productoEditar);
    pausa();
  }

  public static void borrarProducto(ArrayList<Producto> productos) {
    System.out.println("\n🗑️ BORRAR PRODUCTO");
    listarProductos(productos);
    System.out.print("Ingrese el número del producto a borrar: ");

    int index = leerInt();

    if (index < 1 || index > productos.size()) {
      System.out.println("❌ Número fuera de rango.");
      pausa();
      return;
    }

    Producto eliminado = productos.remove(index - 1);
    System.out.println("🗑️ Producto \"" + eliminado.getNombre() + "\" eliminado correctamente.");
    pausa();
  }

  // Nuevo método para crear pedido
  public static void crearPedido(ArrayList<Producto> productos) {
    System.out.println("\n🛒 CREAR NUEVO PEDIDO");
    Pedido pedido = new Pedido();
    boolean seguir = true;

    while (seguir) {
      listarProductos(productos);
      System.out.print("Ingrese el número del producto para agregar al pedido (0 para finalizar): ");
      int productoIndex = leerInt();

      if (productoIndex == 0) {
        seguir = false;
        break;
      }

      if (productoIndex < 1 || productoIndex > productos.size()) {
        System.out.println("❌ Número fuera de rango, intente de nuevo.");
        continue;
      }

      Producto seleccionado = productos.get(productoIndex - 1);

      System.out.printf("Ingrese la cantidad para \"%s\" (Stock disponible: %d): ", seleccionado.getNombre(), seleccionado.getStock());
      int cantidad = leerInt();

      if (cantidad < 1) {
        System.out.println("❌ La cantidad debe ser al menos 1.");
        continue;
      }

      if (cantidad > seleccionado.getStock()) {
        System.out.println("❌ No hay stock suficiente para esa cantidad.");
        continue;
      }

      pedido.agregarProducto(seleccionado, cantidad);

      System.out.println("✅ Producto agregado al pedido.");
    }

    if (pedido.getItems().isEmpty()) {
      System.out.println("❌ No se agregaron productos al pedido.");
      pausa();
      return;
    }

    System.out.println("\nResumen del pedido:");
    pedido.mostrarResumen();

    System.out.print("¿Confirmar pedido? (s/n): ");
    String confirmacion = entrada.nextLine().trim().toLowerCase();

    if (confirmacion.equals("s") || confirmacion.equals("si")) {
      // Actualizar stock en productosDB
      for (ItemPedido item : pedido.getItems()) {
        Producto p = item.getProducto();
        int nuevaCantidad = p.getStock() - item.getCantidad();
        p.setStock(nuevaCantidad);
      }
      System.out.println("✅ Pedido confirmado. Tienda AMERICA agradece su compra!");
    } else {
      System.out.println("❌ Pedido cancelado.");
    }

    pausa();
  }

  /* UTILIDADES */

  public static int leerInt() {
    while (!entrada.hasNextInt()) {
      System.out.println("❌ Entrada inválida. Debe ser un número entero.");
      entrada.nextLine();
    }
    int valor = entrada.nextInt();
    entrada.nextLine(); // limpiar buffer
    return valor;
  }

  public static double leerDouble() {
    while (!entrada.hasNextDouble()) {
      System.out.println("❌ Entrada inválida. Debe ser un número decimal.");
      entrada.nextLine();
    }
    double valor = entrada.nextDouble();
    entrada.nextLine(); // limpiar buffer
    return valor;
  }

  public static void pausa() {
    System.out.print("\nPresione ENTER para continuar...");
    entrada.nextLine();
    System.out.println();
  }

  public static ArrayList<Producto> obtenerProductos() {
    ArrayList<Producto> productos = new ArrayList<>();

    productos.add(new Producto("Remera de algodón con dibujos M/corta", 15000.00, 10));
    productos.add(new Producto("Pantalon acampanado de jean ", 8500.50, 25));
    productos.add(new Producto("Campera de Jean ", 120000.00, 15));
    productos.add(new Producto("Pollera a cuadros", 4000.00, 8));
    productos.add(new Producto("Buzo con capucha ", 5200.00, 20));
    productos.add(new Producto("Pulover escote en V", 9999.99, 12));
    productos.add(new Producto("Gorro con visera", 4590.00, 30));
    productos.add(new Producto("Bufanda con rombos", 7500.00, 40));
    productos.add(new Producto("Bermuda de Poliester", 4500.00, 18));
    productos.add(new Producto("Camisa a cuadros", 3000.00, 22));

    return productos;
  }
}

// Clase Producto con atributos y métodos getter/setter

class Producto {
  private String nombre;
  private double precio;
  private int stock;

  public Producto(String nombre, double precio, int stock) {
    this.nombre = nombre;
    this.precio = precio;
    this.stock = stock;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    if (!nombre.trim().isEmpty()) {
      this.nombre = nombre;
    }
  }

  public double getPrecio() {
    return precio;
  }

  public void setPrecio(double precio) {
    if (precio >= 0) {
      this.precio = precio;
    }
  }

  public int getStock() {
    return stock;
  }

  public void setStock(int stock) {
    if (stock >= 0) {
      this.stock = stock;
    }
  }

  @Override
  public String toString() {
    return String.format("%s | Precio: $%.2f | Stock: %d", nombre, precio, stock);
  }
}

// Clase ItemPedido: producto + cantidad

class ItemPedido {
  private Producto producto;
  private int cantidad;

  public ItemPedido(Producto producto, int cantidad) {
    this.producto = producto;
    this.cantidad = cantidad;
  }

  public Producto getProducto() {
    return producto;
  }

  public int getCantidad() {
    return cantidad;
  }

  public void setCantidad(int cantidad) {
    if (cantidad > 0) {
      this.cantidad = cantidad;
    }
  }

  public double getSubtotal() {
    return producto.getPrecio() * cantidad;
  }

  @Override
  public String toString() {
    return String.format("%s | Cantidad: %d | Subtotal: $%.2f", producto.getNombre(), cantidad, getSubtotal());
  }
}

// Clase Pedido: lista de ItemPedido y métodos para gestionar el pedido

class Pedido {
  private ArrayList<ItemPedido> items;

  public Pedido() {
    items = new ArrayList<>();
  }

  public ArrayList<ItemPedido> getItems() {
    return items;
  }

  public void agregarProducto(Producto producto, int cantidad) {
    // Si producto ya está en pedido, sumamos cantidad (si stock alcanza)
    for (ItemPedido item : items) {
      if (item.getProducto().equals(producto)) {
        int nuevaCantidad = item.getCantidad() + cantidad;
        if (nuevaCantidad <= producto.getStock()) {
          item.setCantidad(nuevaCantidad);
        } else {
          System.out.println("❌ No hay stock suficiente para agregar más de este producto.");
        }
        return;
      }
    }
    // Si no estaba, agregar nuevo ItemPedido
    items.add(new ItemPedido(producto, cantidad));
  }

  public double calcularTotal() {
    double total = 0;
    for (ItemPedido item : items) {
      total += item.getSubtotal();
    }
    return total;
  }

  public void mostrarResumen() {
    System.out.println("------------------------------------------------------");
    for (ItemPedido item : items) {
      System.out.println(item);
    }
    System.out.printf("TOTAL: $%.2f%n", calcularTotal());
    System.out.println("------------------------------------------------------");
  }
}
