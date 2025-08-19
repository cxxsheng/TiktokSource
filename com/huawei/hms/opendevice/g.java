package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.secure.android.common.util.IOUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;

/* loaded from: classes3.dex */
public abstract class g {

    public enum a {
        GET("GET"),
        POST("POST");

        public String a;

        public String a() {
            return this.a;
        }

        a(String str) {
            this.a = str;
        }
    }

    public static HttpsURLConnection a(Context context, String str, Map<String, String> map, String str2) throws JSONException, IOException {
        String value;
        URLConnection uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
        if (uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection == null) {
            HMSLog.e("PushHttpsClient", "urlConnection is null");
            return null;
        }
        if (uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
            try {
                SecureSSLSocketFactory secureSSLSocketFactory = SecureSSLSocketFactory.getInstance(context);
                if (secureSSLSocketFactory != null) {
                    httpsURLConnection.setSSLSocketFactory(secureSSLSocketFactory);
                    httpsURLConnection.setHostnameVerifier(SecureSSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                    httpsURLConnection.setRequestMethod(str2);
                    httpsURLConnection.setConnectTimeout(15000);
                    httpsURLConnection.setReadTimeout(15000);
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpsURLConnection, "Content-type", "application/json; charset=UTF-8");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpsURLConnection, "Connection", "close");
                    if (map != null && map.size() >= 1) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            String key = entry.getKey();
                            if (!TextUtils.isEmpty(key)) {
                                if (entry.getValue() == null) {
                                    value = "";
                                } else {
                                    value = entry.getValue();
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpsURLConnection, key, URLEncoder.encode(value, "UTF-8"));
                            }
                        }
                    }
                    return httpsURLConnection;
                }
                HMSLog.e("PushHttpsClient", "No ssl socket factory set.");
                return null;
            } catch (IOException | IllegalAccessException | IllegalArgumentException | KeyManagementException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to new TLSSocketFactory instance.");
                sb.append(e.getMessage());
                HMSLog.e("PushHttpsClient", StringBuilderCache.release(sb));
                throw new IOException("Failed to create SSLSocketFactory.");
            }
        }
        HMSLog.e("PushHttpsClient", "current request is http not allow connection");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.BufferedOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static String a(Context context, String str, String str2, Map<String, String> map) throws Throwable {
        HttpsURLConnection httpsURLConnectionA;
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
        BufferedInputStream bufferedInputStream;
        ?? bufferedOutputStream;
        ?? r5;
        BufferedInputStream bufferedInputStream2 = null;
        if (str2 == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = -1;
        try {
            try {
                httpsURLConnectionA = a(context, str, map, a.POST.a());
                if (httpsURLConnectionA == null) {
                    IOUtil.closeSecure((OutputStream) null);
                    IOUtil.closeSecure((InputStream) null);
                    IOUtil.closeSecure((InputStream) null);
                    p.a(httpsURLConnectionA);
                    HMSLog.i("PushHttpsClient", "close connection");
                    return null;
                }
                try {
                    bufferedOutputStream = new BufferedOutputStream(httpsURLConnectionA.getOutputStream());
                    try {
                        bufferedOutputStream.write(str2.getBytes("UTF-8"));
                        bufferedOutputStream.flush();
                        iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpsURLConnectionA);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("https post response code: ");
                        sb.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                        HMSLog.d("PushHttpsClient", StringBuilderCache.release(sb));
                        if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode >= 400) {
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(httpsURLConnectionA);
                        } else {
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpsURLConnectionA);
                        }
                    } catch (IOException unused) {
                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                    } catch (RuntimeException unused2) {
                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                    } catch (Exception unused3) {
                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                    }
                    try {
                        bufferedInputStream = new BufferedInputStream(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                        try {
                            String strA = p.a((InputStream) bufferedInputStream);
                            IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                            IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                            IOUtil.closeSecure((InputStream) bufferedInputStream);
                            p.a(httpsURLConnectionA);
                            HMSLog.i("PushHttpsClient", "close connection");
                            return strA;
                        } catch (IOException unused4) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("https execute encounter IOException - http code:");
                            sb2.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                            HMSLog.w("PushHttpsClient", StringBuilderCache.release(sb2));
                            r5 = bufferedOutputStream;
                            IOUtil.closeSecure((OutputStream) r5);
                            IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                            IOUtil.closeSecure((InputStream) bufferedInputStream);
                            p.a(httpsURLConnectionA);
                            HMSLog.i("PushHttpsClient", "close connection");
                            return null;
                        } catch (RuntimeException unused5) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("https execute encounter RuntimeException - http code:");
                            sb3.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                            HMSLog.w("PushHttpsClient", StringBuilderCache.release(sb3));
                            r5 = bufferedOutputStream;
                            IOUtil.closeSecure((OutputStream) r5);
                            IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                            IOUtil.closeSecure((InputStream) bufferedInputStream);
                            p.a(httpsURLConnectionA);
                            HMSLog.i("PushHttpsClient", "close connection");
                            return null;
                        } catch (Exception unused6) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("https execute encounter unknown exception - http code:");
                            sb4.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                            HMSLog.w("PushHttpsClient", StringBuilderCache.release(sb4));
                            r5 = bufferedOutputStream;
                            IOUtil.closeSecure((OutputStream) r5);
                            IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                            IOUtil.closeSecure((InputStream) bufferedInputStream);
                            p.a(httpsURLConnectionA);
                            HMSLog.i("PushHttpsClient", "close connection");
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedInputStream2 = bufferedInputStream;
                            IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                            IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                            IOUtil.closeSecure((InputStream) bufferedInputStream2);
                            p.a(httpsURLConnectionA);
                            HMSLog.i("PushHttpsClient", "close connection");
                            throw th;
                        }
                    } catch (IOException unused7) {
                        bufferedInputStream = null;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("https execute encounter IOException - http code:");
                        sb22.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                        HMSLog.w("PushHttpsClient", StringBuilderCache.release(sb22));
                        r5 = bufferedOutputStream;
                        IOUtil.closeSecure((OutputStream) r5);
                        IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                        IOUtil.closeSecure((InputStream) bufferedInputStream);
                        p.a(httpsURLConnectionA);
                        HMSLog.i("PushHttpsClient", "close connection");
                        return null;
                    } catch (RuntimeException unused8) {
                        bufferedInputStream = null;
                        StringBuilder sb32 = StringBuilderCache.get();
                        sb32.append("https execute encounter RuntimeException - http code:");
                        sb32.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                        HMSLog.w("PushHttpsClient", StringBuilderCache.release(sb32));
                        r5 = bufferedOutputStream;
                        IOUtil.closeSecure((OutputStream) r5);
                        IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                        IOUtil.closeSecure((InputStream) bufferedInputStream);
                        p.a(httpsURLConnectionA);
                        HMSLog.i("PushHttpsClient", "close connection");
                        return null;
                    } catch (Exception unused9) {
                        bufferedInputStream = null;
                        StringBuilder sb42 = StringBuilderCache.get();
                        sb42.append("https execute encounter unknown exception - http code:");
                        sb42.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                        HMSLog.w("PushHttpsClient", StringBuilderCache.release(sb42));
                        r5 = bufferedOutputStream;
                        IOUtil.closeSecure((OutputStream) r5);
                        IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                        IOUtil.closeSecure((InputStream) bufferedInputStream);
                        p.a(httpsURLConnectionA);
                        HMSLog.i("PushHttpsClient", "close connection");
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException unused10) {
                    bufferedOutputStream = 0;
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                    bufferedInputStream = null;
                    StringBuilder sb222 = StringBuilderCache.get();
                    sb222.append("https execute encounter IOException - http code:");
                    sb222.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                    HMSLog.w("PushHttpsClient", StringBuilderCache.release(sb222));
                    r5 = bufferedOutputStream;
                    IOUtil.closeSecure((OutputStream) r5);
                    IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                    IOUtil.closeSecure((InputStream) bufferedInputStream);
                    p.a(httpsURLConnectionA);
                    HMSLog.i("PushHttpsClient", "close connection");
                    return null;
                } catch (RuntimeException unused11) {
                    bufferedOutputStream = 0;
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                    bufferedInputStream = null;
                    StringBuilder sb322 = StringBuilderCache.get();
                    sb322.append("https execute encounter RuntimeException - http code:");
                    sb322.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                    HMSLog.w("PushHttpsClient", StringBuilderCache.release(sb322));
                    r5 = bufferedOutputStream;
                    IOUtil.closeSecure((OutputStream) r5);
                    IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                    IOUtil.closeSecure((InputStream) bufferedInputStream);
                    p.a(httpsURLConnectionA);
                    HMSLog.i("PushHttpsClient", "close connection");
                    return null;
                } catch (Exception unused12) {
                    bufferedOutputStream = 0;
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                    bufferedInputStream = null;
                    StringBuilder sb422 = StringBuilderCache.get();
                    sb422.append("https execute encounter unknown exception - http code:");
                    sb422.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                    HMSLog.w("PushHttpsClient", StringBuilderCache.release(sb422));
                    r5 = bufferedOutputStream;
                    IOUtil.closeSecure((OutputStream) r5);
                    IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                    IOUtil.closeSecure((InputStream) bufferedInputStream);
                    p.a(httpsURLConnectionA);
                    HMSLog.i("PushHttpsClient", "close connection");
                    return null;
                } catch (Throwable th4) {
                    th = th4;
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                    bufferedInputStream = null;
                    bufferedOutputStream = bufferedInputStream2;
                    bufferedInputStream2 = bufferedInputStream;
                    IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                    IOUtil.closeSecure(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                    IOUtil.closeSecure((InputStream) bufferedInputStream2);
                    p.a(httpsURLConnectionA);
                    HMSLog.i("PushHttpsClient", "close connection");
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream2 = r5;
            }
        } catch (IOException unused13) {
            httpsURLConnectionA = null;
        } catch (RuntimeException unused14) {
            httpsURLConnectionA = null;
        } catch (Exception unused15) {
            httpsURLConnectionA = null;
        } catch (Throwable th6) {
            th = th6;
            httpsURLConnectionA = null;
            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
            bufferedInputStream = null;
        }
    }
}
