package com.loc;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import com.loc.bp;
import com.loc.bu;
import com.loc.n;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.SoftReference;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSession;
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: classes41.dex */
public final class bs {
    public static SoftReference<SSLContext> k;

    /* renamed from: t, reason: collision with root package name */
    public static SoftReference<bt> f8223t;
    public boolean a;
    public SSLContext b;
    public Proxy c;
    public volatile boolean d;
    public long f;
    public String g;
    public bp.a h;
    public d i;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f8224m;
    public String n;
    public boolean o;
    public boolean p;
    public long e = -1;
    public String j = "";
    public String q = "";
    public String r = "";
    public String s = "";
    public f u = new f();

    public static class a implements Cloneable, Comparable {
        public int a;
        public String b;
        public String c;
        public String d;
        public String e;
        public int f;
        public int g;
        public int h;
        public long i;
        public volatile AtomicInteger j = new AtomicInteger(1);

        public a(c cVar) {
            this.b = cVar.c;
            this.c = cVar.e;
            this.e = cVar.d;
            this.f = cVar.f8225m;
            this.g = cVar.n;
            this.h = cVar.b.a();
            this.d = cVar.a;
            this.i = cVar.f;
            if (this.f == 10) {
                this.a = 0;
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a clone() {
            try {
                return (a) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        public final String b() {
            StringBuilder sb;
            StringBuilder sb2;
            StringBuilder sb3;
            StringBuilder sb4;
            try {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.f);
                sb5.append("#");
                String strRelease = StringBuilderCache.release(sb5);
                if (TextUtils.isEmpty(this.e)) {
                    sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append("-#");
                } else {
                    sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(this.e);
                    sb.append("#");
                }
                String strRelease2 = StringBuilderCache.release(sb);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease2);
                sb6.append(this.h);
                sb6.append("#");
                String strRelease3 = StringBuilderCache.release(sb6);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strRelease3);
                sb7.append(this.j);
                sb7.append("#");
                String strRelease4 = StringBuilderCache.release(sb7);
                if (TextUtils.isEmpty(this.b)) {
                    sb2 = StringBuilderCache.get();
                    sb2.append(strRelease4);
                    sb2.append("-#");
                } else {
                    sb2 = StringBuilderCache.get();
                    sb2.append(strRelease4);
                    sb2.append(this.b);
                    sb2.append("#");
                }
                String strRelease5 = StringBuilderCache.release(sb2);
                if (this.f == 1) {
                    sb3 = StringBuilderCache.get();
                    sb3.append(strRelease5);
                    sb3.append(this.d);
                    sb3.append("#");
                } else {
                    sb3 = StringBuilderCache.get();
                    sb3.append(strRelease5);
                    sb3.append("-#");
                }
                String strRelease6 = StringBuilderCache.release(sb3);
                if (this.f == 1) {
                    sb4 = StringBuilderCache.get();
                    sb4.append(strRelease6);
                    sb4.append(this.i);
                    sb4.append("#");
                } else {
                    sb4 = StringBuilderCache.get();
                    sb4.append(strRelease6);
                    sb4.append("-#");
                }
                String strRelease7 = StringBuilderCache.release(sb4);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(strRelease7);
                sb8.append(this.c);
                sb8.append("#");
                String strRelease8 = StringBuilderCache.release(sb8);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(strRelease8);
                sb9.append(this.g);
                String strB = q.b(bl.a(StringBuilderCache.release(sb9).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                bs.a();
                return strB;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.a - ((a) obj).a;
        }
    }

    public static class b {
        public HttpURLConnection a;
        public int b = this.b;
        public int b = this.b;

        public b(HttpURLConnection httpURLConnection) {
            this.a = httpURLConnection;
        }
    }

    public static class c implements Cloneable {
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;

        /* renamed from: m, reason: collision with root package name */
        public int f8225m;
        public int n;
        public String a = "";
        public bu.b b = bu.b.FIRST_NONDEGRADE;
        public String c = "";
        public String d = "";
        public String e = "";
        public String k = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        public String l = Constants.ACCEPT_TIME_SEPARATOR_SERVER;

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c clone() {
            try {
                return (c) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        public final String b() {
            String strRelease;
            String strRelease2;
            if (TextUtils.isEmpty(this.c)) {
                strRelease = "-#";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.c);
                sb.append("#");
                strRelease = StringBuilderCache.release(sb);
            }
            if (TextUtils.isEmpty(this.d)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("-#");
                strRelease2 = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(this.d);
                sb3.append("#");
                strRelease2 = StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(this.b.a());
            sb4.append("#");
            String strRelease3 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease3);
            sb5.append(this.h);
            sb5.append("#");
            String strRelease4 = StringBuilderCache.release(sb5);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease4);
            sb6.append(this.j);
            sb6.append("#");
            String strRelease5 = StringBuilderCache.release(sb6);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(strRelease5);
            sb7.append(this.f);
            String strB = q.b(bl.a(StringBuilderCache.release(sb7).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            bs.a();
            return strB;
        }

        public final String toString() {
            return "RequestInfo{csid='" + this.a + "', degradeType=" + this.b + ", serverIp='" + this.c + "', path='" + this.d + "', hostname='" + this.e + "', totalTime=" + this.f + ", DNSTime=" + this.g + ", connectionTime=" + this.h + ", writeTime=" + this.i + ", readTime=" + this.j + ", serverTime='" + this.k + "', datasize='" + this.l + "', errorcode=" + this.f8225m + ", errorcodeSub=" + this.n + '}';
        }
    }

    public static class d {
        public Vector<e> a;
        public volatile e b;

        public d() {
            this.a = new Vector<>();
            this.b = new e((byte) 0);
        }

        public /* synthetic */ d(byte b) {
            this();
        }

        public final e a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.b;
            }
            byte b = 0;
            for (int i = 0; i < this.a.size(); i++) {
                e eVar = this.a.get(i);
                if (eVar != null && eVar.a().equals(str)) {
                    return eVar;
                }
            }
            e eVar2 = new e(b);
            eVar2.b(str);
            this.a.add(eVar2);
            return eVar2;
        }
    }

    public static class e implements HostnameVerifier {
        public String a;
        public String b;

        public e() {
        }

        public /* synthetic */ e(byte b) {
            this();
        }

        public final String a() {
            return this.b;
        }

        public final void a(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(this.a) || !str.contains(Constants.COLON_SEPARATOR) || (strArrSplit = str.split(Constants.COLON_SEPARATOR)) == null || strArrSplit.length <= 0) {
                this.a = str;
            } else {
                this.a = strArrSplit[0];
            }
        }

        public final void b(String str) {
            this.b = str;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            return !TextUtils.isEmpty(this.a) ? this.a.equals(str) : !TextUtils.isEmpty(this.b) ? defaultHostnameVerifier.verify(this.b, sSLSession) : defaultHostnameVerifier.verify(str, sSLSession);
        }
    }

    public class f {
        public long a;
        public long b;
        public c c = new c();
        public a d;
        public c e;
        public String f;
        public URL g;

        public f() {
        }

        public final void a() {
            this.c.h = SystemClock.elapsedRealtime() - this.b;
        }

        public final void a(int i) {
            "----errorcode-----".concat(String.valueOf(i));
            bs.a();
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.a;
                c cVar = this.c;
                cVar.f8225m = i;
                if (cVar.b.e()) {
                    n.a(false, this.c.e);
                }
                boolean zB = bs.this.b(this.c.e);
                if (zB) {
                    if (bs.this.p && !TextUtils.isEmpty(bs.this.n) && this.c.b.b()) {
                        n.d();
                    }
                    if (this.c.b.c()) {
                        n.a(this.c.b.c(), this.c.e);
                    }
                    n.c(this.e);
                    n.a(false, this.d);
                    n.b(this.c);
                }
                n.a(this.g.toString(), this.c.b.c(), true, zB);
                this.c.toString();
                bs.a();
            } catch (Throwable unused) {
            }
        }

        public final void a(long j) {
            this.c.l = new DecimalFormat("0.00").format(j / 1024.0f);
        }

        public final void a(bu buVar, URL url) {
            this.g = url;
            this.c.d = url.getPath();
            this.c.e = url.getHost();
            if (!TextUtils.isEmpty(bs.this.n) && buVar.u().b()) {
                c cVar = this.c;
                cVar.c = cVar.e.replace("[", "").replace("]", "");
                this.c.e = bs.this.n;
            }
            if (buVar.u().b()) {
                buVar.a(this.c.e);
            }
            if (buVar.u().d()) {
                this.f = buVar.x();
            }
        }

        public final void a(bv bvVar) {
            c cVarClone;
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.a;
                if (bvVar != null) {
                    bvVar.f = this.c.b.c();
                }
                if (this.c.b.b()) {
                    c cVar = this.c;
                    if (cVar.f > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        n.a(false, cVar.e);
                    }
                }
                if (this.c.b.d()) {
                    n.a(false, this.f);
                }
                boolean zB = bs.this.b(this.c.e);
                if (zB) {
                    n.c(this.c);
                    n.a(true, this.d);
                    c cVar2 = this.c;
                    if (cVar2.f > n.e && (cVarClone = cVar2.clone()) != null) {
                        cVarClone.f8225m = 1;
                        n.b(cVarClone);
                        cVarClone.toString();
                        bs.a();
                    }
                }
                n.a(this.g.toString(), this.c.b.c(), false, zB);
                this.c.toString();
                bs.a();
            } catch (Throwable unused) {
            }
        }

        public final void b() {
            this.c.i = SystemClock.elapsedRealtime() - this.b;
        }

        public final void b(int i) {
            this.c.n = i;
        }

        public final void c() {
            this.c.j = SystemClock.elapsedRealtime() - this.b;
        }

        public final void d() {
            c cVarClone = this.c.clone();
            if (this.c.f > n.e) {
                cVarClone.f8225m = 1;
            }
            n.a(cVarClone);
        }
    }

