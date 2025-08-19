package com.bytedance.apm.agent.instrumentation;

import X.C1289700jYb;
import X.C1289710jYc;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes21.dex */
public final class HttpInstrumentation {
    public static URLConnection openConnection(URLConnection uRLConnection) {
        if (uRLConnection instanceof HttpsURLConnection) {
            return new C1289700jYb((HttpsURLConnection) uRLConnection);
        }
        if (uRLConnection instanceof HttpURLConnection) {
            return new C1289710jYc((HttpURLConnection) uRLConnection);
        }
        return uRLConnection;
    }
}
