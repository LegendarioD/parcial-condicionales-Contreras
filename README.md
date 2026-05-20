# Parcial — Estructuras de Control Condicional: Tarificador TaxiYopal S.A.S.

## Información del Estudiante

**Nombre:** Diego Alejandro Contreras Sarmiento  
**Programa:** Ingeniera de sistemas 
**Semestre:** 1

**Curso:** Algoritmos I  
**Institución:** Uniremington Yopal  
**Docente:** Mg. Julio Andrés Silva Aragón 
**Periodo:** 2026

---

## Lenguaje y Versión

- **Lenguaje:** Java
- **Versión de Java:** JDK 21 
- **Sistema Operativo:** Windows

---

## Descripción del Caso

Este programa implementa un tarificador automático para la empresa TaxiYopal S.A.S. que calcula de forma justa y transparente el valor que un pasajero debe pagar por un viaje de taxi, aplicando tarifas base, recargos y descuentos según las reglas oficiales de la empresa.

---

## Instrucciones de Compilación y Ejecución

### Compilación

```bash
cd src
javac Taxissas.java
```

### Ejecución

```bash
cd src
java Taxissas
```

El programa solicitará interactivamente los siguientes datos:
1. Tipo de vehículo (1-3)
2. Distancia en kilómetros (> 0)
3. Hora de inicio (0-23)
4. ¿Domingo o festivo? (S/N)
5. ¿Lluvia fuerte en la vía? (S/N)
6. ¿Viaje rural? (S/N)
7. Tipo de pasajero (1-4)
8. Edad del pasajero (0-120)

---

## Reglas de Negocio Implementadas

### Regla 1: Tarifa Base por Tipo de Vehículo

| Tipo de Vehículo | Tarifa por km | Tarifa Mínima |
|---|---|---|
| 1 - Motocarro | $1.200 | $5.000 |
| 2 - Automóvil | $2.000 | $8.000 |
| 3 - Camioneta 4x4 | $2.800 | $12.000 |

### Regla 2: Recargos Acumulables

| Condición | Recargo |
|---|---|
| Hora nocturna (22:00 - 04:59) | +20% |
| Domingo o festivo | +15% |
| Lluvia fuerte | +10% |
| Zona rural | +25% |

### Regla 3: Descuentos por Tipo de Pasajero

| Tipo de Pasajero | Descuento |
|---|---|
| 1 - Frecuente (≥ 20 viajes) | -10% |
| 2 - Estudiante | -8% |
| 3 - Adulto mayor (≥ 60 años) | -12% |
| 4 - Ocasional | 0% |

### Regla 4: Tarifa Solidaria Mínima

Para viajes urbanos (R=N), el total final no puede ser menor que la tarifa mínima del vehículo.

---

## Casos de Prueba

| Caso | Entrada | Resultado Esperado |
|---|---|---|
| 1 | V=2, km=10, hora=14, D=N, L=N, R=N, P=4, edad=35 | Subtotal $20.000 → Total: $20.000 |
| 2 | V=1, km=2, hora=10, D=N, L=N, R=N, P=4, edad=30 | $2.400 → tarifa mínima $5.000 → Total: $5.000 |
| 3 | V=3, km=15, hora=23, D=S, L=N, R=S, P=1, edad=45 | Recargos nocturno + dominical + rural; descuento frecuente |
| 4 | V=2, km=8, hora=4, D=N, L=S, R=N, P=3, edad=68 | Recargos nocturnidad + lluvia; descuento adulto mayor |
| 5 | V=4, km=10, hora=12 | Error: "Tipo de vehículo no válido" |
| 6 | V=2, km=-5, hora=12 | Error: "Distancia inválida" |

### Salidas Obtenidas

**Caso 1:** 

```
========== RECIBO DE VIAJE ==========
Vehículo: Automóvil
Distancia: 10 km

--- TARIFA BASE ---
Subtotal (antes de tarifa mínima): $20000
Subtotal final: $20000

--- RECARGOS ---
Porcentaje de recargo: 0%
Valor del recargo: $0
Subtotal con recargos: $20000

--- DESCUENTO ---
Tipo de pasajero: Ocasional
Porcentaje de descuento: 0%
Valor del descuento: $0

--- TOTAL A PAGAR ---
Total final: $20000
====================================
```

**Caso 2:** 

```
========== RECIBO DE VIAJE ==========
Vehículo: Motocarro
Distancia: 2 km

--- TARIFA BASE ---
Subtotal (antes de tarifa mínima): $2400
Subtotal final: $5000
(Aplicada tarifa mínima)

--- RECARGOS ---
Porcentaje de recargo: 0%
Valor del recargo: $0
Subtotal con recargos: $5000

--- DESCUENTO ---
Tipo de pasajero: Ocasional
Porcentaje de descuento: 0%
Valor del descuento: $0

--- TOTAL A PAGAR ---
Total final: $5000
====================================
```

**Caso 3:** 

```
========== RECIBO DE VIAJE ==========
Vehículo: Camioneta 4x4
Distancia: 15 km

--- TARIFA BASE ---
Subtotal (antes de tarifa mínima): $42000
Subtotal final: $42000

--- RECARGOS ---
Porcentaje de recargo: 60%
Valor del recargo: $25200
Subtotal con recargos: $67200

--- DESCUENTO ---
Tipo de pasajero: Pasajero frecuente
Porcentaje de descuento: 10%
Valor del descuento: $6720

--- TOTAL A PAGAR ---
Total final: $60480
====================================
```

**Caso 4:** 

```
========== RECIBO DE VIAJE ==========
Vehículo: Automóvil
Distancia: 8 km

--- TARIFA BASE ---
Subtotal (antes de tarifa mínima): $16000
Subtotal final: $16000

--- RECARGOS ---
Porcentaje de recargo: 30%
Valor del recargo: $4800
Subtotal con recargos: $20800

--- DESCUENTO ---
Tipo de pasajero: Adulto mayor
Porcentaje de descuento: 12%
Valor del descuento: $2496

--- TOTAL A PAGAR ---
Total final: $18304
====================================
```

**Caso 5:** 

```
Tipo de vehículo no válido
```

**Caso 6:** 

```
Distancia inválida
```

---

## Reflexión Final

Tuve algunos incovenientes apesar de ayudarme de la ia para hacerlo y la identificación de estos errores se fueron solucionando, me complique un poco con las entradas en un inicio pero con unas modificaciones y gpt20 se pudo encontrar la solución el siguiente problema fue asignar los valores de cada entrada para que se comprendiera el como iban a aplicarse segun las distintas variables variando entre int, double, etc. Los operadores logicos fueron un buen apoyo para poder agregar el sistema en caso de pasaran 3 situaciones especificas para tomar el cuenta el calculo del precio, facilitando el proceso del codigo

---

## Características Técnicas Cumplidas

Uso de estructuras if-else simples
Cadena if-else if-else con minimo 3 ramas
Estructuras condicionales anidadas
Operadores logicos && y ||
Variables booleana intermedia
Sin ciclos(for, while, do-while)
Sin arreglos o listas
Sin switch
Nombre de variables descriptivos
---

## Commit History

Se realizaron los siguientes commits:

1. **feat: agrega validación de entradas**  
2. **feat: implementa cálculo de tarifa base**  
3. **feat: implementa recargos y descuentos**  
4. **feat: agrega tarifa solidaria mínima y recibo**  

---

## Autor

Diego Alejandro Contreras Sarmiento 
2026
