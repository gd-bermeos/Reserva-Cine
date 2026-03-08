asientos = [[0 for j in range(4)] for i in range(3)]

fila = int(input("Ingrese fila (0 a 2): "))
columna = int(input("Ingrese columna (0 a 3): "))

asientos[fila][columna] = 1

print("Estado de la sala:")

for i in range(3):
    for j in range(4):
        print(asientos[i][j], end=" ")
    print()