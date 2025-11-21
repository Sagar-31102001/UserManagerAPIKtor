import com.example.plugins.configureCORS
import com.example.plugins.configureExceptionHandling
import com.example.plugins.configureLogging
import com.example.plugins.userRouting
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation

fun main(){
    embeddedServer(Netty, port = 8080){
        module();
    }.start(wait = true);
}

fun Application.module(){
    install(ContentNegotiation){
        json();
    }

    configureCORS()
    configureLogging()
    configureExceptionHandling()
    userRouting();
}