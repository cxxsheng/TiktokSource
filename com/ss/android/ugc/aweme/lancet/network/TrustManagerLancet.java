package com.ss.android.ugc.aweme.lancet.network;

import android.os.Build;
import javax.net.ssl.X509TrustManager;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class TrustManagerLancet {
    public static Object lock = new Object();

    public static X509TrustManager platformTrustManager() {
        X509TrustManager x509TrustManager;
        if (Build.VERSION.SDK_INT < 26) {
            synchronized (lock) {
                x509TrustManager = (X509TrustManager) Origin.call();
            }
            return x509TrustManager;
        }
        return (X509TrustManager) Origin.call();
    }
}
