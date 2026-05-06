import java.util.*;

// Juan Rodríguez & Antonio Cerdá - Team 16

public class Main {
    public static void main(String[] args) {

        int numCadena;
        int correr;
        ArrayList<String> strs = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Número de mensajes: ");
        numCadena = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < numCadena; i++) {
            System.out.print("Mensaje " + (i+1) + ": ");
            strs.add(sc.nextLine());
        }

        System.out.print("Introduce la clave de cifrado: ");
        correr = sc.nextInt();
        sc.nextLine();

        for (String str : strs) {
            System.out.println();
            System.out.println(cifrar(str, correr));
        }

        System.out.println("---------");

        char num = desc("Hqfxhqwur surjudpdgruhv Pdfld-Vhyhur 2026");
        System.out.println(descifrar("Hqfxhqwur surjudpdgruhv Pdfld-Vhyhur 2026", num));;
    }

    public static String cifrar(String str, int correr) {
        char[] strDescomponer = str.toCharArray();
        StringBuilder salida = new StringBuilder();

        for (char x : strDescomponer) {
            char letra;

            if (!Character.isAlphabetic(x)) {
                salida.append(x);
                continue;
            }

            if (x != ' ') {
                if (x + (correr-1) > 26) {
                    int dif = 'z'-x+1;
                    int nuevoCorrer = correr - dif;

                    letra = (char) ('a' + nuevoCorrer);
                } else {
                    letra = (char) (x+correr);
                }

                salida.append(letra);
            } else {
                salida.append(" ");
            }
        }

        return String.valueOf(salida);
    }

    public static String descifrar(String str, char e) {
        char[] strDescomponer = str.toCharArray();
        StringBuilder salida = new StringBuilder();
        int desf;

        if (e < 'e') {
            desf = 'e' - e;
        } else {
            desf = e - 'e';
        }

        for (Character x : strDescomponer) {

            if (x == ' ') {
                salida.append(" ");
                continue;
            }

            if (!Character.isAlphabetic(x)) {
                salida.append(x);
                continue;
            }

            if (x-desf < 'a') {
                int dif = x-'a';
                salida.append((char) ('z'-dif));
            } else {
                salida.append((char) (x-desf));
            }
        }

        return String.valueOf(salida);
    }

    public static char desc(String msj) {
        HashMap<Character, Integer> contador = new HashMap<>();

        for (char m : msj.toCharArray()) {

            if (contador.containsKey(m)) {
                contador.put(m, contador.get(m)+1);
            } else {
                contador.put(m, 1);
            }
        }

        char mayorK = 0;
        int mayorV = 0;
        for (Map.Entry<Character, Integer> x : contador.entrySet()) {
            char key = x.getKey();
            int value = x.getValue();

            if (mayorV < value && Character.isAlphabetic(key)) {
                mayorV = value;
                mayorK = key;
            }
        }

        return mayorK;
    }
}