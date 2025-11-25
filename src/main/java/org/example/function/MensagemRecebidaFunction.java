package org.example.function;

import org.example.function.dto.MensagemRecebidaDto;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
public class MensagemRecebidaFunction {
    @Bean
    public Consumer<MensagemRecebidaDto> mensagemRecebidaConsumer() {
        return order -> {
            System.out.println("Mensagem recebida: " + order);
        };
    }
}
