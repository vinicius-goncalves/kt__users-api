import com.sun.net.httpserver.HttpServer
import handlers.UsersHandler
import java.net.InetSocketAddress
import java.util.concurrent.Executors

const val PORT: Int = 8080

fun initServer(): HttpServer {
    val address = InetSocketAddress("localhost", PORT)
    val server = HttpServer.create(address, 0)

    val executors = Executors.newFixedThreadPool(3)
    server.executor = executors

    server.createContext("/users", UsersHandler())

    return server
}

fun main() {
    val server = initServer()

    server.start().also {
        println("--------")
        println("Server has started on port $PORT")
        println("--------")
    }
}