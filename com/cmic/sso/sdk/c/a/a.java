package com.cmic.sso.sdk.c.a;

import O.O;
import com.GlobalProxyLancet;
import com.cmic.sso.sdk.c.b.e;
import com.cmic.sso.sdk.c.b.g;
import java.io.Closeable;
import java.io.IOException;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes41.dex */
public class a implements b {
    public static com.cmic.sso.sdk.c.c a;

    private String a() {
        new StringBuilder();
        return O.C(com.cmic.sso.sdk.b.a[0], ".", com.cmic.sso.sdk.b.a[2], ".", com.cmic.sso.sdk.b.a[4], ".", com.cmic.sso.sdk.b.a[6]);
    }

    private void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public synchronized SSLSocketFactory a(g gVar, com.cmic.sso.sdk.a aVar) {
        if (gVar instanceof e) {
            com.cmic.sso.sdk.c.c cVar = new com.cmic.sso.sdk.c.c(HttpsURLConnection.getDefaultSSLSocketFactory(), aVar);
            if (a == null) {
                a = cVar;
            }
            return cVar;
        }
        if (a == null) {
            a = new com.cmic.sso.sdk.c.c(HttpsURLConnection.getDefaultSSLSocketFactory(), aVar);
        }
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c4 A[Catch: all -> 0x0262, TryCatch #2 {all -> 0x0262, blocks: (B:68:0x0192, B:72:0x01c0, B:74:0x01c4, B:76:0x01cc, B:78:0x01d4, B:43:0x014f, B:44:0x0151, B:46:0x0157, B:47:0x0164), top: B:119:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0206  */
    @Override // com.cmic.sso.sdk.c.a.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.cmic.sso.sdk.c.c.c r20, com.cmic.sso.sdk.c.d.c r21, com.cmic.sso.sdk.a r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cmic.sso.sdk.c.a.a.a(com.cmic.sso.sdk.c.c.c, com.cmic.sso.sdk.c.d.c, com.cmic.sso.sdk.a):void");
    }
}
