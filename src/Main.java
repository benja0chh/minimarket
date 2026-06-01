//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        producto p1 = new producto("cocacola", 300, 5  );
        producto p2 = new producto("completo", 1000, 5  );
        producto p3 = new producto("papas",700 , 5  );

        compra c1 = new compra("juan");

        c1.agregarproducto(p1);
        c1.agregarproducto(p2);

        c1.mostrarCompra();
        c1.calculartotal();
    }
}