package com.xiaomi.push;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes3.dex */
public class at {
    public static final AtomicReference<a<au>> a = new AtomicReference<>(a());

    /* renamed from: a, reason: collision with other field name */
    public static final Pattern f230a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([^\\s;]+)(.*)");
    public static final Pattern b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(.*?charset\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);
    public static final Pattern c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\<\\?xml\\s+.*?encoding\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);

    /* renamed from: a, reason: collision with other method in class */
    public static void m1224a() {
        b();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static Object m1220a(Context context) {
        if (context == null) {
            context = q.m1712a();
        }
        ConnectivityManager.NetworkCallback networkCallback = null;
        if (context == null || j.m1703a(context)) {
            return null;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().build();
            ConnectivityManager.NetworkCallback networkCallback2 = new ConnectivityManager.NetworkCallback() { // from class: com.xiaomi.push.at.1
                public AsyncContext _async_context;

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        com_xiaomi_push_at$1_fork_by_transmit_onAvailable(network);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public void com_xiaomi_push_at$1_fork_by_transmit_onAvailable(Network network) {
                    super.onAvailable(network);
                    at.b();
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    super.onLost(network);
                    at.b();
                }
            };
            try {
                connectivityManager.registerNetworkCallback(networkRequestBuild, networkCallback2);
                return networkCallback2;
            } catch (Throwable th) {
                th = th;
                networkCallback = networkCallback2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception occurred in adding network callback :");
                sb.append(th);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                return networkCallback;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void a(Context context, Object obj) {
        if (context == null || obj == null) {
            return;
        }
        try {
            if (obj instanceof ConnectivityManager.NetworkCallback) {
                ((ConnectivityManager) context.getSystemService("connectivity")).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) obj);
            }
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception occurred in removing network callback :");
            sb.append(th);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static au m1218a() {
        AtomicReference<a<au>> atomicReference = a;
        a<au> aVarA = atomicReference.get();
        if (aVarA == null) {
            return null;
        }
        try {
            if (aVarA.a()) {
                aVarA = a();
                atomicReference.set(aVarA);
            }
            if (!aVarA.isDone()) {
                aVarA.run();
            }
            return aVarA.get();
        } catch (Exception unused) {
            return null;
        }
    }

    public static InputStream a(Context context, URL url, boolean z, String str, String str2, Map<String, String> map, c cVar) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("context");
        }
        if (url == null) {
            throw new IllegalArgumentException("url");
        }
        URL url2 = !z ? new URL(a(url.toString())) : url;
        try {
            HttpURLConnection.setFollowRedirects(true);
            HttpURLConnection httpURLConnectionM1222a = m1222a(context, url2);
            httpURLConnectionM1222a.setConnectTimeout(10000);
            httpURLConnectionM1222a.setReadTimeout(15000);
            if (!TextUtils.isEmpty(str)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnectionM1222a, "User-Agent", str);
            }
            if (str2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnectionM1222a, "Cookie", str2);
            }
            if (map != null) {
                for (String str3 : map.keySet()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnectionM1222a, str3, map.get(str3));
                }
            }
            if (cVar != null && (url.getProtocol().equals("http") || url.getProtocol().equals("https"))) {
                cVar.a = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionM1222a);
                if (cVar.f231a == null) {
                    cVar.f231a = new HashMap();
                }
                int i = 0;
                while (true) {
                    String headerFieldKey = httpURLConnectionM1222a.getHeaderFieldKey(i);
                    String headerField = httpURLConnectionM1222a.getHeaderField(i);
                    if (headerFieldKey == null && headerField == null) {
                        break;
                    }
                    if (!TextUtils.isEmpty(headerFieldKey) && !TextUtils.isEmpty(headerField)) {
                        cVar.f231a.put(headerFieldKey, headerField);
                    }
                    i++;
                }
            }
            return new b(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionM1222a));
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IOException:");
            sb.append(e.getClass().getSimpleName());
            throw new IOException(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    public static String a(Context context, URL url, boolean z, String str, String str2, String str3) throws Throwable {
        InputStream inputStreamA;
        try {
            inputStreamA = a(context, url, z, str, str3);
            try {
                StringBuilder sb = new StringBuilder(1024);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamA, str2));
                char[] cArr = new char[4096];
                while (true) {
                    int i = bufferedReader.read(cArr);
                    if (-1 != i) {
                        sb.append(cArr, 0, i);
                    } else {
                        v.a((Closeable) inputStreamA);
                        return sb.toString();
                    }
                }
            } catch (Throwable th) {
                th = th;
                v.a((Closeable) inputStreamA);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamA = null;
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        new String();
        return String.format("%s&key=%s", str, az.a(String.format("%sbe988a6134bc8254465424e5a70ef037", str)));
    }

    public static String a(String str, Map<String, String> map, File file, String str2) {
        if (!file.exists()) {
            return null;
        }
        String name = file.getName();
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Connection", "Keep-Alive");
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Content-Type", "multipart/form-data;boundary=*****");
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.setFixedLengthStreamingMode(name.length() + 77 + ((int) file.length()) + str2.length());
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.writeBytes("--*****\r\n");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Content-Disposition: form-data; name=\"");
                sb.append(str2);
                sb.append("\";filename=\"");
                sb.append(file.getName());
                sb.append("\"");
                sb.append("\r\n");
                dataOutputStream.writeBytes(StringBuilderCache.release(sb));
                dataOutputStream.writeBytes("\r\n");
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        dataOutputStream.write(bArr, 0, i);
                        dataOutputStream.flush();
                    }
                    dataOutputStream.writeBytes("\r\n");
                    dataOutputStream.writeBytes("--");
                    dataOutputStream.writeBytes("*****");
                    dataOutputStream.writeBytes("--");
                    dataOutputStream.writeBytes("\r\n");
                    dataOutputStream.flush();
                    StringBuffer stringBuffer = new StringBuffer();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new b(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection))));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                stringBuffer.append(line);
                            } else {
                                String string = stringBuffer.toString();
                                v.a((Closeable) fileInputStream);
                                v.a(bufferedReader);
                                return string;
                            }
                        } catch (IOException e) {
                            e = e;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("IOException:");
                            sb2.append(e.getClass().getSimpleName());
                            throw new IOException(StringBuilderCache.release(sb2));
                        } catch (Throwable th) {
                            th = th;
                            throw new IOException(th.getMessage());
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                v.a((Closeable) null);
                v.a((Closeable) "--");
                throw th3;
            }
        } catch (IOException e3) {
            e = e3;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m1221a(Context context) {
        if (d(context)) {
            return "wifi";
        }
        au auVarM1218a = m1218a();
        if (auVarM1218a == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(auVarM1218a.m1228a());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(auVarM1218a.m1230b());
        return StringBuilderCache.release(sb).toLowerCase();
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0143: INVOKE (r3 I:java.io.Closeable) STATIC call: com.xiaomi.push.v.a(java.io.Closeable):void A[MD:(java.io.Closeable):void (m)] (LINE:1265), block:B:51:0x0140 */
    public static ar a(Context context, String str, String str2, Map<String, String> map, String str3) {
        Closeable closeableA;
        boolean zEqualsIgnoreCase;
        BufferedReader bufferedReader;
        OutputStream outputStream;
        ar arVar = new ar();
        try {
            try {
                try {
                    HttpURLConnection httpURLConnectionM1222a = m1222a(context, m1223a(str));
                    httpURLConnectionM1222a.setConnectTimeout(10000);
                    httpURLConnectionM1222a.setReadTimeout(15000);
                    if (str2 == null) {
                        str2 = "GET";
                    }
                    httpURLConnectionM1222a.setRequestMethod(str2);
                    int i = 0;
                    if (map != null) {
                        zEqualsIgnoreCase = "gzip".equalsIgnoreCase(map.get("Content-Encoding"));
                        for (String str4 : map.keySet()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnectionM1222a, str4, map.get(str4));
                        }
                    } else {
                        zEqualsIgnoreCase = false;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        httpURLConnectionM1222a.setDoOutput(true);
                        byte[] bytes = str3.getBytes();
                        if (zEqualsIgnoreCase) {
                            outputStream = new GZIPOutputStream(httpURLConnectionM1222a.getOutputStream());
                        } else {
                            outputStream = httpURLConnectionM1222a.getOutputStream();
                        }
                        try {
                            outputStream.write(bytes, 0, bytes.length);
                            outputStream.flush();
                            outputStream.close();
                        } catch (IOException e) {
                            e = e;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("err while request ");
                            sb.append(str);
                            sb.append(Constants.COLON_SEPARATOR);
                            sb.append(e.getClass().getSimpleName());
                            throw new IOException(StringBuilderCache.release(sb));
                        } catch (Throwable th) {
                            th = th;
                            throw new IOException(th.getMessage());
                        }
                    }
                    arVar.a = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionM1222a);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Http POST Response Code: ");
                    sb2.append(arVar.a);
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                    while (true) {
                        String headerFieldKey = httpURLConnectionM1222a.getHeaderFieldKey(i);
                        String headerField = httpURLConnectionM1222a.getHeaderField(i);
                        if (headerFieldKey == null && headerField == null) {
                            break;
                        }
                        arVar.f229a.put(headerFieldKey, headerField);
                        i = i + 1 + 1;
                    }
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(new b(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionM1222a))));
                    } catch (IOException unused) {
                        bufferedReader = new BufferedReader(new InputStreamReader(new b(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(httpURLConnectionM1222a))));
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                String property = System.getProperty("line.separator");
                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                    stringBuffer.append(line);
                    stringBuffer.append(property);
                }
                arVar.f228a = stringBuffer.toString();
                bufferedReader.close();
                v.a((Closeable) null);
                v.a((Closeable) null);
                return arVar;
            } catch (IOException e3) {
                e = e3;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("err while request ");
                sb3.append(str);
                sb3.append(Constants.COLON_SEPARATOR);
                sb3.append(e.getClass().getSimpleName());
                throw new IOException(StringBuilderCache.release(sb3));
            } catch (Throwable th3) {
                th = th3;
                throw new IOException(th.getMessage());
            }
        } catch (Throwable th4) {
            v.a((Closeable) null);
            v.a(closeableA);
            throw th4;
        }
    }

    public static String a(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                try {
                    stringBuffer.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                    stringBuffer.append("=");
                    stringBuffer.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
                    stringBuffer.append("&");
                } catch (UnsupportedEncodingException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed to convert from params map to string: ");
                    sb.append(e);
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("map: ");
                    sb2.append(map.toString());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                    return null;
                }
            }
        }
        if (stringBuffer.length() > 0) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }

    public static class a<T> extends FutureTask<T> {
        public CallbackRunnable _d_p;
        public long a;

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            this.a = SystemClock.elapsedRealtime();
            super.run();
        }

        public boolean a() {
            if (!j.m1703a(q.m1712a())) {
                if (isDone() && Math.abs(SystemClock.elapsedRealtime() - this.a) > 1800000) {
                    return true;
                }
                return false;
            }
            return true;
        }

        public a(Callable<T> callable) {
            super(callable);
        }
    }

    public static void b() {
        a.set(a());
    }

    public static class c {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public Map<String, String> f231a;

        public String toString() {
            return String.format("resCode = %1$d, headers = %2$s", Integer.valueOf(this.a), this.f231a.toString());
        }
    }

    public static a<au> a() {
        return new a<>(new Callable<au>() { // from class: com.xiaomi.push.at.2
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public au call() {
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
                Context contextM1712a = q.m1712a();
                if (contextM1712a != null) {
                    try {
                        ConnectivityManager connectivityManager = (ConnectivityManager) contextM1712a.getSystemService("connectivity");
                        if (connectivityManager != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null) {
                            return new au(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo);
                        }
                    } catch (Exception unused) {
                    }
                }
                return null;
            }
        });
    }

    public static final class b extends FilterInputStream {
        public boolean a;

        public b(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int i3;
            if (!this.a && (i3 = super.read(bArr, i, i2)) != -1) {
                return i3;
            }
            this.a = true;
            return -1;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static au m1219a(Context context) {
        return m1218a();
    }

    public static boolean c(Context context) {
        au auVarM1218a = m1218a();
        if (auVarM1218a != null && auVarM1218a.m1229a()) {
            return true;
        }
        return false;
    }

    public static int a(Context context) {
        au auVarM1218a = m1218a();
        if (auVarM1218a == null) {
            return -1;
        }
        return auVarM1218a.a();
    }

    public static boolean d(Context context) {
        au auVarM1218a = m1218a();
        if (auVarM1218a == null || 1 != auVarM1218a.a()) {
            return false;
        }
        return true;
    }

    public static boolean e(Context context) {
        au auVarM1219a = m1219a(context);
        if (auVarM1219a == null || auVarM1219a.a() != 0 || 20 != auVarM1219a.b()) {
            return false;
        }
        return true;
    }

    public static boolean f(Context context) {
        au auVarM1219a = m1219a(context);
        if (auVarM1219a == null || auVarM1219a.a() != 0 || 13 != auVarM1219a.b()) {
            return false;
        }
        return true;
    }

    public static boolean b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager));
            if (networkCapabilities == null) {
                return false;
            }
            if (!networkCapabilities.hasCapability(16) || !c(context)) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean h(Context context) {
        au auVarM1219a = m1219a(context);
        if (auVarM1219a == null || auVarM1219a.a() != 0) {
            return false;
        }
        int iB = auVarM1219a.b();
        if (iB != 1 && iB != 2 && iB != 4 && iB != 7 && iB != 11) {
            return false;
        }
        return true;
    }

    public static boolean g(Context context) {
        au auVarM1219a = m1219a(context);
        if (auVarM1219a == null || auVarM1219a.a() != 0) {
            return false;
        }
        String strM1230b = auVarM1219a.m1230b();
        if (!"TD-SCDMA".equalsIgnoreCase(strM1230b) && !"CDMA2000".equalsIgnoreCase(strM1230b) && !"WCDMA".equalsIgnoreCase(strM1230b)) {
            switch (auVarM1219a.b()) {
            }
            return false;
        }
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1225a(Context context) {
        if (a(context) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static URL m1223a(String str) {
        return new URL(str);
    }

    public static String a(Context context, URL url) {
        return a(context, url, false, null, "UTF-8", null);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static HttpURLConnection m1222a(Context context, URL url) {
        return (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
    }

    public static ar a(Context context, String str, Map<String, String> map) {
        return a(context, str, "POST", (Map<String, String>) null, a(map));
    }

    public static InputStream a(Context context, URL url, boolean z, String str, String str2) {
        return a(context, url, z, str, str2, null, null);
    }
}
