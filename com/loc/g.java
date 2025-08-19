package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.DPoint;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.LocationProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.List;

/* loaded from: classes41.dex */
public final class g {
    public static volatile AMapLocation a = null;
    public static String b = "CoarseLocation";
    public static long q;
    public static boolean r;
    public static boolean s;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f8263t;
    public static boolean u;
    public long c;
    public boolean d;
    public int e;
    public ex f;
    public int i;
    public Handler j;
    public Context k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public int f8264m;
    public LocationManager n;
    public AMapLocationClientOption o;
    public int g = ReportExperiment.MASK_REPORT;
    public int h = 80;
    public Object p = new Object();
    public boolean v = true;
    public AMapLocationClientOption.GeoLanguage w = AMapLocationClientOption.GeoLanguage.DEFAULT;
    public LocationListener x = null;

    public static class a implements LocationListener {
        public AsyncContext _async_context;
        public g a;

        public a(g gVar) {
            this.a = gVar;
        }

        public final void a() {
            this.a = null;
        }

        public final void com_loc_g$a_fork_by_transmit_onLocationChanged(Location location) {
            try {
                g gVar = this.a;
                if (gVar != null) {
                    gVar.a(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            Object[] objArr = {location};
            if (!(HeliosOptimize.shouldSkip(100038, this, objArr) | HeliosOptimize.shouldSkip(100038, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/Location;)V");
                extraInfo.setHashTokenValue(-540004060);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100038, "com/loc/g$a", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_loc_g$a_fork_by_transmit_onLocationChanged(location);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                g gVar = this.a;
                if (gVar != null) {
                    gVar.g();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
            if ("gps".equalsIgnoreCase(str)) {
                fx.a();
            }
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
            try {
                g gVar = this.a;
                if (gVar != null) {
                    gVar.a(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public g(Context context, Handler handler) {
        this.k = context;
        this.j = handler;
        try {
            this.n = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            fv.a(th, b, "<init>");
        }
        this.f = new ex();
    }

    public static ey a(int i, String str) {
        ey eyVar = new ey("");
        eyVar.setErrorCode(i);
        eyVar.setLocationDetail(str);
        return eyVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (i == 0) {
            try {
                fx.a();
                this.i = 0;
            } catch (Throwable unused) {
            }
        }
    }

    private void a(int i, String str, long j) {
        try {
            if (this.j != null) {
                Message messageObtain = Message.obtain();
                AMapLocation aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(20);
                aMapLocation.setLocationDetail(str);
                aMapLocation.setLocationType(11);
                messageObtain.obj = aMapLocation;
                messageObtain.what = i;
                this.j.sendMessageDelayed(messageObtain, j);
            }
        } catch (Throwable unused) {
            fx.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079 A[Catch: all -> 0x00e9, TryCatch #3 {all -> 0x00e9, blocks: (B:7:0x000c, B:10:0x0018, B:13:0x0026, B:15:0x0033, B:17:0x0039, B:18:0x0053, B:25:0x0073, B:27:0x0079, B:29:0x0088, B:31:0x008d, B:33:0x00b9, B:36:0x00c0, B:37:0x00db, B:40:0x00e2, B:44:0x00e8, B:35:0x00be, B:38:0x00dc, B:39:0x00e1), top: B:55:0x000c, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be A[Catch: all -> 0x00e9, TryCatch #3 {all -> 0x00e9, blocks: (B:7:0x000c, B:10:0x0018, B:13:0x0026, B:15:0x0033, B:17:0x0039, B:18:0x0053, B:25:0x0073, B:27:0x0079, B:29:0x0088, B:31:0x008d, B:33:0x00b9, B:36:0x00c0, B:37:0x00db, B:40:0x00e2, B:44:0x00e8, B:35:0x00be, B:38:0x00dc, B:39:0x00e1), top: B:55:0x000c, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.location.Location r10) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.g.a(android.location.Location):void");
    }

    private void a(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation)) {
            this.e++;
        }
    }

    private void a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.o.isNeedAddress() || gd.a(aMapLocation, aMapLocation2) >= this.g) {
            return;
        }
        fv.a(aMapLocation, aMapLocation2);
    }

    public static boolean a(LocationManager locationManager) {
        try {
            if (r) {
                return s;
            }
            List<String> allProviders = locationManager.getAllProviders();
            if (allProviders == null || allProviders.size() <= 0) {
                s = false;
            } else {
                s = allProviders.contains("gps");
            }
            r = true;
            return s;
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | hasProvider error: ").append(th.getMessage());
            fx.a();
            return s;
        }
    }

    public static int b(Location location) {
        Bundle extras = location.getExtras();
        int i = extras != null ? extras.getInt("satellites") : 0;
        fx.b();
        return i;
    }

    private void b(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation) && this.j != null) {
            long jB = gd.b();
            if (this.o.getInterval() <= 8000 || jB - this.l > this.o.getInterval() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble("lat", aMapLocation.getLatitude());
                bundle.putDouble("lon", aMapLocation.getLongitude());
                bundle.putFloat("radius", aMapLocation.getAccuracy());
                bundle.putLong("time", aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 102;
                synchronized (this.p) {
                    if (a == null || gd.a(aMapLocation, a) > this.h) {
                        Handler handler = this.j;
                        handler.sendMessage(messageObtain);
                    }
                }
            }
        }
    }

    public static boolean b(LocationManager locationManager) {
        try {
            if (f8263t) {
                return u;
            }
            boolean zIsProviderEnabled = locationManager.isProviderEnabled("network");
            u = zIsProviderEnabled;
            f8263t = true;
            return zIsProviderEnabled;
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | hasProvider error: ").append(th.getMessage());
            fx.a();
            return u;
        }
    }

    private void c(AMapLocation aMapLocation) {
        if (this.o.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Device_Sensors) && this.o.getDeviceModeDistanceFilter() > 0.0f) {
            d(aMapLocation);
        } else if (gd.b() - this.l >= this.o.getInterval() - 200) {
            this.l = gd.b();
            d(aMapLocation);
        }
    }

    private boolean c() {
        boolean zBooleanValue = true;
        try {
            if (gd.c() >= 28) {
                if (this.n == null) {
                    this.n = (LocationManager) this.k.getApplicationContext().getSystemService("location");
                }
                zBooleanValue = ((Boolean) fz.a(this.n, "isLocationEnabled", new Object[0])).booleanValue();
            }
            if (gd.c() >= 24 && gd.c() < 28) {
                if (Settings.Secure.getInt(this.k.getContentResolver(), "location_mode", 0) == 0) {
                    return false;
                }
            }
        } catch (Throwable unused) {
            fx.a();
        }
        return zBooleanValue;
    }

    private void d() {
        c(a(12, "定位服务没有开启，请在设置中打开定位服务开关#1206"));
    }

    private void d(AMapLocation aMapLocation) {
        if (this.j != null) {
            fx.a();
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 101;
            this.j.sendMessage(messageObtain);
        }
    }

    private void e() {
        c(a(20, "模糊权限下不支持连续定位#2006"));
    }

    private void e(AMapLocation aMapLocation) {
        try {
            if (!fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) || !this.o.isOffset()) {
                aMapLocation.setOffset(false);
                aMapLocation.setCoordType("WGS84");
                return;
            }
            DPoint dPointA = fy.a(this.k, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
            aMapLocation.setLatitude(dPointA.getLatitude());
            aMapLocation.setLongitude(dPointA.getLongitude());
            aMapLocation.setOffset(this.o.isOffset());
            aMapLocation.setCoordType("GCJ02");
        } catch (Throwable th) {
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType("WGS84");
            new StringBuilder("CoarseLocation | offset error: ").append(th.getMessage());
            fx.a();
        }
    }

    private AMapLocation f(AMapLocation aMapLocation) {
        if (!gd.a(aMapLocation) || this.e < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return this.f.a(aMapLocation);
    }

    private void f() {
        if (this.n == null) {
            return;
        }
        try {
            this.v = true;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.k.getMainLooper();
            }
            this.c = gd.b();
            if (b(this.n)) {
                if (this.x == null) {
                    this.x = new a(this);
                }
                LocationProxy.requestLocationUpdates(this.n, "network", this.o.getInterval(), this.o.getDeviceModeDistanceFilter(), this.x, looperMyLooper, TokenCert.with("bpea-auto_create_com_loc_g_f_android_location_LocationManager_requestLocationUpdates"));
            }
            if (a(this.n)) {
                try {
                    if (gd.a() - q >= 259200000) {
                        if (gd.c(this.k, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                            this.n.sendExtraCommand("gps", "force_xtra_injection", null);
                            q = gd.a();
                            SharedPreferences.Editor editorA = gc.a(this.k, "pref");
                            gc.a(editorA, "lagt", q);
                            gc.a(editorA);
                            fx.a();
                        } else {
                            fv.a(new Exception("n_alec"), "OPENSDK_CL", "rlu_n_alec");
                        }
                    }
                } catch (Throwable th) {
                    new StringBuilder("CoarseLocation | sendExtraCommand error: ").append(th.getMessage());
                    fx.a();
                }
                if (this.x == null) {
                    this.x = new a(this);
                }
                LocationProxy.requestLocationUpdates(this.n, "gps", this.o.getInterval(), this.o.getDeviceModeDistanceFilter(), this.x, looperMyLooper, TokenCert.with("bpea-auto_create_com_loc_g_f_android_location_LocationManager_requestLocationUpdates"));
                fx.a();
            }
            if (s || u) {
                a(100, "系统返回定位结果超时#2002", this.o.getHttpTimeOut());
            }
            if (s || u) {
                return;
            }
            fx.a();
            a(100, "系统定位当前不可用#2003", 0L);
        } catch (SecurityException e) {
            fx.a();
            this.v = false;
            gb.a((String) null, 2121);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(e.getMessage());
            sb.append("#2004");
            a(101, StringBuilderCache.release(sb), 0L);
        } catch (Throwable th2) {
            new StringBuilder("CoarseLocation | requestLocationUpdates error: ").append(th2.getMessage());
            fx.a();
            fv.a(th2, "CoarseLocation", "requestLocationUpdates part2");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            fx.a();
            this.i = 0;
        } catch (Throwable unused) {
        }
    }

    public static void g(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation) && fu.s()) {
            long time = aMapLocation.getTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jA = fw.a(time, jCurrentTimeMillis, fu.t());
            if (jA != time) {
                aMapLocation.setTime(jA);
                gb.a(time, jCurrentTimeMillis);
            }
        }
    }

    public final void a() {
        fx.a();
        LocationManager locationManager = this.n;
        if (locationManager == null) {
            return;
        }
        try {
            LocationListener locationListener = this.x;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((a) this.x).a();
                this.x = null;
                fx.a();
            }
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | removeUpdates error ").append(th.getMessage());
            fx.a();
        }
        try {
            Handler handler = this.j;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, 100);
            }
        } catch (Throwable unused) {
        }
        this.i = 0;
        this.c = 0L;
        this.l = 0L;
        this.e = 0;
        this.f8264m = 0;
        this.f.a();
    }

    public final void a(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.g = bundle.getInt("I_MAX_GEO_DIS");
                this.h = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                if (TextUtils.isEmpty(aMapLocation.getAdCode())) {
                    return;
                }
                synchronized (this.p) {
                    a = aMapLocation;
                }
            } catch (Throwable th) {
                fv.a(th, "CoarseLocation", "setLastGeoLocation");
            }
        }
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.o = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.o = new AMapLocationClientOption();
        }
        new StringBuilder("option: ").append(this.o.toString());
        fx.a();
        if (!this.o.isOnceLocation()) {
            e();
        } else if (!c()) {
            d();
        } else {
            try {
                q = gc.a(this.k, "pref", "lagt", q);
            } catch (Throwable unused) {
            }
            f();
        }
    }

    public final int b() {
        LocationManager locationManager = this.n;
        if (locationManager == null || !a(locationManager)) {
            return 1;
        }
        int i = Settings.Secure.getInt(this.k.getContentResolver(), "location_mode", 0);
        if (i == 0) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        return !this.v ? 4 : 0;
    }

    public final void b(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        this.o = aMapLocationClientOption;
        new StringBuilder("option: ").append(this.o.toString());
        fx.a();
        QmiHandler.removeMessages2(this.j, 100);
        if (this.w != this.o.getGeoLanguage()) {
            synchronized (this.p) {
                a = null;
            }
        }
        this.w = this.o.getGeoLanguage();
    }
}
