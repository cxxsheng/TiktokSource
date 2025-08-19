package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* loaded from: classes3.dex */
public class j {
    public Context a;

    public X509Certificate a() {
        return a("hmsincas.bks", "huawei cbg application integration ca");
    }

    public X509Certificate b() {
        return a("hmsrootcas.bks", "052root");
    }

    public j(Context context) {
        this.a = context;
    }

    public X509Certificate a(String str, String str2) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        X509Certificate x509Certificate = null;
        try {
            try {
                KeyStore keyStore = KeyStore.getInstance("bks");
                inputStreamOpen = this.a.getAssets().open(str);
                try {
                    inputStreamOpen.reset();
                    keyStore.load(inputStreamOpen, "".toCharArray());
                    x509Certificate = (X509Certificate) keyStore.getCertificate(str2);
                } catch (IOException e) {
                    e = e;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadBksCA: exception : ");
                    sb.append(e.getMessage());
                    g.b("X509CertificateUtil", StringBuilderCache.release(sb));
                    f.a(inputStreamOpen);
                    return x509Certificate;
                } catch (KeyStoreException e2) {
                    e = e2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadBksCA: exception : ");
                    sb2.append(e.getMessage());
                    g.b("X509CertificateUtil", StringBuilderCache.release(sb2));
                    f.a(inputStreamOpen);
                    return x509Certificate;
                } catch (NoSuchAlgorithmException e3) {
                    e = e3;
                    StringBuilder sb22 = StringBuilderCache.get();
                    sb22.append("loadBksCA: exception : ");
                    sb22.append(e.getMessage());
                    g.b("X509CertificateUtil", StringBuilderCache.release(sb22));
                    f.a(inputStreamOpen);
                    return x509Certificate;
                } catch (CertificateException e4) {
                    e = e4;
                    StringBuilder sb222 = StringBuilderCache.get();
                    sb222.append("loadBksCA: exception : ");
                    sb222.append(e.getMessage());
                    g.b("X509CertificateUtil", StringBuilderCache.release(sb222));
                    f.a(inputStreamOpen);
                    return x509Certificate;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpen;
                f.a(inputStream);
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            inputStreamOpen = null;
            StringBuilder sb2222 = StringBuilderCache.get();
            sb2222.append("loadBksCA: exception : ");
            sb2222.append(e.getMessage());
            g.b("X509CertificateUtil", StringBuilderCache.release(sb2222));
            f.a(inputStreamOpen);
            return x509Certificate;
        } catch (KeyStoreException e6) {
            e = e6;
            inputStreamOpen = null;
            StringBuilder sb22222 = StringBuilderCache.get();
            sb22222.append("loadBksCA: exception : ");
            sb22222.append(e.getMessage());
            g.b("X509CertificateUtil", StringBuilderCache.release(sb22222));
            f.a(inputStreamOpen);
            return x509Certificate;
        } catch (NoSuchAlgorithmException e7) {
            e = e7;
            inputStreamOpen = null;
            StringBuilder sb222222 = StringBuilderCache.get();
            sb222222.append("loadBksCA: exception : ");
            sb222222.append(e.getMessage());
            g.b("X509CertificateUtil", StringBuilderCache.release(sb222222));
            f.a(inputStreamOpen);
            return x509Certificate;
        } catch (CertificateException e8) {
            e = e8;
            inputStreamOpen = null;
            StringBuilder sb2222222 = StringBuilderCache.get();
            sb2222222.append("loadBksCA: exception : ");
            sb2222222.append(e.getMessage());
            g.b("X509CertificateUtil", StringBuilderCache.release(sb2222222));
            f.a(inputStreamOpen);
            return x509Certificate;
        } catch (Throwable th2) {
            th = th2;
            f.a(inputStream);
            throw th;
        }
        f.a(inputStreamOpen);
        return x509Certificate;
    }
}
