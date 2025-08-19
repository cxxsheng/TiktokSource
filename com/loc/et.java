package com.loc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* loaded from: classes41.dex */
public final class et {
    public static int A = -1;
    public static String[] D = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    public static String E = "android.permission.ACCESS_BACKGROUND_LOCATION";
    public static boolean K;
    public static volatile boolean Q;
    public boolean F;
    public Handler N;

    /* renamed from: O, reason: collision with root package name */
    public ff f8241O;
    public String P;
    public eu R;
    public Context a;
    public ConnectivityManager b;
    public fj c;
    public fd d;
    public fl e;
    public fs f;
    public ArrayList<ei> g = new ArrayList<>();
    public a h = null;
    public AMapLocationClientOption i = new AMapLocationClientOption();
    public ey j = null;
    public long k = 0;
    public int I = 0;
    public ft l = null;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8242m = false;

    /* renamed from: J, reason: collision with root package name */
    public String f8240J = null;
    public fq n = null;
    public StringBuilder o = new StringBuilder();
    public boolean p = true;
    public boolean q = true;
    public AMapLocationClientOption.GeoLanguage r = AMapLocationClientOption.GeoLanguage.DEFAULT;
    public boolean s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8243t = false;
    public String L = null;
    public StringBuilder u = null;
    public boolean v = false;
    public boolean w = false;
    public int x = 12;
    public boolean M = true;
    public fa y = null;
    public boolean z = false;
    public ex B = null;
    public String C = null;
    public IntentFilter G = null;
    public LocationManager H = null;

