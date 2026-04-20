void main() {
    float i = 1.0f;
    do {
        IO.println(String.format("%.2f", i));
        i += 0.01f;
    }while (i <= 5.01);
}