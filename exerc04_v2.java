void main() {
    int i = 1, soma = 0;
    do {
        soma += i;
        i++;
    }while (i <= 50);
    IO.println("Soma = " + soma);
}