---REQUISITOS---

Tener instalado Java 17 o superior.


---COMPILAR EL PROYECTO---

Abrir la terminal dentro de la carpeta del proyecto:

C:\Users\Usuario\Desktop\StreamFlixRecommender>


Ejecutar el siguiente comando exactamente como está escrito:

"javac -d bin src\main\Main.java src\models\*.java src\recommender\*.java"

Esto generará los archivos compilados (.class) dentro de la carpeta bin.


---EJECUTAR EL PROYECTO---

Después de compilar correctamente, ejecutar:

"java -cp bin main.Main"