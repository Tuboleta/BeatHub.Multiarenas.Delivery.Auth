package com.beathub.multiarenas.delivery.auth.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JwtPropertiesTest {

    @Test
    void validate_RechazaVacioONulo() {
        JwtProperties props = new JwtProperties();
        assertThrows(IllegalStateException.class, props::validate);

        props.setSecretKey("   ");
        assertThrows(IllegalStateException.class, props::validate);
    }

    @Test
    void validate_RechazaPlaceholderYClaveDebil() {
        JwtProperties props = new JwtProperties();
        props.setSecretKey("your_jwt_secret_key_minimum_256_bits_here");
        assertThrows(IllegalStateException.class, props::validate);

        props.setSecretKey("${JWT_SECRET}");
        assertThrows(IllegalStateException.class, props::validate);

        props.setSecretKey("clave-corta-menor-a-32-bytes");
        assertThrows(IllegalStateException.class, props::validate);
    }

    @Test
    void validate_AceptaClaveDe32BytesOMas() {
        JwtProperties props = new JwtProperties();
        props.setSecretKey("0123456789abcdef0123456789abcdef");
        assertDoesNotThrow(props::validate);
    }
}
