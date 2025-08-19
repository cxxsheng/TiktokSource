package com.squareup.okhttp;

import X.C1A15;
import X.C1A7C;
import X.C1A7D;
import X.C1A7K;
import X.C1A7S;
import X.C2178481A7n;
import Y.AComparatorS95S0000000_45;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes41.dex */
public final class Response {
    public final ResponseBody body;
    public volatile CacheControl cacheControl;
    public Response cacheResponse;
    public final int code;
    public final C1A15 handshake;
    public final C1A7S headers;
    public final String message;
    public Response networkResponse;
    public final Response priorResponse;
    public final Protocol protocol;
    public final Request request;

    public ResponseBody body() {
        return this.body;
    }

    public Response cacheResponse() {
        return this.cacheResponse;
    }

    public int code() {
        return this.code;
    }

    public C1A15 handshake() {
        return this.handshake;
    }

    public C1A7S headers() {
        return this.headers;
    }

    public String message() {
        return this.message;
    }

    public Response networkResponse() {
        return this.networkResponse;
    }

    public Response priorResponse() {
        return this.priorResponse;
    }

    public Protocol protocol() {
        return this.protocol;
    }

    public Request request() {
        return this.request;
    }

    public C1A7K newBuilder() {
        return new C1A7K(this);
    }

    public CacheControl cacheControl() throws NumberFormatException {
        CacheControl cacheControl = this.cacheControl;
        if (cacheControl == null) {
            CacheControl cacheControl2 = CacheControl.parse(this.headers);
            this.cacheControl = cacheControl2;
            return cacheControl2;
        }
        return cacheControl;
    }

    public boolean isSuccessful() {
        int i = this.code;
        if (i >= 200 && i < 300) {
            return true;
        }
        return false;
    }

    public boolean isRedirect() {
        int i = this.code;
        if (i == 307 || i == 308) {
            return true;
        }
        switch (i) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response{protocol=");
        sb.append(this.protocol);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", url=");
        sb.append(this.request.urlString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public List<C1A7D> challenges() {
        String str;
        int i = this.code;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else if (i == 407) {
            str = "Proxy-Authenticate";
        } else {
            return Collections.emptyList();
        }
        C1A7S c1a7sHeaders = headers();
        AComparatorS95S0000000_45 aComparatorS95S0000000_45 = C1A7C.LIZ;
        ArrayList arrayList = new ArrayList();
        int length = c1a7sHeaders.LIZ.length / 2;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equalsIgnoreCase(c1a7sHeaders.LIZIZ(i2))) {
                String strLIZLLL = c1a7sHeaders.LIZLLL(i2);
                int iLIZJ = 0;
                while (iLIZJ < strLIZLLL.length()) {
                    int iLIZIZ = C2178481A7n.LIZIZ(strLIZLLL, iLIZJ, " ");
                    String strTrim = strLIZLLL.substring(iLIZJ, iLIZIZ).trim();
                    int iLIZJ2 = C2178481A7n.LIZJ(strLIZLLL, iLIZIZ);
                    if (strLIZLLL.regionMatches(true, iLIZJ2, "realm=\"", 0, 7)) {
                        int i3 = iLIZJ2 + 7;
                        int iLIZIZ2 = C2178481A7n.LIZIZ(strLIZLLL, i3, "\"");
                        String strSubstring = strLIZLLL.substring(i3, iLIZIZ2);
                        iLIZJ = C2178481A7n.LIZJ(strLIZLLL, C2178481A7n.LIZIZ(strLIZLLL, iLIZIZ2 + 1, Constants.ACCEPT_TIME_SEPARATOR_SP) + 1);
                        arrayList.add(new C1A7D(strTrim, strSubstring));
                    }
                }
            }
        }
        return arrayList;
    }

    public String header(String str) {
        return header(str, null);
    }

    public List<String> headers(String str) {
        return this.headers.LJ(str);
    }

    public Response(C1A7K c1a7k) {
        this.request = c1a7k.LIZ;
        this.protocol = c1a7k.LIZIZ;
        this.code = c1a7k.LIZJ;
        this.message = c1a7k.LIZLLL;
        this.handshake = c1a7k.LJ;
        this.headers = c1a7k.LJFF.LIZLLL();
        this.body = c1a7k.LJI;
        this.networkResponse = c1a7k.LJII;
        this.cacheResponse = c1a7k.LJIIIIZZ;
        this.priorResponse = c1a7k.LJIIIZ;
    }

    public String header(String str, String str2) {
        String strLIZ = this.headers.LIZ(str);
        if (strLIZ != null) {
            return strLIZ;
        }
        return str2;
    }
}
