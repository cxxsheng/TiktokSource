package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.ssl.util.g;
import com.huawei.secure.android.common.ssl.util.j;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes3.dex */
public class c implements X509TrustManager {
    public X509Certificate a;
    public List<X509TrustManager> b = new ArrayList();

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<X509TrustManager> it = this.b.iterator();
            while (it.hasNext()) {
                arrayList.addAll(Arrays.asList(it.next().getAcceptedIssuers()));
            }
            return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAcceptedIssuers exception : ");
            sb.append(e.getMessage());
            g.b("WebViewX509TrustManger", StringBuilderCache.release(sb));
            return new X509Certificate[0];
        }
    }

    public c(Context context) {
        if (context != null) {
            com.huawei.secure.android.common.ssl.util.c.a(context);
            X509Certificate x509CertificateB = new j(context).b();
            this.a = x509CertificateB;
            if (x509CertificateB != null) {
                return;
            } else {
                throw new NullPointerException("WebViewX509TrustManger cannot get cbg root ca");
            }
        }
        throw new NullPointerException("WebViewX509TrustManger context is null");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        g.c("WebViewX509TrustManger", "checkClientTrusted");
        if (!this.b.isEmpty()) {
            this.b.get(0).checkClientTrusted(x509CertificateArr, str);
            return;
        }
        throw new CertificateException("checkClientTrusted CertificateException");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        g.c("WebViewX509TrustManger", "checkServerTrusted");
        for (int i = 0; i < x509CertificateArr.length; i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkServerTrusted ");
            sb.append(i);
            sb.append(" : ");
            sb.append(x509CertificateArr[i].getIssuerDN().getName());
            g.a("WebViewX509TrustManger", StringBuilderCache.release(sb));
        }
        X509Certificate[] x509CertificateArr2 = new X509Certificate[x509CertificateArr.length];
        for (int i2 = 0; i2 < x509CertificateArr.length; i2++) {
            x509CertificateArr2[i2] = x509CertificateArr[(x509CertificateArr.length - 1) - i2];
        }
        CertificateException certificateException = new CertificateException("CBG root CA CertificateException");
        try {
            if (!com.huawei.secure.android.common.ssl.util.b.a(this.a, x509CertificateArr2)) {
                throw certificateException;
            }
        } catch (InvalidKeyException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkServerTrusted InvalidKeyException: ");
            sb2.append(e.getMessage());
            g.b("WebViewX509TrustManger", StringBuilderCache.release(sb2));
            throw certificateException;
        } catch (NoSuchAlgorithmException e2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("checkServerTrusted NoSuchAlgorithmException: ");
            sb3.append(e2.getMessage());
            g.b("WebViewX509TrustManger", StringBuilderCache.release(sb3));
            throw certificateException;
        } catch (NoSuchProviderException e3) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("checkServerTrusted NoSuchProviderException: ");
            sb4.append(e3.getMessage());
            g.b("WebViewX509TrustManger", StringBuilderCache.release(sb4));
            throw certificateException;
        } catch (SignatureException e4) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("checkServerTrusted SignatureException: ");
            sb5.append(e4.getMessage());
            g.b("WebViewX509TrustManger", StringBuilderCache.release(sb5));
            throw certificateException;
        } catch (CertificateException e5) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("checkServerTrusted CertificateException: ");
            sb6.append(e5.getMessage());
            g.b("WebViewX509TrustManger", StringBuilderCache.release(sb6));
            throw e5;
        }
    }
}
