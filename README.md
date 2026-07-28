# CLASE PRACTICA # 6
# Taller Práctico SOLID - ISP y OCP

## Proyecto Java
Aqui se aplica los principios **ISP (Segregación de Interfaces)** y **OCP (Abierto/Cerrado)** en programación orientada a objetos implementados por el maestro del Centro CINiCARAGUA.

### Estructura del Proyecto
- `src/` → contiene las clases y las interfaces.
- `bin/` → contiene los archivos compilados.
- `lib/` → dependencias externas (si las hubiera pero no las hay).

```plaintext
src/
├── App.java                <-- Punto de entrada (main)
│
├── IConectable.java        <-- Interfaz
├── ITermostato.java        <-- Interfaz
├── ICamaraStream.java      <-- Interfaz
├── IReproductorAudio.java  <-- Interfaz
│
├── FocoInteligente.java    <-- Clase concreta
├── CamaraSeguridad.java    <-- Clase concreta
├── ParlanteInteligente.java<-- Clase concreta
│
└── CamaraConParlante.java  <-- Clase híbrida

### Clases e Interfaces
- **IConectable** → métodos `encender()` y `apagar()`.
- **ITermostato** → método `ajustarTemperatura()`.
- **ICamaraStream** → método `transmitirVideo()`.
- **IReproductorAudio** → método `reproducirMusica()`.

### Implementaciones
- **FocoInteligente** → usa `IConectable`.
- **CamaraSeguridad** → usa `IConectable` + `ICamaraStream`.
- **ParlanteInteligente** → usa `IConectable` + `IReproductorAudio`.
- **CamaraConParlante** → combina varias interfaces sin duplicar código.

### Ejecución
El archivo principal **App.java** crea los objetos y prueba cada clase:
```java
FocoInteligente foco = new FocoInteligente();
CamaraSeguridad camara = new CamaraSeguridad();
ParlanteInteligente parlante = new ParlanteInteligente();
CamaraConParlante timbre = new CamaraConParlante();