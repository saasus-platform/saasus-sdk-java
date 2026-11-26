package saasus.sdk.internal;

import okhttp3.Request;
import org.junit.jupiter.api.Test;
import saasus.sdk.auth.ApiClient;
import saasus.sdk.modules.AuthApiClient;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class SdkUserAgentTest {
    @Test
    void includesBuildVersionAndPreservesRequestHeader() {
        ApiClient apiClient = new AuthApiClient();
        apiClient.setUserAgent("Default/1.0");
        Request.Builder request = new Request.Builder().url("http://example.test/");
        apiClient.processHeaderParams(Collections.singletonMap("user-agent", "Example/1.0"), request);

        assertFalse(SdkUserAgent.VALUE.endsWith("/unknown"));
        assertEquals("Example/1.0 " + SdkUserAgent.VALUE, request.build().header("User-Agent"));
        assertEquals(SdkUserAgent.VALUE, SdkUserAgent.appendTo(SdkUserAgent.VALUE));
    }

    @Test
    void generatedClientHasSdkDefault() {
        Request.Builder request = new Request.Builder().url("http://example.test/");
        new ApiClient().processHeaderParams(Collections.emptyMap(), request);

        assertEquals(SdkUserAgent.VALUE, request.build().header("User-Agent"));
    }
}