    /* renamed from: com.loc.et$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AMapLocationClientOption.GeoLanguage.values().length];
            a = iArr;
            try {
                iArr[AMapLocationClientOption.GeoLanguage.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AMapLocationClientOption.GeoLanguage.ZH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AMapLocationClientOption.GeoLanguage.EN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public et(boolean z) {
        this.F = z;
    }

    public static ey a(int i, String str) {
        ey eyVar = new ey("");
        eyVar.setErrorCode(i);
        eyVar.setLocationDetail(str);
        if (i == 15) {
            gb.a((String) null, 2151);
        }
        return eyVar;
    }

    private ey a(ey eyVar, bv bvVar, es esVar) {
        if (bvVar != null) {
            try {
                byte[] bArr = bvVar.a;
                if (bArr != null && bArr.length != 0) {
                    fs fsVar = new fs();
                    String str = new String(bvVar.a, "UTF-8");
                    if (str.contains("\"status\":\"0\"")) {
                        ey eyVarA = fsVar.a(str, this.a, bvVar, esVar);
                        eyVarA.h(this.u.toString());
                        return eyVarA;
                    }
                    if (!str.contains("</body></html>")) {
                        return null;
                    }
                    eyVar.setErrorCode(5);
                    fj fjVar = this.c;
                    if (fjVar == null || !fjVar.a(this.b)) {
                        esVar.f("#0502");
                        this.o.append("请求可能被劫持了#0502");
                        gb.a((String) null, 2052);
                    } else {
                        esVar.f("#0501");
                        this.o.append("您连接的是一个需要登录的网络，请确认已经登入网络#0501");
                        gb.a((String) null, 2051);
                    }
                    eyVar.setLocationDetail(this.o.toString());
                    return eyVar;
                }
            } catch (Throwable th) {
                eyVar.setErrorCode(4);
                fv.a(th, "Aps", "checkResponseEntity");
                esVar.f("#0403");
                this.o.append("check response exception ex is" + th.getMessage() + "#0403");
                eyVar.setLocationDetail(this.o.toString());
                return eyVar;
            }
        }
        eyVar.setErrorCode(4);
        this.o.append("网络异常,请求异常#0403");
        esVar.f("#0403");
        eyVar.h(this.u.toString());
        eyVar.setLocationDetail(this.o.toString());
        if (bvVar != null) {
            gb.a(bvVar.d, 2041);
        }
        return eyVar;
    }

    private StringBuilder a(StringBuilder sb) {
        if (sb == null) {
            sb = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        fd fdVar = this.d;
        if (fdVar != null && this.c != null) {
            sb.append(fdVar.m());
            sb.append(this.c.p());
        }
        return sb;
    }

    private boolean a(long j) {
        if (!this.M) {
            this.M = true;
            return false;
        }
        if (gd.b() - j < 800) {
            return !gd.a(this.j) || gd.a() - this.j.getTime() <= ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        return false;
    }

    private ey b(boolean z, es esVar) {
        StringBuilder sb;
        StringBuilder sb2;
        String str;
        String str2;
        try {
            if (TextUtils.isEmpty(this.P)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(p.a(this.a));
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb3.append(p.f(this.a));
                this.P = y.b(StringBuilderCache.release(sb3));
            }
            StringBuilder sb4 = this.o;
            sb4.append("#id:");
            sb4.append(this.P);
        } catch (Throwable unused) {
        }
        ey eyVar = new ey("");
        try {
            byte[] bArrN = n();
            long jB = gd.b();
            this.k = jB;
            esVar.a(jB);
            try {
                fv.c(this.a);
                fr frVarA = this.n.a(this.a, bArrN, fv.a(), fv.b(), z);
                frVarA.b();
                String strC = frVarA.c();
                n.a(this.a);
                boolean z2 = !TextUtils.isEmpty(strC) && strC.contains("dualstack");
                int i = fo.a;
                if (n.a() && n.c() && z2) {
                    i = fo.b;
                }
                String strA = n.b() ? null : fo.a(this.a).a(frVarA, i);
                esVar.a(i == fo.b ? "v6" : "v4");
                bv bvVarA = this.n.a(frVarA);
                long jB2 = gd.b();
                if (!TextUtils.isEmpty(strA)) {
                    if (bvVarA.f) {
                        fo.a(this.a).a(false, i);
                        fo.a(this.a).a(i);
                    } else {
                        fo.a(this.a).a(true, i);
                    }
                }
                if (bvVarA == null || TextUtils.isEmpty(strA)) {
                    esVar.d("SUCCESS");
                } else if (bvVarA.f) {
                    esVar.b(strA);
                    esVar.c("FAIL");
                    esVar.d("SUCCESS");
                } else {
                    esVar.b(strA);
                    esVar.c("SUCCESS");
                }
                eu euVar = this.R;
                if (euVar != null) {
                    euVar.d();
                }
                esVar.b(jB2);
                if (bvVarA != null) {
                    if (!TextUtils.isEmpty(bvVarA.c)) {
                        this.o.append("#csid:" + bvVarA.c);
                    }
                    str2 = bvVarA.d;
                    eyVar.h(this.u.toString());
                } else {
                    str2 = "";
                }
                ey eyVarA = a(eyVar, bvVarA, esVar);
                if (eyVarA != null) {
                    return eyVarA;
                }
                byte[] bArrB = fk.b(bvVarA.a);
                if (bArrB == null) {
                    eyVar.setErrorCode(5);
                    esVar.f("#0503");
                    this.o.append("解密数据失败#0503");
                    eyVar.setLocationDetail(this.o.toString());
                    gb.a(str2, 2053);
                    return eyVar;
                }
                ey eyVarA2 = this.f.a(eyVar, bArrB, esVar);
                if (gd.a(eyVarA2)) {
                    c(eyVarA2);
                    eyVarA2.setOffset(this.q);
                    eyVarA2.a(this.p);
                    eyVarA2.f(String.valueOf(this.r));
                    eyVarA2.e("new");
                    eyVarA2.setLocationDetail(this.o.toString());
                    this.C = eyVarA2.a();
                    return eyVarA2;
                }
                String strB = eyVarA2.b();
                this.f8240J = strB;
                gb.a(str2, !TextUtils.isEmpty(strB) ? 2062 : 2061);
                eyVarA2.setErrorCode(6);
                esVar.f("#0601");
                StringBuilder sb5 = this.o;
                StringBuilder sb6 = new StringBuilder("location faile retype:");
                sb6.append(eyVarA2.d());
                sb6.append(" rdesc:");
                sb6.append(TextUtils.isEmpty(this.f8240J) ? "" : this.f8240J);
                sb6.append("#0601");
                sb5.append(sb6.toString());
                eyVarA2.h(this.u.toString());
                eyVarA2.setLocationDetail(this.o.toString());
                return eyVarA2;
            } catch (Throwable th) {
                gd.b();
                esVar.d("FAIL");
                fo.a(this.a).a(false, fo.a);
                fv.a(th, "Aps", "getApsLoc req");
                gb.a("/mobile/binary", th);
                if (gd.d(this.a)) {
                    if (th instanceof l) {
                        l lVar = th;
                        if (lVar.a().contains("网络异常状态码")) {
                            esVar.f("#0404");
                            StringBuilder sb7 = this.o;
                            sb7.append("网络异常，状态码错误#0404");
                            sb7.append(lVar.f());
                            ey eyVarA3 = a(4, this.o.toString());
                            eyVarA3.h(this.u.toString());
                            return eyVarA3;
                        }
                        if (lVar.f() == 23 || Math.abs((gd.b() - this.k) - this.i.getHttpTimeOut()) < 500) {
                            esVar.f("#0402");
                            sb2 = this.o;
                            str = "网络异常，连接超时#0402";
                        } else {
                            sb = new StringBuilder("#0403,");
                        }
                    } else {
                        sb = new StringBuilder("#0403,");
                    }
                    sb.append(th.getMessage());
                    esVar.f(sb.toString());
                    this.o.append("网络异常,请求异常#0403");
                    ey eyVarA32 = a(4, this.o.toString());
                    eyVarA32.h(this.u.toString());
                    return eyVarA32;
                }
                esVar.f("#0401");
                sb2 = this.o;
                str = "网络异常，未连接到网络，请连接网络#0401";
                sb2.append(str);
                ey eyVarA322 = a(4, this.o.toString());
                eyVarA322.h(this.u.toString());
                return eyVarA322;
            }
        } catch (Throwable th2) {
            esVar.f("#0301");
            this.o.append("get parames error:" + th2.getMessage() + "#0301");
            gb.a((String) null, 2031);
            ey eyVarA4 = a(3, this.o.toString());
            eyVarA4.h(this.u.toString());
            return eyVarA4;
        }
    }

    private void b(Context context) {
        try {
            if (context.checkCallingOrSelfPermission(y.c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.f8242m = true;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0339 A[PHI: r3
      0x0339: PHI (r3v7 java.lang.StringBuilder) = 
      (r3v6 java.lang.StringBuilder)
      (r3v6 java.lang.StringBuilder)
      (r3v8 java.lang.StringBuilder)
      (r3v8 java.lang.StringBuilder)
     binds: [B:138:0x0335, B:139:0x0337, B:101:0x0269, B:102:0x026b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String c(com.loc.es r15) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.et.c(com.loc.es):java.lang.String");
    }

    public static void c(ey eyVar) {
        if (eyVar.getErrorCode() == 0 && eyVar.getLocationType() == 0) {
            if ("-5".equals(eyVar.d()) || ProfileManager.VERSION.equals(eyVar.d()) || "2".equals(eyVar.d()) || "14".equals(eyVar.d()) || "24".equals(eyVar.d()) || GeckoXAdapter.INVALID_BUCKET_ID.equals(eyVar.d())) {
                eyVar.setLocationType(5);
            } else {
                eyVar.setLocationType(6);
            }
        }
    }

    private void d(ey eyVar) {
        if (eyVar != null) {
            this.j = eyVar;
        }
    }

    private void i() {
        if (this.n != null) {
            try {
                if (this.i == null) {
                    this.i = new AMapLocationClientOption();
                }
                this.n.a(this.i.getHttpTimeOut(), this.i.getLocationProtocol().equals(AMapLocationClientOption.AMapLocationProtocol.HTTPS), j());
            } catch (Throwable unused) {
            }
        }
    }

    private int j() {
        int i;
        if (this.i.getGeoLanguage() == null || (i = AnonymousClass1.a[this.i.getGeoLanguage().ordinal()]) == 1) {
            return 0;
        }
        if (i != 2) {
            return i == 3 ? 2 : 0;
        }
        return 1;
    }

    private void k() {
        boolean zIsNeedAddress;
        boolean z;
        boolean zIsOffset;
        AMapLocationClientOption.GeoLanguage geoLanguage = AMapLocationClientOption.GeoLanguage.DEFAULT;
        boolean zIsLocationCacheEnable = true;
        try {
            geoLanguage = this.i.getGeoLanguage();
            zIsNeedAddress = this.i.isNeedAddress();
            try {
                zIsOffset = this.i.isOffset();
                try {
                    zIsLocationCacheEnable = this.i.isLocationCacheEnable();
                    this.f8243t = this.i.isOnceLocationLatest();
                    this.z = this.i.isSensorEnable();
                    if (zIsOffset != this.q || zIsNeedAddress != this.p || zIsLocationCacheEnable != this.s || geoLanguage != this.r) {
                        s();
                    }
                } catch (Throwable unused) {
                    z = zIsLocationCacheEnable;
                    zIsLocationCacheEnable = zIsOffset;
                    zIsOffset = zIsLocationCacheEnable;
                    zIsLocationCacheEnable = z;
                    this.q = zIsOffset;
                    this.p = zIsNeedAddress;
                    this.s = zIsLocationCacheEnable;
                    this.r = geoLanguage;
                }
            } catch (Throwable unused2) {
                z = true;
            }
        } catch (Throwable unused3) {
            zIsNeedAddress = true;
            z = true;
        }
        this.q = zIsOffset;
        this.p = zIsNeedAddress;
        this.s = zIsLocationCacheEnable;
        this.r = geoLanguage;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void l() {
        /*
            r4 = this;
            r3 = 0
            android.content.Context r1 = r4.a     // Catch: java.lang.Throwable -> Ld
            if (r1 == 0) goto L15
            com.loc.et$a r0 = r4.h     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto L15
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(r1, r0)     // Catch: java.lang.Throwable -> Ld
            goto L15
        Ld:
            r2 = move-exception
            java.lang.String r1 = "Aps"
            java.lang.String r0 = "destroy"
            com.loc.fv.a(r2, r1, r0)     // Catch: java.lang.Throwable -> L2a
        L15:
            r4.h = r3
            com.loc.fd r1 = r4.d
            if (r1 == 0) goto L20
            boolean r0 = r4.F
            r1.a(r0)
        L20:
            com.loc.fj r1 = r4.c
            if (r1 == 0) goto L29
            boolean r0 = r4.F
            r1.c(r0)
        L29:
            return
        L2a:
            r0 = move-exception
            r4.h = r3
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.et.l():void");
    }

    private void m() {
        try {
            if (this.h == null) {
                this.h = new a();
            }
            if (this.G == null) {
                IntentFilter intentFilter = new IntentFilter();
                this.G = intentFilter;
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                this.G.addAction("android.net.wifi.SCAN_RESULTS");
                this.G.addAction("android.net.wifi.STATE_CHANGE");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.a, this.h, this.G);
        } catch (Throwable th) {
            fv.a(th, "Aps", "initBroadcastListener");
        }
    }

    private byte[] n() {
        if (this.l == null) {
            this.l = new ft();
        }
        if (this.i == null) {
            this.i = new AMapLocationClientOption();
        }
        if (this.d != null && this.c != null) {
            this.l.a(this.a, this.i.isNeedAddress(), this.i.isOffset(), this.d, this.c, this.b, this.C, this.f8241O);
        }
        return this.l.a();
    }

    private boolean o() {
        return this.k == 0 || gd.b() - this.k > 20000;
    }

    private void p() {
        fj fjVar = this.c;
        if (fjVar == null) {
            return;
        }
        fjVar.a(this.f8242m);
    }

    private boolean q() {
        fj fjVar = this.c;
        if (fjVar != null) {
            this.g = fjVar.e();
        }
        ArrayList<ei> arrayList = this.g;
        return arrayList == null || arrayList.size() <= 0;
    }

    private void r() {
        if (this.L != null) {
            this.L = null;
        }
        StringBuilder sb = this.u;
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    private void s() {
        try {
            fl flVar = this.e;
            if (flVar != null) {
                flVar.a();
            }
            d(null);
            this.M = false;
            ex exVar = this.B;
            if (exVar != null) {
                exVar.a();
            }
        } catch (Throwable th) {
            fv.a(th, "Aps", "cleanCache");
        }
    }

    public final ey a(double d, double d2) {
        try {
            String strA = this.n.a(this.a, d, d2);
            if (!strA.contains("\"status\":\"1\"")) {
                return null;
            }
            ey eyVarA = this.f.a(strA);
            eyVarA.setLatitude(d);
            eyVarA.setLongitude(d2);
            return eyVarA;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:53|(1:67)(1:57)|58|(1:60)(2:62|(2:64|(1:66))(11:68|(1:72)|73|(1:75)|105|76|(2:79|(1:81)(2:82|(1:84)(2:85|(1:87)(1:88))))|89|(3:91|(1:99)(1:95)|96)|97|98))|61|105|76|(2:79|(0)(0))|89|(0)|97|98) */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017e A[Catch: all -> 0x019a, TryCatch #2 {all -> 0x019a, blocks: (B:76:0x016e, B:79:0x0174, B:81:0x017e, B:84:0x0188, B:87:0x0192, B:88:0x0197), top: B:105:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.loc.ey a(com.loc.es r22) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.et.a(com.loc.es):com.loc.ey");
    }

