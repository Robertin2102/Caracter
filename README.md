Instrucciones:
Implementar un método recursivo que cuente cuántas veces aparece un carácter dado en un String.
- Clase: ContarChar
- Método público estático: int contar(String texto, char objetivo)

Casos base y recursion:
- Base: texto vacío → 0
- Transición: si el primer carácter coincide, 1 + contar(resto, objetivo); en caso contrario, contar(resto, objetivo)

<img width="1573" height="988" alt="image" src="https://github.com/user-attachments/assets/c370f4b8-713d-4ee3-b175-e7785179bd90" />
