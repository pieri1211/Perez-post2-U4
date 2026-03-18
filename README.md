README – Sistema de Gestión de Pedidos con Patrones Observer y Strategy
1. Descripción del Proyecto

El presente proyecto implementa un sistema básico de gestión de pedidos utilizando el framework Spring Boot, con el propósito de aplicar y demostrar el uso de los patrones de diseño Observer y Strategy en un contexto realista.

Desde una perspectiva de ingeniería de software, el diseño responde a principios fundamentales de modularidad, encapsulamiento y desacoplamiento, en concordancia con la noción de estructuras bien definidas promovida por Edsger W. Dijkstra, donde cada componente cumple una responsabilidad claramente delimitada.

2. Objetivos
   Objetivo General

Desarrollar un sistema que permita gestionar el ciclo de vida de pedidos y el cálculo dinámico de descuentos, aplicando patrones de diseño para garantizar flexibilidad, mantenibilidad y extensibilidad.

Objetivos Específicos

Implementar el patrón Observer mediante el sistema de eventos de Spring.

Implementar el patrón Strategy para el cálculo de descuentos.

Garantizar bajo acoplamiento entre componentes.

Permitir la extensión del sistema sin modificar código existente (principio Open/Closed).

3. Tecnologías Utilizadas

Java 17

Spring Boot

Maven

JUnit 5

4. Estructura del Proyecto

La organización del código responde a separación por responsabilidades:

com.universidad.pedidos
│
├── modelo
│   └── Pedido.java
│
├── observer
│   ├── PedidoConfirmadoEvent.java
│   ├── PedidoCanceladoEvent.java
│   ├── GestorPedidosService.java
│   ├── EmailNotifier.java
│   ├── InventarioUpdater.java
│   └── AuditoriaLogger.java
│
├── strategy
│   ├── EstrategiaDescuento.java
│   ├── DescuentoTemporada.java
│   ├── DescuentoVIP.java
│   ├── DescuentoCupon.java
│   └── CarritoService.java
│
└── PedidosApplication.java
5. Patrón Observer
   5.1 Definición Formal

El patrón Observer establece una dependencia uno-a-muchos entre objetos, de forma que cuando un objeto cambia su estado, todos sus dependientes son notificados automáticamente.

5.2 Implementación

Publisher: GestorPedidosService

Eventos:

PedidoConfirmadoEvent

PedidoCanceladoEvent

Observers:

EmailNotifier

InventarioUpdater

AuditoriaLogger

5.3 Flujo de Ejecución

Se confirma o cancela un pedido.

Se publica un evento mediante ApplicationEventPublisher.

Los observadores reaccionan automáticamente sin acoplamiento directo.

5.4 Propiedad Fundamental

No existe dependencia directa entre el gestor de pedidos y los observadores, cumpliendo el principio de desacoplamiento estructural.

6. Patrón Strategy
   6.1 Definición Formal

El patrón Strategy define una familia de algoritmos, encapsula cada uno de ellos y los hace intercambiables en tiempo de ejecución.

6.2 Implementación

Interfaz: EstrategiaDescuento

Estrategias concretas:

DescuentoTemporada (20%)

DescuentoVIP (30%)

DescuentoCupon (valor fijo)

Contexto: CarritoService

6.3 Funcionamiento

El sistema recibe múltiples estrategias como dependencias.

Se selecciona una estrategia en tiempo de ejecución.

El cálculo del total se realiza de forma dinámica.

6.4 Propiedad Fundamental

El sistema permite añadir nuevas estrategias sin modificar el código existente, cumpliendo el principio Open/Closed.

7. Ejecución del Proyecto
   7.1 Compilación
   mvn clean install
   7.2 Ejecución
   mvn spring-boot:run
8. Ejecución de Pruebas
   mvn test

Resultado esperado:

BUILD SUCCESS
9. Evidencia de Funcionamiento
   Observer

Confirmación de pedido genera:

Notificación por email

Actualización de inventario

Registro en auditoría

Cancelación de pedido genera:

Liberación de inventario

Notificación

Registro

Strategy

Para un subtotal de 100000:

Estrategia	Resultado
Temporada	80000
VIP	70000
Cupón	85000
10. Validación de Principios de Ingeniería

El diseño cumple con:

Separación de responsabilidades

Bajo acoplamiento

Alta cohesión

Extensibilidad sin modificación (Open/Closed)

En términos formales, la solución evita dependencias innecesarias y mantiene una estructura jerárquica clara, coherente con los postulados de diseño estructurado.

11. Posibles Extensiones

Implementación de API REST para gestión de pedidos.

Persistencia en base de datos (JPA/Hibernate).

Integración con sistema real de notificaciones.

Inclusión de nuevas estrategias de descuento sin alterar el núcleo.

12. Conclusión

El sistema desarrollado demuestra la aplicabilidad práctica de los patrones Observer y Strategy en un entorno empresarial simulado. La arquitectura adoptada favorece la escalabilidad y mantenibilidad, reduciendo el acoplamiento y facilitando la evolución del software.

Desde una perspectiva de ingeniería, se evidencia que la correcta aplicación de patrones de diseño no solo mejora la organización del código, sino que también permite responder de manera estructurada a cambios en los requisitos, minimizando el impacto en el sistema existente.