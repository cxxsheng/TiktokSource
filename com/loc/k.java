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
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public final class k {
    public static AMapLocation j;
    public static long k;
    public static Object l = new Object();
    public static long q = 0;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f8269t = false;
    public static boolean u = false;
    public static volatile AMapLocation y = null;
    public String A;
    public int B;
    public boolean C;
    public long D;
    public int E;
    public Handler a;
    public LocationManager b;
    public AMapLocationClientOption c;
    public long d;
    public boolean e;
    public ex f;
    public AMapLocation i;

    /* renamed from: m, reason: collision with root package name */
    public long f8270m;
    public float n;
    public Context z;
    public int g = ReportExperiment.MASK_REPORT;
    public int h = 80;
    public Object o = new Object();
    public Object p = new Object();
    public AMapLocationClientOption.GeoLanguage r = AMapLocationClientOption.GeoLanguage.DEFAULT;
    public boolean s = true;
    public long v = 0;
    public int w = 0;
    public LocationListener x = null;

    public static class a implements LocationListener {
        public AsyncContext _async_context;
        public k a;

        public a(k kVar) {
            this.a = kVar;
        }

        public final void a() {
            this.a = null;
        }

        public final void com_loc_k$a_fork_by_transmit_onLocationChanged(Location location) {
            try {
                new StringBuilder("tid=").append(ThreadMethodProxy.currentThread().getId());
                fx.a();
                k kVar = this.a;
                if (kVar != null) {
                    kVar.a(location);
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
                extraInfo.setHashTokenValue(-540000216);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100038, "com/loc/k$a", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_loc_k$a_fork_by_transmit_onLocationChanged(location);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                k kVar = this.a;
                if (kVar != null) {
                    kVar.a(str);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
            try {
                k kVar = this.a;
                if (kVar != null) {
                    kVar.a(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public k(Context context, Handler handler) {
        this.z = context;
        this.a = handler;
        try {
            this.b = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            fv.a(th, "NetworkLocation", "<init>");
        }
        this.f = new ex();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (i == 0) {
            try {
                this.d = 0L;
            } catch (Throwable unused) {
            }
        }
    }

    private void a(int i, int i2, String str, long j2) {
        try {
            if (this.a == null || this.c.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Battery_Saving) {
                return;
            }
            Message messageObtain = Message.obtain();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setProvider("network");
            aMapLocation.setErrorCode(i2);
            aMapLocation.setLocationDetail(str);
            aMapLocation.setLocationType(12);
            messageObtain.obj = aMapLocation;
            messageObtain.what = i;
            this.a.sendMessageDelayed(messageObtain, j2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Location location) {
        Handler handler = this.a;
        if (handler != null) {
            QmiHandler.removeMessages2(handler, 17);
        }
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (gd.a(aMapLocation)) {
                aMapLocation.setProvider("network");
                aMapLocation.setLocationType(12);
                if (!this.e && gd.a(aMapLocation)) {
                    gb.a(this.z, gd.b() - this.D, fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                    this.e = true;
                }
                e(aMapLocation);
                AMapLocation aMapLocationF = f(aMapLocation);
                a(aMapLocationF);
                b(aMapLocationF);
                synchronized (this.o) {
                    a(aMapLocationF, y);
                }
                try {
                    if (gd.a(aMapLocationF)) {
                        if (this.i != null) {
                            this.f8270m = location.getTime() - this.i.getTime();
                            this.n = gd.a(this.i, aMapLocationF);
                        }
                        synchronized (this.p) {
                            this.i = aMapLocationF.m183clone();
                        }
                        this.A = null;
                        this.C = false;
                        this.B = 0;
                    }
                } catch (Throwable th) {
                    fv.a(th, "NetworkLocation", "onLocationChangedLast");
                }
                c(aMapLocationF);
            }
        } catch (Throwable th2) {
            fv.a(th2, "NetworkLocation", "onLocationChanged");
        }
    }

    private void a(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation)) {
            this.d = gd.b();
            synchronized (l) {
                k = gd.b();
                j = aMapLocation.m183clone();
            }
            this.E++;
        }
    }

    private void a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.c.isNeedAddress() || gd.a(aMapLocation, aMapLocation2) >= this.g) {
            return;
        }
        fv.a(aMapLocation, aMapLocation2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        try {
            if ("network".equalsIgnoreCase(str)) {
                this.d = 0L;
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a(LocationManager locationManager) {
        try {
            if (f8269t) {
                return u;
            }
            List<String> allProviders = locationManager.getAllProviders();
            if (allProviders == null || allProviders.size() <= 0) {
                u = false;
            } else {
                u = allProviders.contains("network");
            }
            f8269t = true;
            return u;
        } catch (Throwable th) {
            new StringBuilder("NetworkLocation | hasProvider error: ").append(th.getMessage());
            fx.a();
            return u;
        }
    }

    private void b(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation) && this.a != null) {
            long jB = gd.b();
            if (this.c.getInterval() <= 8000 || jB - this.v > this.c.getInterval() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble("lat", aMapLocation.getLatitude());
                bundle.putDouble("lon", aMapLocation.getLongitude());
                bundle.putFloat("radius", aMapLocation.getAccuracy());
                bundle.putLong("time", aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 14;
                synchronized (this.o) {
                    if (y == null || gd.a(aMapLocation, y) > this.h) {
                        Handler handler = this.a;
                        handler.sendMessage(messageObtain);
                    }
                }
            }
        }
    }

    private boolean b(String str) {
        try {
            ArrayList<String> arrayListB = gd.b(str);
            ArrayList<String> arrayListB2 = gd.b(this.A);
            if (arrayListB.size() < 8 || arrayListB2.size() < 8) {
                return false;
            }
            return gd.a(this.A, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    private void c(AMapLocation aMapLocation) {
        if (aMapLocation.getErrorCode() != 15 || AMapLocationClientOption.AMapLocationMode.Battery_Saving.equals(this.c.getLocationMode())) {
            if (this.c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Battery_Saving) && this.c.getDeviceModeDistanceFilter() > 0.0f) {
                d(aMapLocation);
            } else if (gd.b() - this.v >= this.c.getInterval() - 200) {
                this.v = gd.b();
                d(aMapLocation);
            }
        }
    }

    private void d() {
        LocationManager locationManager;
        String str;
        long interval;
        float deviceModeDistanceFilter;
        LocationListener locationListener;
        TokenCert tokenCertWith;
        if (this.b == null) {
            return;
        }
        try {
            e();
            this.s = true;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.z.getMainLooper();
            }
            this.D = gd.b();
            if (!a(this.b)) {
                fx.a();
                a(17, 13, "no network provider#1402", 0L);
                return;
            }
            try {
                if (gd.a() - q >= 259200000) {
                    if (gd.c(this.z, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                        this.b.sendExtraCommand("gps", "force_xtra_injection", null);
                        q = gd.a();
                        SharedPreferences.Editor editorA = gc.a(this.z, "pref");
                        gc.a(editorA, "lagt", q);
                        gc.a(editorA);
                        fx.a();
                    } else {
                        fv.a(new Exception("n_alec"), "OPENSDK_GL", "rlu_n_alec");
                    }
                }
            } catch (Throwable th) {
                new StringBuilder("GpsLocation | sendExtraCommand error: ").append(th.getMessage());
                fx.a();
            }
            if (this.x == null) {
                this.x = new a(this);
            }
            if (!this.c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Battery_Saving) || this.c.getDeviceModeDistanceFilter() <= 0.0f) {
                locationManager = this.b;
                str = "network";
                interval = 900;
                deviceModeDistanceFilter = 0.0f;
                locationListener = this.x;
                tokenCertWith = TokenCert.with("bpea-auto_create_com_loc_k_d_android_location_LocationManager_requestLocationUpdates");
            } else {
                locationManager = this.b;
                str = "network";
                interval = this.c.getInterval();
                deviceModeDistanceFilter = this.c.getDeviceModeDistanceFilter();
                locationListener = this.x;
                tokenCertWith = TokenCert.with("bpea-auto_create_com_loc_k_d_android_location_LocationManager_requestLocationUpdates");
            }
            LocationProxy.requestLocationUpdates(locationManager, str, interval, deviceModeDistanceFilter, locationListener, looperMyLooper, tokenCertWith);
            a(17, 13, "no enough satellites#1401", this.c.getHttpTimeOut());
        } catch (SecurityException e) {
            fx.a();
            this.s = false;
            gb.a((String) null, 2121);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(e.getMessage());
            sb.append("#1201");
            a(15, 12, StringBuilderCache.release(sb), 0L);
        } catch (Throwable th2) {
            new StringBuilder("NetworkLocation | requestLocationUpdates error: ").append(th2.getMessage());
            fx.a();
            fv.a(th2, "NetworkLocation", "requestLocationUpdates part2");
        }
    }

    private void d(AMapLocation aMapLocation) {
        if (this.a != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 15;
            this.a.sendMessage(messageObtain);
        }
    }

    private void e() {
        if (gd.b() - k > 5000 || !gd.a(j)) {
            return;
        }
        if (this.c.isMockEnable() || !j.isMock()) {
            this.d = gd.b();
            c(j);
        }
    }

    private void e(AMapLocation aMapLocation) {
        try {
            if (!fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) || !this.c.isOffset()) {
                aMapLocation.setOffset(false);
                aMapLocation.setCoordType("WGS84");
                return;
            }
            DPoint dPointA = fy.a(this.z, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
            aMapLocation.setLatitude(dPointA.getLatitude());
            aMapLocation.setLongitude(dPointA.getLongitude());
            aMapLocation.setOffset(this.c.isOffset());
            aMapLocation.setCoordType("GCJ02");
        } catch (Throwable unused) {
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType("WGS84");
        }
    }

    private AMapLocation f(AMapLocation aMapLocation) {
        if (!gd.a(aMapLocation) || this.E < 3) {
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.amap.api.location.AMapLocation a(com.amap.api.location.AMapLocation r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.k.a(com.amap.api.location.AMapLocation, java.lang.String):com.amap.api.location.AMapLocation");
    }

    public final void a() {
        LocationManager locationManager = this.b;
        if (locationManager == null) {
            return;
        }
        try {
            LocationListener locationListener = this.x;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((a) this.x).a();
                this.x = null;
            }
        } catch (Throwable unused) {
        }
        try {
            Handler handler = this.a;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, 17);
            }
        } catch (Throwable unused2) {
        }
        this.D = 0L;
        this.v = 0L;
        this.d = 0L;
        this.E = 0;
        this.w = 0;
        this.f.a();
        this.i = null;
        this.f8270m = 0L;
        this.n = 0.0f;
        this.A = null;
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
                synchronized (this.o) {
                    y = aMapLocation;
                }
            } catch (Throwable th) {
                fv.a(th, "NetworkLocation", "setLastGeoLocation");
            }
        }
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.c = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.c = new AMapLocationClientOption();
        }
        try {
            q = gc.a(this.z, "pref", "lagt", q);
        } catch (Throwable unused) {
        }
        d();
    }

    public final boolean b() {
        AMapLocationClientOption aMapLocationClientOption = this.c;
        return (aMapLocationClientOption == null || aMapLocationClientOption.isOnceLocation() || gd.b() - this.d <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) ? false : true;
    }

    public final boolean c() {
        return gd.b() - this.d <= 2800;
    }
}
