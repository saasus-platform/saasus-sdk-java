package saasus.sdk.internal;

import java.util.LinkedHashMap;
import java.util.Map;

public final class SdkUserAgent {
    public static final String HEADER = "User-Agent";
    private static final String PREFIX = "SaaSus-SDK-java/";
    public static final String VALUE = PREFIX + SdkVersion.VERSION;

    private SdkUserAgent() {}

    /**
     * Returns the value with exactly one SDK identifier for the current version.
     * Identifiers for other SDK versions are removed, for example the default
     * that the generated client set before the version was updated.
     */
    public static String appendTo(String userAgent) {
        StringBuilder result = new StringBuilder();
        if (userAgent != null) {
            for (String product : userAgent.trim().split("\\s+")) {
                if (!product.isEmpty() && !product.startsWith(PREFIX)) {
                    result.append(product).append(' ');
                }
            }
        }
        return result.append(VALUE).toString();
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
