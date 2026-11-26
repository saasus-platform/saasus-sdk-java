package saasus.sdk.internal;

import java.util.LinkedHashMap;
import java.util.Map;

public final class SdkUserAgent {
    public static final String HEADER = "User-Agent";
    public static final String VALUE = "SaaSus-SDK-java/" + SdkVersion.VERSION;

    private SdkUserAgent() {}

    public static String appendTo(String userAgent) {
        if (userAgent == null || userAgent.trim().isEmpty()) {
            return VALUE;
        }
        for (String product : userAgent.split("\\s+")) {
            if (VALUE.equals(product)) {
                return userAgent;
            }
        }
        return userAgent.trim() + " " + VALUE;
    }

    public static Map<String, String> normalizeRequestHeaders(Map<String, String> headers) {
        Map<String, String> normalized = new LinkedHashMap<>();
        headers.forEach((name, value) -> {
            if (HEADER.equalsIgnoreCase(name)) {
                normalized.put(HEADER, appendTo(value));
            } else {
                normalized.put(name, value);
            }
        });
        return normalized;
    }
}
