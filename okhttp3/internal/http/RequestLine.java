package okhttp3.internal.http;

import com.bytedance.memoryx.StringBuilderCache;
import java.net.Proxy;
import okhttp3.HttpUrl;
import okhttp3.Request;

/* loaded from: classes21.dex */
public final class RequestLine {
    public static String requestPath(HttpUrl httpUrl) {
        String strEncodedPath = httpUrl.encodedPath();
        String strEncodedQuery = httpUrl.encodedQuery();
        if (strEncodedQuery != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strEncodedPath);
            sb.append('?');
            sb.append(strEncodedQuery);
            return StringBuilderCache.release(sb);
        }
        return strEncodedPath;
    }

    public static boolean includeAuthorityInRequestLine(Request request, Proxy.Type type) {
        if (!request.isHttps() && type == Proxy.Type.HTTP) {
            return true;
        }
        return false;
    }

    public static String get(Request request, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(request.method());
        sb.append(' ');
        if (includeAuthorityInRequestLine(request, type)) {
            sb.append(request.url());
        } else {
            sb.append(requestPath(request.url()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }
}
