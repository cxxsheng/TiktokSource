package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.ssl.util.BksUtil;
import com.huawei.secure.android.common.ssl.util.f;
import com.huawei.secure.android.common.ssl.util.g;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes3.dex */
public class SecureX509TrustManager implements X509TrustManager {
    public static final String c = "SecureX509TrustManager";
    public List<X509TrustManager> a;
    public X509Certificate[] b;

    public X509Certificate[] getChain() {
        return this.b;
    }

    public List<X509TrustManager> getX509TrustManagers() {
        return this.a;
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<X509TrustManager> it = this.a.iterator();
            while (it.hasNext()) {
                arrayList.addAll(Arrays.asList(it.next().getAcceptedIssuers()));
            }
            return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        } catch (Exception e) {
            String str = c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAcceptedIssuers exception : ");
            sb.append(e.getMessage());
            g.b(str, StringBuilderCache.release(sb));
            return new X509Certificate[0];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        g.c(c, "loadSystemCA");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            keyStore.load(null, null);
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            trustManagerFactory.init(keyStore);
            for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                if (trustManager instanceof X509TrustManager) {
                    this.a.add(trustManager);
                }
            }
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            String str = c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadSystemCA: exception : ");
            sb.append(e.getMessage());
            g.b(str, StringBuilderCache.release(sb));
        }
        String str2 = c;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadSystemCA: cost : ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append(" ms");
        g.a(str2, StringBuilderCache.release(sb2));
    }

    public void setChain(X509Certificate[] x509CertificateArr) {
        this.b = x509CertificateArr;
    }

    public void setX509TrustManagers(List<X509TrustManager> list) {
        this.a = list;
    }

    public SecureX509TrustManager(String str) {
        this(str, false);
    }

    public SecureX509TrustManager(Context context) {
        this(context, false);
    }

    private void a(InputStream inputStream) {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            KeyStore keyStore = KeyStore.getInstance("bks");
            keyStore.load(inputStream, "".toCharArray());
            trustManagerFactory.init(keyStore);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            for (TrustManager trustManager : trustManagers) {
                if (trustManager instanceof X509TrustManager) {
                    this.a.add((X509TrustManager) trustManager);
                }
            }
        } finally {
            f.a(inputStream);
        }
    }

    private void a(Context context) {
        String str = c;
        g.c(str, "loadBksCA");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InputStream filesBksIS = BksUtil.getFilesBksIS(context);
        if (filesBksIS != null) {
            try {
                g.c(str, "get bks not from assets");
                a(filesBksIS);
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
                String str2 = c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadBksCA: exception : ");
                sb.append(e.getMessage());
                g.b(str2, StringBuilderCache.release(sb));
            }
        } else {
            g.c(c, " get bks from assets ");
            a(context.getAssets().open("hmsrootcas.bks"));
        }
        String str3 = c;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadBksCA: cost : ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append(" ms");
        g.a(str3, StringBuilderCache.release(sb2));
    }

    public SecureX509TrustManager(InputStream inputStream, String str) {
        this.a = new ArrayList();
        a(inputStream, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        g.c(c, "checkClientTrusted: ");
        Iterator<X509TrustManager> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                it.next().checkServerTrusted(x509CertificateArr, str);
                return;
            } catch (CertificateException e) {
                String str2 = c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkServerTrusted CertificateException");
                sb.append(e.getMessage());
                g.b(str2, StringBuilderCache.release(sb));
            }
        }
        throw new CertificateException("checkServerTrusted CertificateException");
    }

    public SecureX509TrustManager(String str, boolean z) throws Throwable {
        FileInputStream fileInputStream;
        this.a = new ArrayList();
        try {
            fileInputStream = new FileInputStream(str);
            try {
                a(fileInputStream, "");
                f.a((InputStream) fileInputStream);
                if (z) {
                    a();
                }
            } catch (Throwable th) {
                th = th;
                f.a((InputStream) fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    public SecureX509TrustManager(Context context, boolean z) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        this.a = new ArrayList();
        if (context != null) {
            com.huawei.secure.android.common.ssl.util.c.a(context);
            if (z) {
                a();
            }
            a(context);
            if (!this.a.isEmpty()) {
                return;
            } else {
                throw new CertificateException("X509TrustManager is empty");
            }
        }
        throw new IllegalArgumentException("context is null");
    }

    private void a(InputStream inputStream, String str) {
        if (inputStream != null && str != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                try {
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
                    KeyStore keyStore = KeyStore.getInstance("bks");
                    keyStore.load(inputStream, str.toCharArray());
                    trustManagerFactory.init(keyStore);
                    TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                    for (TrustManager trustManager : trustManagers) {
                        if (trustManager instanceof X509TrustManager) {
                            this.a.add((X509TrustManager) trustManager);
                        }
                    }
                } finally {
                    f.a(inputStream);
                }
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
                String str2 = c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadInputStream: exception : ");
                sb.append(e.getMessage());
                g.b(str2, StringBuilderCache.release(sb));
                f.a(inputStream);
            }
            String str3 = c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadInputStream: cost : ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb2.append(" ms");
            g.a(str3, StringBuilderCache.release(sb2));
            return;
        }
        throw new IllegalArgumentException("inputstream or trustPwd is null");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        setChain(x509CertificateArr);
        String str2 = c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkServerTrusted begin ,server ca chain size is : ");
        sb.append(x509CertificateArr.length);
        sb.append(" ,auth type is : ");
        sb.append(str);
        g.c(str2, StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            String str3 = c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("server ca chain: getSubjectDN is :");
            sb2.append(x509Certificate.getSubjectDN());
            g.a(str3, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("IssuerDN :");
            sb3.append(x509Certificate.getIssuerDN());
            g.a(str3, StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("SerialNumber : ");
            sb4.append(x509Certificate.getSerialNumber());
            g.a(str3, StringBuilderCache.release(sb4));
        }
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                String str4 = c;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("check server i : ");
                sb5.append(i);
                g.c(str4, StringBuilderCache.release(sb5));
                X509TrustManager x509TrustManager = this.a.get(i);
                X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
                if (acceptedIssuers != null) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("client root ca size is : ");
                    sb6.append(acceptedIssuers.length);
                    g.c(str4, StringBuilderCache.release(sb6));
                    for (X509Certificate x509Certificate2 : acceptedIssuers) {
                        String str5 = c;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("client root ca getIssuerDN :");
                        sb7.append(x509Certificate2.getIssuerDN());
                        g.a(str5, StringBuilderCache.release(sb7));
                    }
                }
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                String str6 = c;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("checkServerTrusted succeed ,root ca issuer is : ");
                sb8.append(x509CertificateArr[x509CertificateArr.length - 1].getIssuerDN());
                g.c(str6, StringBuilderCache.release(sb8));
                return;
            } catch (CertificateException e) {
                String str7 = c;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("checkServerTrusted error :");
                sb9.append(e.getMessage());
                sb9.append(" , time : ");
                sb9.append(i);
                g.b(str7, StringBuilderCache.release(sb9));
                if (i == size - 1) {
                    if (x509CertificateArr.length > 0) {
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("root ca issuer : ");
                        sb10.append(x509CertificateArr[x509CertificateArr.length - 1].getIssuerDN());
                        g.b(str7, StringBuilderCache.release(sb10));
                    }
                    throw e;
                }
            }
        }
        String str8 = c;
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("checkServerTrusted: cost : ");
        sb11.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb11.append(" ms");
        g.a(str8, StringBuilderCache.release(sb11));
    }

    public SecureX509TrustManager(InputStream inputStream, String str, boolean z) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        this.a = new ArrayList();
        if (z) {
            a();
        }
        a(inputStream, str);
    }
}
