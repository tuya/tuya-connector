package com.tuya.connector.open.messaging.autoconfig;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MessageAutoConfigurationTest {

    private final MessageProperties properties = new MessageProperties("default-url", "default-ak", "default-sk", "default-sub");
    private final MessageAutoConfiguration configuration = new MessageAutoConfiguration(properties);

    @Test
    void fillsEachMissingFieldFromItsOwnProperty() {
        TuyaMessageDataSource source = new TuyaMessageDataSource(null, "", null);

        configuration.tuyaMessageDispatcher(source);

        assertEquals(properties.getUrl(), source.getUrl());
        assertEquals(properties.getAk(), source.getAk());
        assertEquals(properties.getSk(), source.getSk());
        assertEquals(properties.getSubNameSuffix(), source.getSubNameSuffix());
    }

    @Test
    void preservesExplicitValuesWhenFillingGaps() {
        TuyaMessageDataSource source = new TuyaMessageDataSource("custom-url", "custom-ak", "", "custom-sub");

        configuration.tuyaMessageDispatcher(source);

        assertEquals("custom-url", source.getUrl());
        assertEquals("custom-ak", source.getAk());
        assertEquals(properties.getSk(), source.getSk());
        assertEquals("custom-sub", source.getSubNameSuffix());
    }
}
