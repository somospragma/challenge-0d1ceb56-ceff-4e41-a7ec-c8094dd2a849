# Diseño y Mantenimiento de Sistemas Basados en Arquitectura Orientada a Eventos

En un entorno de sistemas distribuidos y arquitectura de microservicios, el sistema necesita implementar una solución basada en arquitectura orientada a eventos (EDA) que sea eficiente y escalable. El objetivo es garantizar que los eventos se manejen de manera adecuada, asegurando la consistencia y la disponibilidad del sistema. El sistema debe ser capaz de integrarse con herramientas como Apache Kafka, RabbitMQ, SQS, EventBridge, etc., y manejar eventos de manera efectiva.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Implementa y Mantiene de Sistemas EDA con Dominio de Kafka, RabbitMQ y más |
| **Nivel** | senior-l3 |
| **Tipo** | practical |
| **Tiempo estimado** | 8-10 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Exploración del Sistema Existente

**Objetivo:** Comprender las restricciones y ambigüedades del sistema actual.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Investiga el sistema existente para identificar sus componentes, responsabilidades y restricciones técnicas.
- Documenta las decisiones de diseño pasadas y la deuda técnica asociada.

**Entregable:** Informe de exploración del sistema con identificación de restricciones y ambigüedades.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo las restricciones técnicas impactan las decisiones de diseño.
- Identifica al menos una decisión de diseño pasada con deuda técnica explícita.

</details>

### Fase 2: Diseño de Solución EDA

**Objetivo:** Diseñar una solución basada en arquitectura orientada a eventos que integre con herramientas como Kafka, RabbitMQ, etc.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Diseña una solución EDA que integre con al menos una herramienta de mensajería (Kafka, RabbitMQ, etc.).
- Considera los trade-offs entre consistencia y disponibilidad, y documenta tu decisión.

**Entregable:** Documentación del diseño de la solución EDA con justificación de las decisiones tomadas.

<details>
<summary>Pistas de conocimiento</summary>

- Evalúa los pros y contras de diferentes herramientas de mensajería.
- Considera cómo manejar los eventos de manera efectiva para garantizar la consistencia y la disponibilidad del sistema.

</details>

### Fase 3: Implementación y Mantenimiento de la Solución EDA

**Objetivo:** Implementar y mantener la solución EDA diseñada, asegurando su eficiencia y escalabilidad.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa la solución EDA diseñada en la fase anterior.
- Realiza pruebas para garantizar la eficiencia y escalabilidad de la solución.
- Documenta el proceso de implementación y mantenimiento.

**Entregable:** Solución EDA implementada y documentación del proceso de implementación y mantenimiento.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo optimizar la solución para mejorar su eficiencia y escalabilidad.
- Documenta cualquier desafío encontrado y cómo lo resolviste.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es una arquitectura orientada a eventos y cómo se integra con herramientas como Kafka y RabbitMQ?
- **paraQueSirve**: ¿Para qué sirve una arquitectura orientada a eventos en un sistema distribuido?
- **comoSeUsa**: ¿Cómo se usa una herramienta de mensajería como Kafka o RabbitMQ en una arquitectura orientada a eventos?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar una arquitectura orientada a eventos y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones implica el diseño de una solución basada en arquitectura orientada a eventos?

## Criterios de Evaluacion

- Exploración y documentación del sistema existente con identificación de restricciones y ambigüedades.
- Diseño de una solución EDA que integre con herramientas de mensajería y justificación de decisiones tomadas.
- Implementación y mantenimiento de la solución EDA con pruebas de eficiencia y escalabilidad.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
