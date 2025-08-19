package okhttp3.internal.http;

import com.bytedance.memoryx.StringBuilderCache;
import java.net.ProtocolException;
import okhttp3.Protocol;
import okhttp3.Response;

/* loaded from: classes41.dex */
public final class StatusLine {
    public final int code;
    public final String message;
    public final Protocol protocol;

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.protocol == Protocol.HTTP_1_0) {
            str = "HTTP/1.0";
        } else {
            str = "HTTP/1.1";
        }
        sb.append(str);
        sb.append(' ');
        sb.append(this.code);
        if (this.message != null) {
            sb.append(' ');
            sb.append(this.message);
        }
        return sb.toString();
    }

    public static StatusLine get(Response response) {
        return new StatusLine(response.protocol(), response.code(), response.message());
    }

    public static StatusLine parse(String str) throws ProtocolException, NumberFormatException {
        Protocol protocol;
        int i;
        String strSubstring;
        if (str.startsWith("HTTP/1.")) {
            i = 9;
            if (str.length() >= 9 && str.charAt(8) == ' ') {
                int iCharAt = str.charAt(7) - '0';
                if (iCharAt == 0) {
                    protocol = Protocol.HTTP_1_0;
                } else if (iCharAt == 1) {
                    protocol = Protocol.HTTP_1_1;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected status line: ");
                    sb.append(str);
                    throw new ProtocolException(StringBuilderCache.release(sb));
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Unexpected status line: ");
                sb2.append(str);
                throw new ProtocolException(StringBuilderCache.release(sb2));
            }
        } else if (str.startsWith("ICY ")) {
            protocol = Protocol.HTTP_1_0;
            i = 4;
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Unexpected status line: ");
            sb3.append(str);
            throw new ProtocolException(StringBuilderCache.release(sb3));
        }
        int i2 = i + 3;
        if (str.length() >= i2) {
            try {
                int i3 = Integer.parseInt(str.substring(i, i2));
                if (str.length() > i2) {
                    if (str.charAt(i2) == ' ') {
                        strSubstring = str.substring(i + 4);
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Unexpected status line: ");
                        sb4.append(str);
                        throw new ProtocolException(StringBuilderCache.release(sb4));
                    }
                } else {
                    strSubstring = "";
                }
                return new StatusLine(protocol, i3, strSubstring);
            } catch (NumberFormatException unused) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Unexpected status line: ");
                sb5.append(str);
                throw new ProtocolException(StringBuilderCache.release(sb5));
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("Unexpected status line: ");
        sb6.append(str);
        throw new ProtocolException(StringBuilderCache.release(sb6));
    }

    public StatusLine(Protocol protocol, int i, String str) {
        this.protocol = protocol;
        this.code = i;
        this.message = str;
    }
}
