import io.gatling.core.Predef._
import io.gatling.core.session.Expression
import io.gatling.commons.validation.Success
import org.apache.kafka.clients.producer.ProducerConfig
import org.apache.kafka.common.header.Headers
import org.apache.kafka.common.header.internals.RecordHeaders
import org.galaxio.gatling.kafka.Predef._
import org.galaxio.gatling.kafka.protocol.KafkaProtocol
import scala.concurrent.duration._

class BasicKafkaSimulation extends Simulation {

  // === 1. Настройка Kafka Протокола ===
  // Задаем топик по умолчанию через .topic(), а затем крепим свойства
  val kafkaProtocol: KafkaProtocol = kafka
    .topic("test-topic")
    .properties(Map(
      ProducerConfig.BOOTSTRAP_SERVERS_CONFIG -> "localhost:9092",
      ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG -> "org.apache.kafka.common.serialization.StringSerializer",
      ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG -> "org.apache.kafka.common.serialization.StringSerializer"
    ))

  // === 2. Фидеры данных ===
  val uuidFeeder = Iterator.continually(Map("randomUuid" -> java.util.UUID.randomUUID().toString))
  val hFeeder = Iterator.continually(Map("corrIdBytes" -> java.util.UUID.randomUUID().toString.getBytes))

  // === 3. Формирование динамических заголовков ===
  val headersExpression: Expression[Headers] = (session: Session) => {
    session("corrIdBytes").validate[Array[Byte]].map { bytes =>
      new RecordHeaders()
        .add("correlation-id", bytes)
        .add("source", "gatling-test".getBytes)
        .add("version", "1.0".getBytes)
    }
  }

  // === 4. Сценарий нагрузки ===
  val scn = scenario("Kafka Load Test with Headers")
    .feed(uuidFeeder)
    .feed(hFeeder)
    .exec(
      kafka("Send Message Action")
        // Используем сигнатуру из лога ошибки: .send(keyExpression, payloadExpression, headersExpression)
        .send[String, String]("#{randomUuid}", """{"message": "Hello from Gatling with headers!"}""", headersExpression)
    )

  // === 5. Профиль нагрузки ===
  setUp(
    scn.inject(rampUsers(5).during(10.seconds))
  ).protocols(kafkaProtocol)
}