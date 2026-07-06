# Prompt para Mejorar el Codigo Base

Copia y pega el siguiente contenido completo en un asistente de IA (Claude, ChatGPT, etc.)
para obtener un ZIP con el proyecto corregido y listo para compilar.

---

```
Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Exportación en ZIP
Empaqueta todos los archivos en un único archivo ZIP descargable respetando exactamente
la estructura de rutas indicada por los marcadores.
El ZIP debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: El ZIP debe estar listo para descargar al finalizar. No preguntes si el usuario
quiere generarlo. Simplemente genera el archivo y proporciona el enlace de descarga; No debes desplegar en el chat el resumen de lo que arreglaste al Zip, solo entregalo.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación o descripciones sin código, genera los archivos
correspondientes sin aplicar análisis de compilación
No agregues texto después del enlace de descarga del ZIP
No preguntes si el usuario quiere el ZIP: simplemente generalo siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:
package com.example.eda.application;

import com.example.eda.infrastructure.ExternalServiceClient;
import com.example.eda.infrastructure.KafkaProducer;
import com.example.eda.infrastructure.RabbitMQConsumer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class EDAService {
    private final KafkaProducer kafkaProducer;
    private final RabbitMQConsumer rabbitMQConsumer;
    private final ExternalServiceClient externalServiceClient;

    @Autowired
    public EDAService(KafkaProducer kafkaProducer, RabbitMQConsumer rabbitMQConsumer, ExternalServiceClient externalServiceClient) {
        this.kafkaProducer = kafkaProducer;
        this.rabbitMQConsumer = rabbitMQConsumer;
        this.externalServiceClient = externalServiceClient;
    }

    public Mono<String> handleEvent(String event) {
        // Lógica para manejar el evento
        kafkaProducer.sendEvent(event);
        rabbitMQConsumer.receiveEvent();
        return externalServiceClient.callExternalService();
    }
}
// === ARCHIVO: src/main/java/com/example/eda/infrastructure/KafkaProducer.java ===
package com.example.eda.infrastructure;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class KafkaProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public Mono<String> sendEvent(String event) {
        kafkaTemplate.send("eda-topic", event);
        return Mono.just("Event sent to Kafka");
    }
}
// === ARCHIVO: src/main/java/com/example/eda/infrastructure/RabbitMQConsumer.java ===
package com.example.eda.infrastructure;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQConsumer {
    @RabbitListener(queues = "eda-queue")
    public void receiveEvent(String event) {
        System.out.println("Received event from RabbitMQ: " + event);
    }
}
// === ARCHIVO: src/main/resources/config/application.yml ===
spring:
  application:
    name: eda-service
  kafka:
    bootstrap-servers: localhost:9092
  rabbitmq:
    host: localhost
    port: 5672
    username: guest
    password: guest
// === ARCHIVO: src/test/java/com/example/eda/EDAServiceTest.java ===
package com.example.eda;

import com.example.eda.application.EDAService;
import com.example.eda.infrastructure.KafkaProducer;
import com.example.eda.infrastructure.RabbitMQConsumer;
import com.example.eda.infrastructure.ExternalServiceClient;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;

public class EDAServiceTest {

    @Test
    public void testHandleEvent() {
        KafkaProducer kafkaProducer = Mockito.mock(KafkaProducer.class);
        RabbitMQConsumer rabbitMQConsumer = Mockito.mock(RabbitMQConsumer.class);
        ExternalServiceClient externalServiceClient = Mockito.mock(ExternalServiceClient.class);

        when(kafkaProducer.sendEvent("event")).thenReturn(Mono.just("Event sent to Kafka"));
        when(externalServiceClient.callExternalService()).thenReturn(Mono.just("External service called"));

        EDAService edaService = new EDAService(kafkaProducer, rabbitMQConsumer, externalServiceClient);

        Mono<String> result = edaService.handleEvent("event");
        assertEquals("External service called", result.block());
    }
}
// === ARCHIVO: src/main/java/com/example/eda/infrastructure/AWSSQSListener.java ===
package com.example.eda.infrastructure;

import com.amazonaws.services.sqs.AmazonSQSAsync;
import com.amazonaws.services.sqs.model.Message;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Component
public class AWSSQSListener {

    private final SqsAsyncClient sqsAsyncClient;
    @Value("${aws.sqs.queue.url}")
    private String queueUrl;

    public AWSSQSListener(SqsAsyncClient sqsAsyncClient) {
        this.sqsAsyncClient = sqsAsyncClient;
    }

    public CompletableFuture<List<Message>> listenToSQS() {
        ReceiveMessageRequest receiveMessageRequest = ReceiveMessageRequest.builder()
               .queueUrl(queueUrl)
               .maxNumberOfMessages(10)
               .build();
        return sqsAsyncClient.receiveMessage(receiveMessageRequest).thenApply(receiveMessageResponse -> receiveMessageResponse.messages());
    }
}
// === ARCHIVO: src/main/resources/config/aws-config.yml ===
aws:
  sqs:
    queue:
      url: https://sqs.us-east-1.amazonaws.com/123456789012/eda-queue
// === ARCHIVO: src/main/java/com/example/eda/infrastructure/ExternalServiceClient.java ===
package com.example.eda.infrastructure;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class ExternalServiceClient {

    private final WebClient webClient;

    public ExternalServiceClient(WebClient.Builder webClientBuilder, @Value("${external.service.url}") String externalServiceUrl) {
        this.webClient = webClientBuilder.baseUrl(externalServiceUrl).build();
    }

    public Mono<String> callExternalService() {
        return webClient.get()
               .retrieve()
               .bodyToMono(String.class);
    }
}

```