    public bs() {
        n.e();
        try {
            this.g = UUID.randomUUID().toString().replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toLowerCase();
        } catch (Throwable th) {
            at.a(th, "ht", "ic");
        }
    }

    public static int a(Exception exc) {
        if (exc instanceof SSLHandshakeException) {
            return MessageConstant.MessageType.MESSAGE_FIND_PHONE;
        }
        if (exc instanceof SSLKeyException) {
            return MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM;
        }
        if (exc instanceof SSLProtocolException) {
            return MessageConstant.MessageType.MESSAGE_DATA;
        }
        if (exc instanceof SSLPeerUnverifiedException) {
            return 4104;
        }
        if (exc instanceof ConnectException) {
            return 6101;
        }
        if (exc instanceof SocketException) {
            return 6102;
        }
        if (exc instanceof ConnectTimeoutException) {
            return 2101;
        }
        return exc instanceof SocketTimeoutException ? 2102 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x01e4 A[EXC_TOP_SPLITTER, PHI: r1 r2 r5 r8 r14
      0x01e4: PHI (r1v2 'th' java.lang.Throwable) = (r1v4 'th' java.lang.Throwable), (r1v11 'th' java.lang.Throwable) binds: [B:120:0x01e2, B:82:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x01e4: PHI (r2v3 java.io.PushbackInputStream) = (r2v6 java.io.PushbackInputStream), (r2v17 java.io.PushbackInputStream) binds: [B:120:0x01e2, B:82:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x01e4: PHI (r5v1 java.io.ByteArrayOutputStream) = (r5v2 java.io.ByteArrayOutputStream), (r5v4 java.io.ByteArrayOutputStream) binds: [B:120:0x01e2, B:82:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x01e4: PHI (r8v3 java.io.FilterInputStream) = (r8v6 java.io.FilterInputStream), (r8v12 java.io.FilterInputStream) binds: [B:120:0x01e2, B:82:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x01e4: PHI (r14v3 java.io.InputStream) = (r14v6 java.io.InputStream), (r14v12 java.io.InputStream) binds: [B:120:0x01e2, B:82:0x014e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0202 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0 A[PHI: r15
      0x00a0: PHI (r15v2 java.lang.String) = (r15v0 java.lang.String), (r15v4 java.lang.String), (r15v4 java.lang.String) binds: [B:4:0x001b, B:141:0x00a0, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5 A[Catch: IOException -> 0x01a9, SocketTimeoutException -> 0x01d7, ConnectTimeoutException -> 0x01dc, all -> 0x020b, TRY_ENTER, TRY_LEAVE, TryCatch #18 {SocketTimeoutException -> 0x01d7, ConnectTimeoutException -> 0x01dc, IOException -> 0x01a9, all -> 0x020b, blocks: (B:3:0x0007, B:5:0x001d, B:7:0x0027, B:9:0x002d, B:10:0x0034, B:41:0x00a5, B:98:0x016c, B:99:0x01a8), top: B:143:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016c A[Catch: IOException -> 0x01a9, SocketTimeoutException -> 0x01d7, ConnectTimeoutException -> 0x01dc, all -> 0x020b, TRY_ENTER, TryCatch #18 {SocketTimeoutException -> 0x01d7, ConnectTimeoutException -> 0x01dc, IOException -> 0x01a9, all -> 0x020b, blocks: (B:3:0x0007, B:5:0x001d, B:7:0x0027, B:9:0x002d, B:10:0x0034, B:41:0x00a5, B:98:0x016c, B:99:0x01a8), top: B:143:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.loc.bv a(com.loc.bs.b r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.bs.a(com.loc.bs$b):com.loc.bv");
    }

    public static String a(String str) {
        return str;
    }

    public static String a(String str, String str2) {
        String str3 = Build.MANUFACTURER;
        Context context = n.c;
        return String.format("platform=Android&sdkversion=%s&product=%s&manufacture=%s&abitype=%s", str, str2, str3, context != null ? y.a(context) : "");
    }

    public static String a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(URLEncoder.encode(key));
            sb.append("=");
            sb.append(URLEncoder.encode(value));
        }
        return sb.toString();
    }

    public static void a() {
    }

    private void a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        c cVarG;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, str, map.get(str));
                }
            } catch (Throwable th) {
                at.a(th, "ht", "adh");
                return;
            }
        }
        HashMap<String, String> map2 = bp.d;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, str2, bp.d.get(str2));
            }
        }
        if (!this.f8224m.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.j) && n.d(this.j)) {
            this.o = true;
            n.g gVarF = n.f(this.j);
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "lct", String.valueOf(gVarF.a));
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "lct-info", gVarF.b);
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "aks", n.c(n.a(this.j)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "lct-args", a(n.b(this.j) != null ? n.b(this.j).b() : "", this.j));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "csid", this.g);
        if (b(this.u.c.e)) {
            f fVar = this.u;
            String strB = TextUtils.isEmpty(fVar.c.c) ? "" : q.b(bl.a(fVar.c.c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            if (!TextUtils.isEmpty(strB)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "sip", strB);
            }
            if (n.j && (cVarG = n.g()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "nls", cVarG.b());
                this.u.e = cVarG;
            }
            a aVarF = n.f();
            if (aVarF != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "nlf", aVarF.b());
                this.u.d = aVarF;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (com.bytedance.common.profilesdk.ProfileManager.VERSION.equals(r3[1]) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r3 = "#"
            java.lang.String r5 = "lct"
            r0 = 0
            java.lang.String r1 = "sc"
            java.lang.Object r2 = r7.get(r1)     // Catch: java.lang.Throwable -> L5c
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L5c
            r4 = 1
            if (r2 == 0) goto L5a
            int r1 = r2.size()     // Catch: java.lang.Throwable -> L5c
            if (r1 <= 0) goto L5a
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L5c
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L5c
            if (r1 != 0) goto L5a
            boolean r1 = r2.contains(r3)     // Catch: java.lang.Throwable -> L5c
            if (r1 == 0) goto L39
            java.lang.String[] r3 = r2.split(r3)     // Catch: java.lang.Throwable -> L5c
            int r1 = r3.length     // Catch: java.lang.Throwable -> L5c
            if (r1 <= r4) goto L5a
            java.lang.String r2 = "1"
            r1 = r3[r4]     // Catch: java.lang.Throwable -> L5c
            boolean r1 = r2.equals(r1)     // Catch: java.lang.Throwable -> L5c
            if (r1 == 0) goto L5a
        L39:
            if (r8 == 0) goto L5b
            boolean r1 = r7.containsKey(r5)     // Catch: java.lang.Throwable -> L5c
            if (r1 == 0) goto L5c
            java.lang.Object r2 = r7.get(r5)     // Catch: java.lang.Throwable -> L5c
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L5c
            int r1 = r2.size()     // Catch: java.lang.Throwable -> L5c
            if (r1 <= 0) goto L5c
            long r2 = com.loc.n.a(r2)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r1 = r6.j     // Catch: java.lang.Throwable -> L5c
            boolean r0 = com.loc.n.a(r1, r2)     // Catch: java.lang.Throwable -> L5c
            return r0
        L5a:
            return r0
        L5b:
            r0 = 1
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.bs.a(java.util.Map, boolean):boolean");
    }

    private bt b() {
        bt btVar;
        try {
            SoftReference<bt> softReference = f8223t;
            if (softReference == null || softReference.get() == null) {
                f8223t = new SoftReference<>(new bt(n.c, this.b));
            }
            return (k == null || (btVar = f8223t.get()) == null) ? new bt(n.c, this.b) : btVar;
        } catch (Throwable th) {
            aw.b(th, "ht", "gsf");
            return null;
        }
    }

    public static String b(Map<String, List<String>> map) {
        try {
            List<String> list = map.get("sc");
            if (list != null && list.size() > 0) {
                String str = list.get(0);
                if (!TextUtils.isEmpty(str)) {
                    if (!str.contains("#")) {
                        return str;
                    }
                    String[] strArrSplit = str.split("#");
                    if (strArrSplit.length > 1) {
                        return strArrSplit[0];
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    private void b(bu buVar) throws l {
        this.i = new d((byte) 0);
        this.p = buVar.y();
        this.c = buVar.o();
        this.h = buVar.t();
        this.l = buVar.q();
        this.j = buVar.z();
        this.a = r.a().a(buVar.s());
        String strM = buVar.u().b() ? buVar.m() : buVar.l();
        this.f8224m = strM;
        a(strM);
        this.f8224m = strM;
        String strA = br.a(strM, this.j);
        this.f8224m = strA;
        "restrictionURLTest: ".concat(String.valueOf(strA));
        if (bw.a().a(strA)) {
            "restriction hit: ".concat(String.valueOf(strA));
            throw new l("限制访问的接口");
        }
        this.n = buVar.g();
        if ("loc".equals(this.j)) {
            String strL = buVar.l();
            String strM2 = buVar.m();
            if (!TextUtils.isEmpty(strL)) {
                try {
                    this.r = new URL(strL).getHost();
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(strM2)) {
                return;
            }
            try {
                if (TextUtils.isEmpty(this.n)) {
                    this.q = new URL(strM2).getHost();
                } else {
                    this.q = this.n;
                }
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        if (this.l) {
            return true;
        }
        return (!TextUtils.isEmpty(this.n) && (this.n.contains("rest") || this.n.contains("apilocate"))) || c(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012d A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:39:0x00c1, B:42:0x00d9, B:44:0x00dc, B:46:0x00e0, B:48:0x00e6, B:52:0x00ef, B:64:0x0110, B:66:0x0113, B:68:0x0119, B:69:0x0127, B:71:0x012d, B:73:0x013b, B:74:0x013f, B:76:0x0161, B:78:0x0182, B:79:0x0185, B:80:0x018c, B:57:0x00f9, B:59:0x00fc, B:61:0x0102, B:62:0x010b), top: B:124:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0161 A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:39:0x00c1, B:42:0x00d9, B:44:0x00dc, B:46:0x00e0, B:48:0x00e6, B:52:0x00ef, B:64:0x0110, B:66:0x0113, B:68:0x0119, B:69:0x0127, B:71:0x012d, B:73:0x013b, B:74:0x013f, B:76:0x0161, B:78:0x0182, B:79:0x0185, B:80:0x018c, B:57:0x00f9, B:59:0x00fc, B:61:0x0102, B:62:0x010b), top: B:124:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.loc.bs.b c(com.loc.bu r14) throws org.json.JSONException, java.net.ProtocolException {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.bs.c(com.loc.bu):com.loc.bs$b");
    }

    public static boolean c(String str) {
        return str.contains("rest") || str.contains("apilocate");
    }

    public static URLConnection com_loc_bs_1457440982_java_net_URL_openConnection(URL url, Proxy proxy) {
        if (HeliosOptimize.shouldSkip(8400103, url)) {
            return url.openConnection(proxy);
        }
        Object[] objArr = {proxy};
        if (HeliosOptimize.shouldSkip(8400103, url, objArr)) {
            return url.openConnection(proxy);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/net/Proxy;)Ljava/net/URLConnection;");
        extraInfo.setHashTokenValue(1457440982);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400103, "java/net/URL", "openConnection", url, objArr, "java.net.URLConnection", extraInfo);
        return resultPreInvoke.isIntercept() ? (URLConnection) resultPreInvoke.getReturnValue() : url.openConnection(proxy);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e A[Catch: all -> 0x00ae, l -> 0x00b0, IOException -> 0x00b2, SocketTimeoutException -> 0x00b4, SocketException -> 0x00b6, UnknownHostException -> 0x00b8, MalformedURLException -> 0x00bb, ConnectTimeoutException -> 0x00be, ConnectException -> 0x00c1, SSLException -> 0x00c4, InterruptedIOException -> 0x0103, PHI: r12
      0x005e: PHI (r12v3 byte[]) = (r12v1 byte[]), (r12v0 byte[]) binds: [B:21:0x005c, B:11:0x003c] A[DONT_GENERATE, DONT_INLINE], TryCatch #20 {InterruptedIOException -> 0x0103, blocks: (B:3:0x000c, B:7:0x001f, B:8:0x0025, B:10:0x003b, B:22:0x005e, B:27:0x0075, B:40:0x008f, B:41:0x0092, B:31:0x007c, B:38:0x0089, B:39:0x008e, B:37:0x0086, B:42:0x0097, B:12:0x003e, B:17:0x004b, B:18:0x004e, B:20:0x0058), top: B:114:0x000c, outer: #11 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.loc.bv a(com.loc.bu r14) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.bs.a(com.loc.bu):com.loc.bv");
    }
}
