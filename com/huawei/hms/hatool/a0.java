package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.json.JSONException;

/* loaded from: classes3.dex */
public abstract class a0 {

    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    public static b0 a(String str, byte[] bArr, Map<String, String> map) {
        return a(str, bArr, map, "POST");
    }

    public static b0 a(String str, byte[] bArr, Map<String, String> map, String str2) throws Throwable {
        HttpURLConnection httpURLConnectionA;
        OutputStream outputStream;
        BufferedOutputStream bufferedOutputStream;
        if (TextUtils.isEmpty(str)) {
            return new b0(-100, "");
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = -102;
        try {
            try {
                httpURLConnectionA = a(str, bArr.length, map, str2);
                try {
                    if (httpURLConnectionA == null) {
                        b0 b0Var = new b0(-101, "");
                        t0.a((Closeable) null);
                        t0.a((Closeable) null);
                        return b0Var;
                    }
                    outputStream = httpURLConnectionA.getOutputStream();
                    try {
                        bufferedOutputStream = new BufferedOutputStream(outputStream);
                    } catch (a unused) {
                    } catch (SecurityException unused2) {
                    } catch (ConnectException unused3) {
                    } catch (UnknownHostException unused4) {
                    } catch (SSLHandshakeException unused5) {
                    } catch (SSLPeerUnverifiedException unused6) {
                    } catch (IOException unused7) {
                    }
                    try {
                        bufferedOutputStream.write(bArr);
                        bufferedOutputStream.flush();
                        iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionA);
                        b0 b0Var2 = new b0(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, b(httpURLConnectionA));
                        t0.a((Closeable) bufferedOutputStream);
                        t0.a((Closeable) outputStream);
                        t0.a(httpURLConnectionA);
                        return b0Var2;
                    } catch (a unused8) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        y.f("hmsSdk", "PostRequest(byte[]): No ssl socket factory set!");
                        b0 b0Var3 = new b0(-101, "");
                        t0.a((Closeable) bufferedOutputStream2);
                        t0.a((Closeable) outputStream);
                        if (httpURLConnectionA != null) {
                            t0.a(httpURLConnectionA);
                        }
                        return b0Var3;
                    } catch (SecurityException unused9) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        y.f("hmsSdk", "SecurityException with HttpClient. Please check INTERNET permission.");
                        b0 b0Var4 = new b0(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, "");
                        t0.a((Closeable) bufferedOutputStream2);
                        t0.a((Closeable) outputStream);
                        if (httpURLConnectionA != null) {
                            t0.a(httpURLConnectionA);
                        }
                        return b0Var4;
                    } catch (ConnectException unused10) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        y.f("hmsSdk", "Network is unreachable or Connection refused");
                        b0 b0Var5 = new b0(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, "");
                        t0.a((Closeable) bufferedOutputStream2);
                        t0.a((Closeable) outputStream);
                        if (httpURLConnectionA != null) {
                            t0.a(httpURLConnectionA);
                        }
                        return b0Var5;
                    } catch (UnknownHostException unused11) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        y.f("hmsSdk", "No address associated with hostname or No network");
                        b0 b0Var6 = new b0(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, "");
                        t0.a((Closeable) bufferedOutputStream2);
                        t0.a((Closeable) outputStream);
                        if (httpURLConnectionA != null) {
                            t0.a(httpURLConnectionA);
                        }
                        return b0Var6;
                    } catch (SSLHandshakeException unused12) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        y.f("hmsSdk", "Chain validation failed,Certificate expired");
                        b0 b0Var7 = new b0(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, "");
                        t0.a((Closeable) bufferedOutputStream2);
                        t0.a((Closeable) outputStream);
                        if (httpURLConnectionA != null) {
                            t0.a(httpURLConnectionA);
                        }
                        return b0Var7;
                    } catch (SSLPeerUnverifiedException unused13) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        y.f("hmsSdk", "Certificate has not been verified,Request is restricted!");
                        b0 b0Var8 = new b0(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, "");
                        t0.a((Closeable) bufferedOutputStream2);
                        t0.a((Closeable) outputStream);
                        if (httpURLConnectionA != null) {
                            t0.a(httpURLConnectionA);
                        }
                        return b0Var8;
                    } catch (IOException unused14) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        y.f("hmsSdk", "events PostRequest(byte[]): IOException occurred.");
                        b0 b0Var9 = new b0(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, "");
                        t0.a((Closeable) bufferedOutputStream2);
                        t0.a((Closeable) outputStream);
                        if (httpURLConnectionA != null) {
                            t0.a(httpURLConnectionA);
                        }
                        return b0Var9;
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream2 = bufferedOutputStream;
                        t0.a((Closeable) bufferedOutputStream2);
                        t0.a((Closeable) outputStream);
                        if (httpURLConnectionA != null) {
                            t0.a(httpURLConnectionA);
                        }
                        throw th;
                    }
                } catch (a unused15) {
                    outputStream = null;
                } catch (SecurityException unused16) {
                    outputStream = null;
                } catch (ConnectException unused17) {
                    outputStream = null;
                } catch (UnknownHostException unused18) {
                    outputStream = null;
                } catch (SSLHandshakeException unused19) {
                    outputStream = null;
                } catch (SSLPeerUnverifiedException unused20) {
                    outputStream = null;
                } catch (IOException unused21) {
                    outputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (a unused22) {
            httpURLConnectionA = null;
            outputStream = null;
        } catch (SecurityException unused23) {
            httpURLConnectionA = null;
            outputStream = null;
        } catch (ConnectException unused24) {
            httpURLConnectionA = null;
            outputStream = null;
        } catch (UnknownHostException unused25) {
            httpURLConnectionA = null;
            outputStream = null;
        } catch (SSLHandshakeException unused26) {
            httpURLConnectionA = null;
            outputStream = null;
        } catch (SSLPeerUnverifiedException unused27) {
            httpURLConnectionA = null;
            outputStream = null;
        } catch (IOException unused28) {
            httpURLConnectionA = null;
            outputStream = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnectionA = null;
            outputStream = null;
        }
    }

    public static HttpURLConnection a(String str, int i, Map<String, String> map, String str2) throws ProtocolException, JSONException, a {
        if (TextUtils.isEmpty(str)) {
            y.b("hmsSdk", "CreateConnection: invalid urlPath.");
            return null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
        a(httpURLConnection);
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setDoOutput(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Content-Type", "application/json; charset=UTF-8");
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Content-Length", String.valueOf(i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Connection", "close");
        if (map != null && map.size() >= 1) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && !TextUtils.isEmpty(key)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, key, entry.getValue());
                }
            }
        }
        return httpURLConnection;
    }

    public static void a(HttpURLConnection httpURLConnection) throws a {
        String str;
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            try {
                SecureSSLSocketFactory secureSSLSocketFactory = SecureSSLSocketFactory.getInstance(b.i());
                if (secureSSLSocketFactory != null) {
                    httpsURLConnection.setSSLSocketFactory(secureSSLSocketFactory);
                    httpsURLConnection.setHostnameVerifier(new StrictHostnameVerifier());
                    return;
                }
            } catch (IOException unused) {
                str = "getSocketFactory(): IO Exception!";
                y.f("hmsSdk", str);
                throw new a("No ssl socket factory set");
            } catch (IllegalAccessException unused2) {
                str = "getSocketFactory(): Illegal Access Exception ";
                y.f("hmsSdk", str);
                throw new a("No ssl socket factory set");
            } catch (KeyStoreException unused3) {
                str = "getSocketFactory(): Key Store exception";
                y.f("hmsSdk", str);
                throw new a("No ssl socket factory set");
            } catch (NoSuchAlgorithmException unused4) {
                str = "getSocketFactory(): Algorithm Exception!";
                y.f("hmsSdk", str);
                throw new a("No ssl socket factory set");
            } catch (GeneralSecurityException unused5) {
                str = "getSocketFactory(): General Security Exception";
                y.f("hmsSdk", str);
                throw new a("No ssl socket factory set");
            }
            throw new a("No ssl socket factory set");
        }
    }

    public static String b(HttpURLConnection httpURLConnection) {
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
        try {
            try {
                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                return t0.a(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
            } catch (IOException unused) {
                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("When Response Content From Connection inputStream operation exception! ");
                sb.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                y.f("hmsSdk", StringBuilderCache.release(sb));
                t0.a((Closeable) inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                return "";
            }
        } finally {
            t0.a((Closeable) inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
        }
    }
}
