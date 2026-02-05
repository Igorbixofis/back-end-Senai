package aula04;

public class whilw {
    static void main() {
        int i = 0;
        while (i <= 10) {
            i++;
            if (i % 2 == 0) {
                IO.println("é par isso aqui " + i);
            }
        }
    }
}
