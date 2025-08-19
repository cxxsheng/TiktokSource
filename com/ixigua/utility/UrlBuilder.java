package com.ixigua.utility;

import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class UrlBuilder {
    public final List<Pair<String, String>> LIZ;
    public final String LIZIZ;

    public final String toString() {
        return build();
    }

    public UrlBuilder() {
        this.LIZ = new ArrayList();
        this.LIZIZ = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String build() {
        String strEncode;
        if (((ArrayList) this.LIZ).isEmpty()) {
            return this.LIZIZ;
        }
        List<Pair<String, String>> list = this.LIZ;
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            try {
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            try {
                String strEncode2 = URLEncoder.encode((String) pair.first, "UTF-8");
                String str = (String) pair.second;
                if (str != null) {
                    try {
                        try {
                            strEncode = URLEncoder.encode(str, "UTF-8");
                        } catch (Throwable th2) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    } catch (UnsupportedEncodingException e) {
                        throw new IllegalArgumentException(e);
                    }
                } else {
                    strEncode = "";
                }
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(strEncode2);
                sb.append("=");
                sb.append(strEncode);
            } catch (UnsupportedEncodingException e2) {
                throw new IllegalArgumentException(e2);
            }
        }
        String string = sb.toString();
        String str2 = this.LIZIZ;
        if (str2 != null && str2.length() != 0) {
            if (this.LIZIZ.indexOf(63) >= 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZIZ);
                sb2.append("&");
                sb2.append(string);
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZIZ);
            sb3.append("?");
            sb3.append(string);
            return StringBuilderCache.release(sb3);
        }
        return string;
    }

    public UrlBuilder(String str) {
        this.LIZ = new ArrayList();
        this.LIZIZ = str;
    }

    public UrlBuilder addParam(String str, long j) {
        this.LIZ.add(Pair.create(str, String.valueOf(j)));
        return this;
    }

    public UrlBuilder addParam(String str, int i) {
        this.LIZ.add(Pair.create(str, String.valueOf(i)));
        return this;
    }
}
