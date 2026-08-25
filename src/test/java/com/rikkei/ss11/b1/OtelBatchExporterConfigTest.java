package com.rikkei.ss11.b1;

import com.rikkei.ss11.b1.service.OtelBatchExporterConfigService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class OtelBatchExporterConfigTest {

    @Autowired
    private OtelBatchExporterConfigService configService;

    @Test
    @DisplayName("OtelBatchExporterConfigService correctly verifies OTLP batch defense parameters")
    void testVerifyOtlpParams() {
        Map<String, Object> params = configService.verifyOtlpConnectionAndDefenseParams();
        assertNotNull(params);
        assertEquals("CONNECTED", params.get("status"));
        assertEquals(2048, params.get("maxQueueSize"));
        assertEquals(512, params.get("maxExportBatchSize"));
    }
}
