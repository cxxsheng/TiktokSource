package com.bytedance.sdk.openadsdk.api.plugin.yv;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes3.dex */
public class z {
    public z() {
    }

    public static final class yv {
        public static final z yv = new z();
    }

    public static z yv() {
        return yv.yv;
    }

    private X509TrustManager fo() throws NoSuchAlgorithmException, IOException, KeyStoreException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException(O.C("Unexpected default trust managers:", Arrays.toString(trustManagers)));
        } catch (GeneralSecurityException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.yv.z", "fo", "java/security/GeneralSecurityException", ProfileManager.VERSION);
            throw new IOException("No System TLS", e);
        }
    }

    private SSLSocketFactory yv(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.yv.z", "yv", "java/security/GeneralSecurityException", ProfileManager.VERSION);
            throw new IOException("No System TLS", e);
        }
    }

    public static byte[] yv(InputStream inputStream, int i) throws IOException {
        if (inputStream == null) {
            return null;
        }
        if (i < 1) {
            i = 1;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[i];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 != -1) {
                byteArrayOutputStream.write(bArr, 0, i2);
            } else {
                byteArrayOutputStream.close();
                inputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static String yv(String str, String str2) {
        if (str != null) {
            String[] strArrSplit = str.split(";", 0);
            for (int i = 1; i < strArrSplit.length; i++) {
                String[] strArrSplit2 = strArrSplit[i].trim().split("=", 0);
                if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                    return strArrSplit2[1];
                }
            }
        }
        return str2;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00a4: MOVE (r9 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:50725028), block:B:37:0x00a4 */
    public String yv(boolean z, String str, byte[] bArr) throws Throwable {
        HttpURLConnection httpURLConnection;
        HttpsURLConnection httpsURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
        } catch (Throwable th) {
            th = th;
            httpURLConnection2 = httpURLConnection;
        }
        try {
            try {
                URL url = new URL(str);
                HttpsURLConnection.setDefaultSSLSocketFactory(yv(fo()));
                httpsURLConnection = (HttpsURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.yv.z", "yv", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
            try {
                httpsURLConnection.setConnectTimeout(5000);
                httpsURLConnection.setHostnameVerifier(com.bytedance.sdk.openadsdk.api.plugin.yv.yv.yv);
                if (z && bArr != null && bArr.length != 0) {
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setFixedLengthStreamingMode(bArr.length);
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpsURLConnection.getOutputStream());
                    bufferedOutputStream.write(bArr);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                    httpsURLConnection.setRequestMethod("POST");
                } else {
                    httpsURLConnection.setRequestMethod("GET");
                }
                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpsURLConnection);
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode >= 200 && iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode < 300) {
                    String str2 = new String(yv(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpsURLConnection), 1024), yv(httpsURLConnection.getHeaderField("Content-Type"), "utf-8"));
                    try {
                        httpsURLConnection.disconnect();
                        return str2;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.sd.openadsdk.api.plu.yv.z", "yv", "java/lang/Exception", ProfileManager.VERSION);
                        return str2;
                    }
                }
                httpsURLConnection.disconnect();
                return null;
            } catch (Exception e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.yv.z", "yv", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                    return null;
                }
                return null;
            }
        } catch (Exception e4) {
            e = e4;
            httpsURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (httpURLConnection2 != null) {
                try {
                    httpURLConnection2.disconnect();
                    throw th;
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.sd.openadsdk.api.plu.yv.z", "yv", "java/lang/Exception", ProfileManager.VERSION);
                    throw th;
                }
            }
            throw th;
        }
    }
}
