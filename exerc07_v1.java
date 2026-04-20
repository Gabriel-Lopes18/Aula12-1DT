import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    int i = 1, maior = 0, menor = 0, soma = 0, valor = 0, cont = 1;
    double media = 0;
    while (i <= 1){
        IO.println("Digite quantos números desejar (-1 para parar): ");
        valor = entrada.nextInt();
        soma += valor;
        if (valor > maior){
            maior = valor;

        }else if (valor < menor){
            menor = valor;

        }
        if (valor == -1){
            break;
        }
        media += valor / cont;
        cont++;
    }
    IO.println("Maior: " + maior);
    IO.println("Menor: " + menor);
    IO.println("Soma: " + soma);
    IO.println("Média: " + media);
    IO.println(cont);
}