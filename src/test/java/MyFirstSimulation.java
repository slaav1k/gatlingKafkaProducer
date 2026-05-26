//import io.gatling.javaapi.core.*;
//import io.gatling.javaapi.http.*;
//
//import static io.gatling.javaapi.core.CoreDsl.*;
//import static io.gatling.javaapi.http.HttpDsl.*;
//
//public class MyFirstSimulation extends Simulation {
//
//
//    HttpProtocolBuilder httpProtocol = http
//        .baseUrl("https://ya.ru")
//        .acceptHeader("text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
//
//
//    ScenarioBuilder scn = scenario("My First Scenario")
//        .exec(http("Request_1")
//        .get("/"));
//
//
//    {
//        setUp(
//            scn.injectOpen(atOnceUsers(1))
//        ).protocols(httpProtocol);
//    }
//}