    public final ey a(ey eyVar) {
        this.B.a(this.s);
        return this.B.a(eyVar);
    }

    public final ey a(boolean z, es esVar) {
        esVar.e(z ? "statics" : "first");
        if (this.a == null) {
            esVar.f("#0101");
            this.o.append("context is null#0101");
            gb.a((String) null, 2011);
            return a(1, this.o.toString());
        }
        fj fjVar = this.c;
        if (fjVar != null && fjVar.o()) {
            esVar.f("#1502");
            return a(15, "networkLocation has been mocked!#1502");
        }
        b();
        if (TextUtils.isEmpty(this.L)) {
            return a(this.x, this.o.toString());
        }
        ey eyVarB = b(z, esVar);
        if (gd.a(eyVarB) && !Q) {
            this.e.a(this.u.toString());
            fd fdVar = this.d;
            if (fdVar != null) {
                this.e.a(fdVar.e());
            }
            d(eyVarB);
        }
        Q = true;
        return eyVarB;
    }

    public final void a() {
        fd fdVar = this.d;
        if (fdVar != null) {
            fdVar.b();
        }
    }

    public final void a(Context context) {
        try {
            if (this.a != null) {
                return;
            }
            this.B = new ex();
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            gd.b(applicationContext);
            if (this.c == null) {
                this.c = new fj(this.a, (WifiManager) gd.a(this.a, "wifi"), this.N);
            }
            if (this.d == null) {
                this.d = new fd(this.a, this.N);
            }
            this.f8241O = new ff(context, this.N);
            if (this.e == null) {
                this.e = new fl();
            }
            if (this.f == null) {
                this.f = new fs();
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            fv.a(th, "Aps", "initBase");
        }
    }

    public final void a(Handler handler) {
        this.N = handler;
    }

    public final void a(AMapLocation aMapLocation) {
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0) {
            fe feVar = new fe();
            feVar.a = aMapLocation.getLocationType();
            feVar.d = aMapLocation.getTime();
            feVar.e = (int) aMapLocation.getAccuracy();
            feVar.b = aMapLocation.getLatitude();
            feVar.c = aMapLocation.getLongitude();
            if (aMapLocation.getLocationType() == 1) {
                this.f8241O.a(feVar);
            }
            if (aMapLocation.getLocationType() == 12) {
                this.f8241O.b(feVar);
            }
        }
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.i = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.i = new AMapLocationClientOption();
        }
        fj fjVar = this.c;
        if (fjVar != null) {
            this.i.isWifiActiveScan();
            fjVar.a(this.i.isWifiScan(), this.i.isMockEnable(), AMapLocationClientOption.isOpenAlwaysScanWifi(), aMapLocationClientOption.getScanWifiInterval());
        }
        i();
        fl flVar = this.e;
        if (flVar != null) {
            flVar.a(this.i);
        }
        fs fsVar = this.f;
        if (fsVar != null) {
            fsVar.a(this.i);
        }
        fd fdVar = this.d;
        if (fdVar != null) {
            fdVar.c(this.i.isNoLocReqCgiEnable());
        }
        k();
    }

    public final void a(ey eyVar, int i) {
        if (eyVar != null && eyVar.getErrorCode() == 0) {
            fe feVar = new fe();
            feVar.d = eyVar.getTime();
            feVar.e = (int) eyVar.getAccuracy();
            feVar.b = eyVar.getLatitude();
            feVar.c = eyVar.getLongitude();
            feVar.a = i;
            feVar.g = Integer.parseInt(eyVar.d());
            feVar.h = eyVar.l();
            this.f8241O.c(feVar);
        }
    }

    public final void a(boolean z) {
        fd fdVar = this.d;
        if (fdVar != null) {
            fdVar.b(z);
        }
    }

    public final ey b(boolean z) {
        int i;
        String string;
        fj fjVar = this.c;
        if (fjVar != null && fjVar.o()) {
            i = 15;
            string = "networkLocation has been mocked!#1502";
        } else {
            if (!TextUtils.isEmpty(this.L)) {
                ey eyVarA = this.e.a(this.a, this.L, this.u, true, z);
                if (gd.a(eyVarA)) {
                    d(eyVarA);
                }
                return eyVarA;
            }
            i = this.x;
            string = this.o.toString();
        }
        return a(i, string);
    }

    public final void b() {
        this.n = fq.a(this.a);
        i();
        if (this.b == null) {
            this.b = (ConnectivityManager) gd.a(this.a, "connectivity");
        }
        if (this.l == null) {
            this.l = new ft();
        }
    }

    public final void b(es esVar) {
        try {
        } catch (Throwable th) {
            fv.a(th, "Aps", "initFirstLocateParam");
        }
        if (this.v) {
            return;
        }
        r();
        if (this.f8243t) {
            m();
        }
        fj fjVar = this.c;
        if (fjVar != null) {
            fjVar.b(this.f8243t);
            this.g = this.c.e();
        }
        fd fdVar = this.d;
        if (fdVar != null) {
            fdVar.a(true, q());
        }
        String strC = c(esVar);
        this.L = strC;
        if (!TextUtils.isEmpty(strC)) {
            this.u = a(this.u);
        }
        this.v = true;
    }

    public final void b(ey eyVar) {
        if (gd.a(eyVar)) {
            this.e.a(this.L, this.u, eyVar, this.a, true);
        }
    }

    public final void c() {
        if (this.y == null) {
            this.y = new fa(this.a);
        }
        m();
        fj fjVar = this.c;
        if (fjVar != null) {
            fjVar.b(false);
            this.g = this.c.e();
        }
        fd fdVar = this.d;
        if (fdVar != null) {
            fdVar.a(false, q());
        }
        this.e.a(this.a);
        b(this.a);
        this.w = true;
    }

    public final void d() {
        if (this.o.length() > 0) {
            StringBuilder sb = this.o;
            sb.delete(0, sb.length());
        }
    }

    public final void e() {
        this.C = null;
        this.v = false;
        this.w = false;
        fl flVar = this.e;
        if (flVar != null) {
            flVar.b(this.a);
        }
        ex exVar = this.B;
        if (exVar != null) {
            exVar.a();
        }
        if (this.f != null) {
            this.f = null;
        }
        ff ffVar = this.f8241O;
        if (ffVar != null) {
            ffVar.a(this.F);
        }
        l();
        ArrayList<ei> arrayList = this.g;
        if (arrayList != null) {
            arrayList.clear();
        }
        fa faVar = this.y;
        if (faVar != null) {
            faVar.f();
        }
        this.j = null;
        this.a = null;
        this.u = null;
        this.H = null;
    }

    public final void f() {
        eu euVar = this.R;
        if (euVar != null) {
            euVar.d();
        }
    }

    public final void g() {
        fj fjVar;
        try {
            Context context = this.a;
            if (context == null) {
                return;
            }
            if (this.R == null) {
                this.R = new eu(context);
            }
            fd fdVar = this.d;
            if (fdVar == null || (fjVar = this.c) == null) {
                return;
            }
            this.R.a(fdVar, fjVar, this.N);
        } catch (Throwable th) {
            aw.b(th, "as", "stc");
        }
    }

    public final void h() {
        eu euVar = this.R;
        if (euVar != null) {
            euVar.a();
        }
    }

    public class a extends BroadcastReceiver {
        public AsyncContext _async_context;

        public a() {
        }

        public final void com_loc_et$a__onReceive$___twin___(Context context, Intent intent) {
            fj fjVar;
            fj fjVar2;
            if (context == null || intent == null) {
                return;
            }
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                    fj fjVar3 = et.this.c;
                    if (fjVar3 != null) {
                        fjVar3.j();
                    }
                    try {
                        if (intent.getExtras() == null || !intent.getExtras().getBoolean("resultsUpdated", true) || (fjVar2 = et.this.c) == null) {
                            return;
                        }
                        fjVar2.i();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                if (action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                    fj fjVar4 = et.this.c;
                    if (fjVar4 != null) {
                        fjVar4.k();
                        return;
                    }
                    return;
                }
                if (!action.equals("android.net.wifi.STATE_CHANGE") || (fjVar = et.this.c) == null) {
                    return;
                }
                fjVar.h();
            } catch (Throwable th) {
                fv.a(th, "Aps", "onReceive");
            }
        }

        public final void com_loc_et$a_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_loc_et$a_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_loc_et$a_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public static void com_loc_et$a_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(a aVar, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_loc_et$a_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(aVar, context, intent);
        }

        public static void com_loc_et$a_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(a aVar, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            aVar.com_loc_et$a__onReceive$___twin___(context, intent);
        }
    }
}
