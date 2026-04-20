void main() {
    int i = 15;
    double quad = 0;
    while (i <= 50){
    quad = Math.pow(i, 2);
        IO.println(String.format("%.2f", quad));
        i ++;
    }
}