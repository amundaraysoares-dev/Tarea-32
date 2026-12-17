# Comparador de rendimiento de URLs
---

## Capturas de ejecución

### URLs funcionales

![Captura desde 2026-12-17 11-30-58.png](fotos/Captura%20desde%202026-12-17%2011-30-58.png)

### Una URL funcional y otra no funcional

![Captura desde 2026-12-17 11-32-06.png](fotos/Captura%20desde%202026-12-17%2011-32-06.png)

---

## Uso de la IA

He necesitado recurrir a la IA para resolver algunos errores de lógica de mi código. Por ejemplo: en el siguiente `if` no comprobaba si estaba vacío, por lo tanto, si enviaban una URL y realizaba la comprobación, el `mejorTiempo` no se actualizaba, por lo tanto, daba falso la condición y nunca se guardaban los valores:

```java
if (MasRapida.isEmpty() || mediaTiempo < mejorTiempo) {
    mejorTiempo = mediaTiempo;
    MasRapida = url;
}
```


Otra de mis dudas fue preguntarle el funcionamiento de System.nanoTime() y para qué se usaba.# Tarea-32

También he recurrido a preguntar a compañeros cierta dudas de como realizar el tema de las 3 peticiones por url ya que anterior mente me daba un error por un bucle mal estructurado 
