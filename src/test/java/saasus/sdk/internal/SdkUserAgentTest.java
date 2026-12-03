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
        String userAgent = "Example/1.0 (mentions SaaSus-SDK-java/0.0.1)";
        apiClient.processHeaderParams(Collections.singletonMap("user-agent", userAgent), request);

        assertFalse(SdkUserAgent.VALUE.endsWith("/unknown"));
        assertEquals(userAgent + " " + SdkUserAgent.VALUE, request.build().header("User-Agent"));
    }

    @Test
    void onlySignedClientAddsTheSdkIdentifier() {
        Request.Builder generatedRequest = new Request.Builder().url("http://example.test/");
        new ApiClient().processHeaderParams(Collections.emptyMap(), generatedRequest);
        String generatedUserAgent = generatedRequest.build().header("User-Agent");

        assertFalse(generatedUserAgent.contains("SaaSus-SDK-java/"));

        Request.Builder request = new Request.Builder().url("http://example.test/");
        new AuthApiClient().processHeaderParams(Collections.emptyMap(), request);

        assertEquals(Collections.singletonList(generatedUserAgent + " " + SdkUserAgent.VALUE),
                request.build().headers("User-Agent"));
    }

    @Test
    void appendsTheCurrentIdentifierOnce() {
        assertEquals(SdkUserAgent.VALUE, SdkUserAgent.appendTo(null));
        assertEquals(SdkUserAgent.VALUE, SdkUserAgent.appendTo(" "));
        assertEquals(SdkUserAgent.VALUE, SdkUserAgent.appendTo(SdkUserAgent.VALUE));
        assertEquals("Example/1.0 " + SdkUserAgent.VALUE,
                SdkUserAgent.appendTo("Example/1.0 " + SdkUserAgent.VALUE));
    }

    @Test
    void replacesIdentifiersForOtherVersions() {
        assertEquals(SdkUserAgent.VALUE, SdkUserAgent.appendTo("SaaSus-SDK-java/0.0.1"));
        assertEquals("Example/1.0 " + SdkUserAgent.VALUE,
                SdkUserAgent.appendTo("SaaSus-SDK-java/0.0.1 Example/1.0 SaaSus-SDK-java/0.0.2"));
    }

    @Test
    void preservesNestedCommentsAndEscapedParentheses() {
        String comment = "(outer \\)  (inner SaaSus-SDK-java/0.0.1) \\( SaaSus-SDK-java/0.0.2)";
        String input = "Example/1.0 SaaSus-SDK-java/0.0.3 " + comment + " " + SdkUserAgent.VALUE;

        assertEquals("Example/1.0 " + comment + " " + SdkUserAgent.VALUE, SdkUserAgent.appendTo(input));
    }
}
