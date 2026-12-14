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
     * Replaces SDK products and preserves HTTP comments.
     */
    public static String appendTo(String userAgent) {
        if (userAgent == null) {
            return VALUE;
        }

        StringBuilder result = new StringBuilder();
        int offset = 0;
        while (offset < userAgent.length()) {
            char first = userAgent.charAt(offset);
            if (Character.isWhitespace(first)) {
                offset++;
                continue;
            }

            int start = offset;
            if (first == '(') {
                offset = endOfComment(userAgent, start);
            } else {
                do {
                    offset++;
                } while (offset < userAgent.length()
                        && !Character.isWhitespace(userAgent.charAt(offset)) && userAgent.charAt(offset) != '(');
                if (userAgent.startsWith(PREFIX, start)) {
                    continue;
                }
            }
            result.append(userAgent, start, offset).append(' ');
        }
        return result.append(VALUE).toString();
    }

    private static int endOfComment(String userAgent, int start) {
        int depth = 1;
        int offset = start + 1;
        while (offset < userAgent.length() && depth > 0) {
            char current = userAgent.charAt(offset++);
            if (current == '\\' && offset < userAgent.length()) {
                offset++;
            } else if (current == '(') {
                depth++;
            } else if (current == ')') {
                depth--;
            }
        }
        return offset;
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
