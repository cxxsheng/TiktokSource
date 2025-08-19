package com.toutiao.proxyserver;

import X.C20144613lB;
import X.C20145013lF;
import X.C20146213lR;
import android.net.Uri;
import android.text.TextUtils;
import com.amap.api.col.s.cj;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes36.dex */
public final class Request {
    public final C20145013lF LIZ;
    public final List<C20146213lR> LIZIZ;
    public final C20144613lB LIZJ;

    public static final class RequestParseException extends Exception {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request{requestLine=");
        sb.append(this.LIZ);
        sb.append(", headers=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0088, code lost:
    
        throw new com.toutiao.proxyserver.Request.RequestParseException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.toutiao.proxyserver.Request LIZIZ(java.io.InputStream r21) throws com.toutiao.proxyserver.Request.RequestParseException, java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toutiao.proxyserver.Request.LIZIZ(java.io.InputStream):com.toutiao.proxyserver.Request");
    }

    public Request(C20145013lF c20145013lF, List<C20146213lR> list, C20144613lB c20144613lB) {
        this.LIZ = c20145013lF;
        this.LIZIZ = list;
        this.LIZJ = c20144613lB;
    }

    public static String LIZ(String str, String str2, String str3, List list) {
        StringBuilder sb = new StringBuilder(512);
        while (true) {
            sb.delete(0, sb.length());
            sb.append("rk");
            sb.append("=");
            sb.append(Uri.encode(str));
            sb.append("&");
            sb.append(cj.k);
            sb.append("=");
            sb.append(str2);
            if (!TextUtils.isEmpty(str3)) {
                sb.append("&");
                sb.append("s");
                sb.append("=");
                sb.append(str3);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append("&");
                sb.append("u");
                sb.append(i);
                sb.append("=");
                sb.append(Uri.encode((String) list.get(i)));
            }
            sb.append("&");
            sb.append("ah");
            sb.append("=");
            sb.append(Proxy.LIZ(str, str2, str3, list));
            String string = sb.toString();
            if (string.length() <= 3072) {
                return string;
            }
            if (list.size() == 1) {
                return null;
            }
            list.remove(list.size() - 1);
        }
    }
}
