//import io.gatling.javaapi.core.*;
//import org.galaxio.gatling.kafka.javaapi.protocol.KafkaProtocolBuilder;
//
//import java.util.List;
//import java.util.Map;
//
//import static io.gatling.javaapi.core.CoreDsl.*;
//import static org.galaxio.gatling.kafka.javaapi.KafkaDsl.*;
//
//public class BasicKafkaSimulation extends Simulation {
//
//    // === 1. Настройка Kafka Протокола ===
//    KafkaProtocolBuilder kafkaProtocol = kafka()
//            .topicMatch(Map.of("bootstrap.servers", "localhost:9092"))
//            .producerProperties(Map.of(
//                    "key.serializer", "org.apache.kafka.common.serialization.StringSerializer",
//                    "value.serializer", "org.apache.kafka.common.serialization.StringSerializer"
//            ));
//
//    // === 2. Сценарий с заголовками ===
//    ScenarioBuilder scn = scenario("Kafka Load Test with Headers")
//            .exec(
//                kafka("Send Message Action")
//                    // Передаем топик
//                    .topic("test-topic")
//                    // В метод send() сразу передаем КЛЮЧ и ТЕЛО сообщения
//                    .send("#{randomUuid()}", "{\"message\": \"Hello from Gatling with headers!\", \"ts\": \"#{currentTimestamp()}\"}")
//                    // Передаем список заголовков через метод header()
//                    .headers(List.of(
//                            header("correlation-id", "#{randomUuid()}"),
//                            header("source", "gatling-test"),
//                            header("version", "1.0")
//                    ))
//            );
//
//    // === 3. Профиль нагрузки ===
//    {
//        setUp(
//            scn.injectOpen(rampUsers(5).during(10))
//        ).protocols(kafkaProtocol);
//    }
//}