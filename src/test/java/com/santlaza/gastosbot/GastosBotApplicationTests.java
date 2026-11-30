package com.santlaza.gastosbot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

// Perfil "test" (application-test.properties): H2 en memoria en vez de MySQL, así el test no necesita Docker.
// Token vacío a propósito: aunque tengas TELEGRAM_BOT_TOKEN en tu máquina, el test no arranca el bot real
// (una variable de entorno le gana a los .properties, pero no a este "properties =").
@SpringBootTest(properties = "telegram.bot.token=")
@ActiveProfiles("test")
class GastosBotApplicationTests {

	@Test
	void contextLoads() {
	}

}
