import java.util.Scanner;


public class main {

    public static void main(String[] args) {
        String[][] TablaFlota = new String[10][10];

        char[] letrasTablero = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J'};

        int[] numerosTablero = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        Scanner sc = new Scanner(System.in);

        boolean seguir = true;

        // Titulo del juego.
        FtituloScroll();

        System.out.println("Bienvenido a hundir la flota!");

        while (seguir) {
            //Print de la tabla.
            Ftablero(TablaFlota, letrasTablero, numerosTablero);

            System.out.println("\nJugador 1 Elige donde colocar los barcos");

            String coord = sc.nextLine();

            int coordenadas[] = new int[2];

            coordenadas = Fjugador1(coord, TablaFlota);

            TablaFlota[coordenadas[0]][coordenadas[1]] = "[b]";
        }


    }

    public static int[] Fjugador1(String coord, String[][] TablaFlota) {
        coord = coord.toUpperCase();

        char letra = coord.charAt(0);
        int fila = letra - 'A';

        int columna = Integer.parseInt(coord.substring(1));

        return new int[]{fila, columna};
    }


    //************** PRINT DE LA TABLA Y COORDENADAS **************
    public static void Ftablero(String[][] TablaFlota, char[] letrasTablero, int[] numerosTablero) {
        int i = 0;
        int i2 = 0;


        for (int numero : numerosTablero) {
            System.out.print("   " + numerosTablero[i] + " ");
            i++;

        }
        System.out.println();

        for (String[] Tablero : TablaFlota) {

            System.out.print(letrasTablero[i2] + " ");
            i2++;
            for (String Columnas : Tablero) {
                if (Columnas == null) {
                    System.out.print("[ ]  ");
                } else {
                    System.out.print(Columnas + " ");
                }
            }
            System.out.println();
        }
    }


    public static void FtituloScroll() {

        String[] lineas = {
                """
                 
                                                                _..__                    .
                                              ____...--...__.-''     ''-.         ....---:
                                        .--'''             ''-.          '.              '.
                                      .'                       :_._        :      __..--'''.
                                     :            ___        .'    '--..--'            _.-''-..   _.-
                                      '-.___..--''   '''---''                       .-'    .' :"":
                                                       .._                               .'  :   :
                                                       :  '"-.                         .'   :     :
                                                       .:     '-.                          :      :
""", """

                                                       . :       '.
                                                       .  :        '.
                                                       .   :       _ '.
                                                        .   :   .-" :  :
                                                        .    :-'   :    :
                                                        .  .'$$bn.:      :
                                                         .'   "**:        '.
                                                        :_      :          :.
""", """
                                                      .'$$$$Mnn.'.          :.
                                                     .'      "": :          : .
                                                    :__       :   :         '. .
                                                   :$$$$$NNnnn:   :           : .
                                                 .:       ""\":    '.           : .
                                                .:           :     :           '. .
                                               .:...__      .'     :            :   .
                                             . .'***##nnnnnn:      :             :   .
                                            .  :      ""\""" :      '.            :     .
""", """
                                           .  .'           .'       :            '.     .
                                         .    :MMMnnnccccnn:        :             :       .
                                        .    :      ""\"""\".'.       :             :        .
                                      .     .'            :  .       :             :         .
                                     .      :$$$$$NNnnnnnn:  .       :           __:           .
                                   .       .'       ""\""".'   .      :   ....--""                .
                                 .          ""\""":.------:    .       ""\"    ::                    .
                                 ----____       ::             .       _______::...--------""\"""\"""/
                                 \\       ""\""----'____....     ...--""\"            ___--""\""-- .. /
                                   \\__   ....----""\"""\"  ---""\""     ""\"""     ""\""
                                      ""\"...___            _____.....---""\""       ____....___
                                              ""\"----""\"""          ......----""\""
                                 ------------------------------------------------
""", """
                 ___                                  ___                       ___               .-.      ___            ___                \s
                (   )                                (   )  .-.                (   )             /    \\   (   )          (   )               \s
                 | | .-.    ___  ___   ___ .-.     .-.| |  ( __)  ___ .-.       | |    .---.     | .`. ;   | |    .--.    | |_       .---.   \s
                 | |/   \\  (   )(   ) (   )   \\   /   \\ |  (''") (   )   \\      | |   / .-, \\    | |(___)  | |   /    \\  (   __)    / .-, \\  \s
                 |  .-. .   | |  | |   |  .-. .  |  .-. |   | |   | ' .-. ;     | |  (__) ; |    | |_      | |  |  .-. ;  | |      (__) ; |  \s
                 | |  | |   | |  | |   | |  | |  | |  | |   | |   |  / (___)    | |    .'`  |   (   __)    | |  | |  | |  | | ___    .'`  |  \s
                 | |  | |   | |  | |   | |  | |  | |  | |   | |   | |           | |   / .'| |    | |       | |  | |  | |  | |(   )  / .'| |  \s
                 | |  | |   | |  | |   | |  | |  | |  | |   | |   | |           | |  | /  | |    | |       | |  | |  | |  | | | |  | /  | |  \s
                 | |  | |   | |  ; '   | |  | |  | '  | |   | |   | |           | |  ; |  ; |    | |       | |  | '  | |  | ' | |  ; |  ; |  \s
                 | |  | |   ' `-'  /   | |  | |  ' `-'  /   | |   | |           | |  ' `-'  |    | |       | |  '  `-' /  ' `-' ;  ' `-'  |  \s
                (___)(___)   '.__.'   (___)(___)  `.__,'   (___) (___)         (___) `.__.'_.   (___)     (___)  `.__.'    `.__.   `.__.'_.  \s
"""
        };

        // Imprimir desde la línea i hasta el final

        for (String linea : lineas) {
            System.out.println(linea);

            try {
                Thread.sleep(1000); // 500 ms = medio segundo
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        // pausa para ver el scroll

    }

}

