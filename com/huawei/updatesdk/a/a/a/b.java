package com.huawei.updatesdk.a.a.a;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* loaded from: classes3.dex */
public class b {
    public HttpURLConnection a;

    public static class a {
        public String a;
        public int b;

        public String a() {
            return (String) com.huawei.updatesdk.service.e.a.a(this.a);
        }

        public int b() {
            return ((Integer) com.huawei.updatesdk.service.e.a.a(Integer.valueOf(this.b))).intValue();
        }
    }

    private HttpURLConnection a(String str, Context context) {
        HttpsURLConnection httpsURLConnection;
        URL url = new URL(str);
        Proxy proxyD = com.huawei.updatesdk.a.a.c.b.b.d(context);
        if ("https".equals(url.getProtocol())) {
            httpsURLConnection = (HttpsURLConnection) (proxyD == null ? GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url) : m724xea79aad2(url, proxyD));
            httpsURLConnection.setSSLSocketFactory(d.a(context));
            httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
        } else {
            httpsURLConnection = null;
        }
        return "http".equals(url.getProtocol()) ? (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url) : httpsURLConnection;
    }

    private byte[] a(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2 = null;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        dataOutputStream = new DataOutputStream(new GZIPOutputStream(byteArrayOutputStream, bArr.length));
                    } catch (IOException e) {
                        e = e;
                    }
                } catch (IOException e2) {
                    e = e2;
                    byteArrayOutputStream = null;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e3) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("HttpsUtil", "gzip error!", e3);
        }
        try {
            dataOutputStream.write(bArr, 0, bArr.length);
            dataOutputStream.flush();
            dataOutputStream.close();
        } catch (IOException e4) {
            e = e4;
            dataOutputStream2 = dataOutputStream;
            com.huawei.updatesdk.a.a.b.a.a.a.a("HttpsUtil", "gzip error!", e);
            if (dataOutputStream2 != null) {
                dataOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream2 = dataOutputStream;
            if (dataOutputStream2 != null) {
                try {
                    dataOutputStream2.close();
                    throw th;
                } catch (IOException e5) {
                    com.huawei.updatesdk.a.a.b.a.a.a.a("HttpsUtil", "gzip error!", e5);
                    throw th;
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: com_huawei_updatesdk_a_a_a_b_-1928844457_java_net_URL_openConnection, reason: not valid java name */
    public static URLConnection m724xea79aad2(URL url, Proxy proxy) {
        if (HeliosOptimize.shouldSkip(8400103, url)) {
            return url.openConnection(proxy);
        }
        Object[] objArr = {proxy};
        if (HeliosOptimize.shouldSkip(8400103, url, objArr)) {
            return url.openConnection(proxy);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/net/Proxy;)Ljava/net/URLConnection;");
        extraInfo.setHashTokenValue(-1928844457);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400103, "java/net/URL", "openConnection", url, objArr, "java.net.URLConnection", extraInfo);
        return resultPreInvoke.isIntercept() ? (URLConnection) resultPreInvoke.getReturnValue() : url.openConnection(proxy);
    }

    public a a(String str, String str2, String str3, String str4, Context context) throws Throwable {
        DataOutputStream dataOutputStream;
        a aVar = new a();
        BufferedInputStream bufferedInputStream = null;
        try {
            HttpURLConnection httpURLConnectionA = a(str, context);
            if (httpURLConnectionA == null) {
                com.huawei.updatesdk.a.a.c.d.a((Closeable) null);
                com.huawei.updatesdk.a.a.c.d.a((Closeable) null);
                return aVar;
            }
            try {
                this.a = httpURLConnectionA;
                httpURLConnectionA.setDoInput(true);
                httpURLConnectionA.setDoOutput(true);
                httpURLConnectionA.setUseCaches(false);
                httpURLConnectionA.setConnectTimeout(5000);
                httpURLConnectionA.setReadTimeout(10000);
                httpURLConnectionA.setRequestMethod("POST");
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnectionA, "Content-Type", "application/x-gzip");
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnectionA, "Content-Encoding", "gzip");
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnectionA, "Connection", "Keep-Alive");
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnectionA, "User-Agent", str4);
                dataOutputStream = new DataOutputStream(httpURLConnectionA.getOutputStream());
            } catch (Throwable th) {
                th = th;
                dataOutputStream = null;
                bufferedInputStream = null;
            }
            try {
                dataOutputStream.write(a(str2.getBytes(str3)));
                dataOutputStream.flush();
                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionA);
                aVar.b = iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode;
                bufferedInputStream = iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200 ? new BufferedInputStream(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionA)) : new BufferedInputStream(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(httpURLConnectionA));
                com.huawei.updatesdk.a.a.c.b bVar = new com.huawei.updatesdk.a.a.c.b();
                byte[] bArrB = com.huawei.updatesdk.a.a.a.a.a().b();
                while (true) {
                    int i = bufferedInputStream.read(bArrB);
                    if (i == -1) {
                        com.huawei.updatesdk.a.a.a.a.a().a(bArrB);
                        aVar.a = bVar.a();
                        httpURLConnectionA.disconnect();
                        com.huawei.updatesdk.a.a.c.d.a(dataOutputStream);
                        com.huawei.updatesdk.a.a.c.d.a(bufferedInputStream);
                        return aVar;
                    }
                    bVar.a(bArrB, i);
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnectionA.disconnect();
                com.huawei.updatesdk.a.a.c.d.a(dataOutputStream);
                com.huawei.updatesdk.a.a.c.d.a(bufferedInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = null;
        }
    }

    public void a() {
        HttpURLConnection httpURLConnection = this.a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
