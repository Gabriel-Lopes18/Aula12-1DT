void main() {
    int i = 15;
    double quad = 0;
    do {
        quad = Math.pow(i, 2);
        IO.println(i + " ^ " + "2 = " + quad);
        i ++;
    }while (i <= 50);
}