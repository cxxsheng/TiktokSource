package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.GnssStatus;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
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
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class h {
    public static AMapLocation j;
    public static long k;
    public static Object l = new Object();
    public static long q = 0;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f8266t = false;
    public static boolean u = false;
    public static volatile AMapLocation y = null;
    public long A;
    public int B;
    public GnssStatus.Callback F;
    public Handler a;
    public LocationManager b;
    public AMapLocationClientOption c;
    public long d;
    public boolean e;
    public ex f;
    public AMapLocation i;

    /* renamed from: m, reason: collision with root package name */
    public long f8268m;
    public float n;
    public Context z;
    public int g = ReportExperiment.MASK_REPORT;
    public int h = 80;
    public Object o = new Object();
    public Object p = new Object();
    public int C = 0;
    public GpsStatus D = null;
    public GpsStatus.Listener E = null;
    public AMapLocationClientOption.GeoLanguage r = AMapLocationClientOption.GeoLanguage.DEFAULT;
    public boolean s = true;
    public long v = 0;
    public int w = 0;
    public LocationListener x = null;
    public String G = null;
    public boolean H = false;
    public int I = 0;

    /* renamed from: J, reason: collision with root package name */
    public boolean f8267J = false;

    public static class a implements LocationListener {
        public AsyncContext _async_context;
        public h a;

        public a(h hVar) {
            this.a = hVar;
        }

        public final void a() {
            this.a = null;
        }

        public final void com_loc_h$a_fork_by_transmit_onLocationChanged(Location location) {
            try {
                new StringBuilder("tid=").append(ThreadMethodProxy.currentThread().getId());
                fx.a();
                h hVar = this.a;
                if (hVar != null) {
                    hVar.a(location);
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
                extraInfo.setHashTokenValue(-540003099);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100038, "com/loc/h$a", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_loc_h$a_fork_by_transmit_onLocationChanged(location);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                h hVar = this.a;
                if (hVar != null) {
                    hVar.a(str);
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
                h hVar = this.a;
                if (hVar != null) {
                    hVar.a(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public h(Context context, Handler handler) {
        this.z = context;
        this.a = handler;
        try {
            this.b = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            fv.a(th, "GpsLocation", "<init>");
        }
        this.f = new ex();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (i == 0) {
            try {
                this.d = 0L;
                this.C = 0;
            } catch (Throwable unused) {
            }
        }
    }

    private void a(int i, int i2, String str, long j2) {
        try {
            if (this.a == null || this.c.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
                return;
            }
            Message messageObtain = Message.obtain();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setProvider("gps");
            aMapLocation.setErrorCode(i2);
            aMapLocation.setLocationDetail(str);
            aMapLocation.setLocationType(1);
            messageObtain.obj = aMapLocation;
            messageObtain.what = i;
            this.a.sendMessageDelayed(messageObtain, j2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GnssStatus gnssStatus) {
        int i = 0;
        if (gnssStatus != null) {
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    int satelliteCount = gnssStatus.getSatelliteCount();
                    int i2 = 0;
                    while (i < satelliteCount) {
                        try {
                            if (gnssStatus.usedInFix(i)) {
                                i2++;
                            }
                            i++;
                        } catch (Throwable th) {
                            th = th;
                            i = i2;
                            fv.a(th, "GpsLocation_Gnss", "GPS_EVENT_SATELLITE_STATUS");
                            this.C = i;
                        }
                    }
                    i = i2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        this.C = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Location location) {
        Handler handler = this.a;
        if (handler != null) {
            QmiHandler.removeMessages2(handler, 8);
        }
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (gd.a(aMapLocation)) {
                aMapLocation.setProvider("gps");
                aMapLocation.setLocationType(1);
                if (!this.e && gd.a(aMapLocation)) {
                    gb.a(this.z, gd.b() - this.A, fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                    this.e = true;
                }
                if (gd.a(aMapLocation, this.C)) {
                    aMapLocation.setMock(true);
                    aMapLocation.setTrustedLevel(4);
                    if (!this.c.isMockEnable()) {
                        int i = this.w;
                        if (i <= 3) {
                            this.w = i + 1;
                            return;
                        }
                        gb.a((String) null, 2152);
                        aMapLocation.setErrorCode(15);
                        aMapLocation.setLocationDetail("GpsLocation has been mocked!#1501");
                        aMapLocation.setLatitude(0.0d);
                        aMapLocation.setLongitude(0.0d);
                        aMapLocation.setAltitude(0.0d);
                        aMapLocation.setSpeed(0.0f);
                        aMapLocation.setAccuracy(0.0f);
                        aMapLocation.setBearing(0.0f);
                        aMapLocation.setExtras(null);
                        c(aMapLocation);
                        return;
                    }
                } else {
                    this.w = 0;
                }
                aMapLocation.setSatellites(this.C);
                e(aMapLocation);
                f(aMapLocation);
                h(aMapLocation);
                AMapLocation aMapLocationG = g(aMapLocation);
                a(aMapLocationG);
                b(aMapLocationG);
                synchronized (this.o) {
                    a(aMapLocationG, y);
                }
                try {
                    if (gd.a(aMapLocationG)) {
                        if (this.i != null) {
                            this.f8268m = location.getTime() - this.i.getTime();
                            this.n = gd.a(this.i, aMapLocationG);
                        }
                        synchronized (this.p) {
                            this.i = aMapLocationG.m183clone();
                        }
                        this.G = null;
                        this.H = false;
                        this.I = 0;
                    }
                } catch (Throwable th) {
                    fv.a(th, "GpsLocation", "onLocationChangedLast");
                }
                c(aMapLocationG);
            }
        } catch (Throwable th2) {
            fv.a(th2, "GpsLocation", "onLocationChanged");
        }
    }

    private void a(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation)) {
            this.d = gd.b();
            synchronized (l) {
                k = gd.b();
                j = aMapLocation.m183clone();
            }
            this.B++;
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
            if ("gps".equalsIgnoreCase(str)) {
                this.d = 0L;
                this.C = 0;
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a(LocationManager locationManager) {
        try {
            if (f8266t) {
                return u;
            }
            List<String> allProviders = locationManager.getAllProviders();
            if (allProviders == null || allProviders.size() <= 0) {
                u = false;
            } else {
                u = allProviders.contains("gps");
            }
            f8266t = true;
            return u;
        } catch (Throwable th) {
            new StringBuilder("GpsLocation | hasProvider error: ").append(th.getMessage());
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
                messageObtain.what = 5;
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
            ArrayList<String> arrayListB2 = gd.b(this.G);
            if (arrayListB.size() < 8 || arrayListB2.size() < 8) {
                return false;
            }
            return gd.a(this.G, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    private void c(AMapLocation aMapLocation) {
        if (aMapLocation.getErrorCode() != 15 || AMapLocationClientOption.AMapLocationMode.Device_Sensors.equals(this.c.getLocationMode())) {
            if (this.c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Device_Sensors) && this.c.getDeviceModeDistanceFilter() > 0.0f) {
                d(aMapLocation);
            } else if (gd.b() - this.v >= this.c.getInterval() - 200) {
                this.v = gd.b();
                d(aMapLocation);
            }
        }
    }

    public static boolean com_loc_h_1031460649_android_location_LocationManager_registerGnssStatusCallback(LocationManager locationManager, GnssStatus.Callback callback) {
        if (HeliosOptimize.shouldSkip(100011, locationManager)) {
            return locationManager.registerGnssStatusCallback(callback);
        }
        Object[] objArr = {callback};
        if (HeliosOptimize.shouldSkip(100011, locationManager, objArr)) {
            return locationManager.registerGnssStatusCallback(callback);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/GnssStatus$Callback;)Z");
        extraInfo.setHashTokenValue(1031460649);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100011, "android/location/LocationManager", "registerGnssStatusCallback", locationManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : locationManager.registerGnssStatusCallback(callback);
    }

    private void d(AMapLocation aMapLocation) {
        if (this.a != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 2;
            this.a.sendMessage(messageObtain);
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

    private void f(AMapLocation aMapLocation) {
        try {
            int i = this.C;
            if (i >= 4) {
                aMapLocation.setGpsAccuracyStatus(1);
            } else if (i == 0) {
                aMapLocation.setGpsAccuracyStatus(-1);
            } else {
                aMapLocation.setGpsAccuracyStatus(0);
            }
        } catch (Throwable unused) {
        }
    }

    private AMapLocation g(AMapLocation aMapLocation) {
        if (!gd.a(aMapLocation) || this.B < 3) {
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

    public static void h(AMapLocation aMapLocation) {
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

    private void i() {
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
            n();
            this.s = true;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.z.getMainLooper();
            }
            this.A = gd.b();
            if (!a(this.b)) {
                fx.a();
                a(8, 14, "no gps provider#1402", 0L);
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
            if (!this.c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Device_Sensors) || this.c.getDeviceModeDistanceFilter() <= 0.0f) {
                locationManager = this.b;
                str = "gps";
                interval = 900;
                deviceModeDistanceFilter = 0.0f;
                locationListener = this.x;
                tokenCertWith = TokenCert.with("bpea-auto_create_com_loc_h_i_android_location_LocationManager_requestLocationUpdates");
            } else {
                locationManager = this.b;
                str = "gps";
                interval = this.c.getInterval();
                deviceModeDistanceFilter = this.c.getDeviceModeDistanceFilter();
                locationListener = this.x;
                tokenCertWith = TokenCert.with("bpea-auto_create_com_loc_h_i_android_location_LocationManager_requestLocationUpdates");
            }
            LocationProxy.requestLocationUpdates(locationManager, str, interval, deviceModeDistanceFilter, locationListener, looperMyLooper, tokenCertWith);
            if (Build.VERSION.SDK_INT >= 24) {
                GnssStatus.Callback callback = new GnssStatus.Callback() { // from class: com.loc.h.1
                    @Override // android.location.GnssStatus.Callback
                    public final void onFirstFix(int i) {
                        h.l();
                    }

                    @Override // android.location.GnssStatus.Callback
                    public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                        h.this.a(gnssStatus);
                    }

                    @Override // android.location.GnssStatus.Callback
                    public final void onStarted() {
                        h.j();
                    }

                    @Override // android.location.GnssStatus.Callback
                    public final void onStopped() {
                        h.this.k();
                    }
                };
                this.F = callback;
                com_loc_h_1031460649_android_location_LocationManager_registerGnssStatusCallback(this.b, callback);
            } else {
                GpsStatus.Listener listener = new GpsStatus.Listener() { // from class: com.loc.h.2
                    /* renamed from: com_loc_h$2_-338047714_android_location_LocationManager_getGpsStatus, reason: not valid java name */
                    public static GpsStatus m734x95236260(LocationManager locationManager2, GpsStatus gpsStatus) {
                        if (HeliosOptimize.shouldSkip(100040, locationManager2)) {
                            return locationManager2.getGpsStatus(gpsStatus);
                        }
                        Object[] objArr = {gpsStatus};
                        if (HeliosOptimize.shouldSkip(100040, locationManager2, objArr)) {
                            return locationManager2.getGpsStatus(gpsStatus);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/GpsStatus;)Landroid/location/GpsStatus;");
                        extraInfo.setHashTokenValue(-338047714);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(100040, "android/location/LocationManager", "getGpsStatus", locationManager2, objArr, "android.location.GpsStatus", extraInfo);
                        return resultPreInvoke.isIntercept() ? (GpsStatus) resultPreInvoke.getReturnValue() : locationManager2.getGpsStatus(gpsStatus);
                    }

                    @Override // android.location.GpsStatus.Listener
                    public final void onGpsStatusChanged(int i) {
                        try {
                            h hVar = h.this;
                            LocationManager locationManager2 = hVar.b;
                            if (locationManager2 == null) {
                                return;
                            }
                            hVar.D = m734x95236260(locationManager2, hVar.D);
                            if (i == 1) {
                                h.j();
                                return;
                            }
                            if (i == 2) {
                                h.this.k();
                            } else if (i == 3) {
                                h.l();
                            } else if (i == 4) {
                                h.this.m();
                            }
                        } catch (Throwable th2) {
                            new StringBuilder("GpsLocation | onGpsStatusChanged error: ").append(th2.getMessage());
                            fx.a();
                            fv.a(th2, "GpsLocation", "onGpsStatusChanged");
                        }
                    }
                };
                this.E = listener;
                LocationProxy.addGpsStatusListener(this.b, listener, TokenCert.with("bpea-auto_create_com_loc_h_i_android_location_LocationManager_addGpsStatusListener")).booleanValue();
                fx.a();
            }
            a(8, 14, "no enough satellites#1401", this.c.getHttpTimeOut());
        } catch (SecurityException e) {
            fx.a();
            this.s = false;
            gb.a((String) null, 2121);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(e.getMessage());
            sb.append("#1201");
            a(2, 12, StringBuilderCache.release(sb), 0L);
        } catch (Throwable th2) {
            new StringBuilder("GpsLocation | requestLocationUpdates error: ").append(th2.getMessage());
            fx.a();
            fv.a(th2, "GpsLocation", "requestLocationUpdates part2");
        }
    }

    public static void j() {
        fx.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        fx.a();
        this.C = 0;
    }

    public static void l() {
        fx.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        Iterable<GpsSatellite> satellites;
        int i = 0;
        try {
            GpsStatus gpsStatus = this.D;
            if (gpsStatus != null && (satellites = gpsStatus.getSatellites()) != null) {
                Iterator<GpsSatellite> it = satellites.iterator();
                int maxSatellites = this.D.getMaxSatellites();
                while (it.hasNext() && i < maxSatellites) {
                    if (it.next().usedInFix()) {
                        i++;
                    }
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GpsLocation", "GPS_EVENT_SATELLITE_STATUS");
        }
        this.C = i;
    }

    private void n() {
        if (gd.b() - k > 5000 || !gd.a(j)) {
            return;
        }
        if (this.c.isMockEnable() || !j.isMock()) {
            this.d = gd.b();
            c(j);
        }
    }

    public static boolean o() {
        try {
            return ((Boolean) fz.a(y.c("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), y.c("UaXNOYXZpU3RhcnRlZA=="), (Object[]) null, (Class<?>[]) null)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    private AMapLocation p() {
        float f;
        float f2;
        try {
            if (gd.a(this.i) && fu.k() && o()) {
                JSONObject jSONObject = new JSONObject((String) fz.a(y.c("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), y.c("UZ2V0TmF2aUxvY2F0aW9u"), (Object[]) null, (Class<?>[]) null));
                long jOptLong = jSONObject.optLong("time");
                if (!this.f8267J) {
                    this.f8267J = true;
                    gb.a("useNaviLoc", "use NaviLoc");
                }
                if (gd.a() - jOptLong <= 5500) {
                    double dOptDouble = jSONObject.optDouble("lat", 0.0d);
                    double dOptDouble2 = jSONObject.optDouble("lng", 0.0d);
                    float f3 = 0.0f;
                    try {
                        f = Float.parseFloat(jSONObject.optString("accuracy", "0"));
                    } catch (NumberFormatException unused) {
                        f = 0.0f;
                    }
                    double dOptDouble3 = jSONObject.optDouble("altitude", 0.0d);
                    try {
                        f2 = Float.parseFloat(jSONObject.optString("bearing", "0"));
                    } catch (NumberFormatException unused2) {
                        f2 = 0.0f;
                    }
                    try {
                        f3 = (Float.parseFloat(jSONObject.optString("speed", "0")) * 10.0f) / 36.0f;
                    } catch (NumberFormatException unused3) {
                    }
                    AMapLocation aMapLocation = new AMapLocation("lbs");
                    aMapLocation.setLocationType(9);
                    aMapLocation.setLatitude(dOptDouble);
                    aMapLocation.setLongitude(dOptDouble2);
                    aMapLocation.setAccuracy(f);
                    aMapLocation.setAltitude(dOptDouble3);
                    aMapLocation.setBearing(f2);
                    aMapLocation.setSpeed(f3);
                    aMapLocation.setTime(jOptLong);
                    aMapLocation.setCoordType("GCJ02");
                    if (gd.a(aMapLocation, this.i) <= 300.0f) {
                        synchronized (this.p) {
                            this.i.setLongitude(dOptDouble2);
                            this.i.setLatitude(dOptDouble);
                            this.i.setAccuracy(f);
                            this.i.setBearing(f2);
                            this.i.setSpeed(f3);
                            this.i.setTime(jOptLong);
                            this.i.setCoordType("GCJ02");
                        }
                        return aMapLocation;
                    }
                }
            }
        } catch (Throwable unused4) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.amap.api.location.AMapLocation a(com.amap.api.location.AMapLocation r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.h.a(com.amap.api.location.AMapLocation, java.lang.String):com.amap.api.location.AMapLocation");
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
            GpsStatus.Listener listener = this.E;
            if (listener != null) {
                this.b.removeGpsStatusListener(listener);
            }
        } catch (Throwable unused2) {
        }
        try {
            GnssStatus.Callback callback = this.F;
            if (callback != null) {
                this.b.unregisterGnssStatusCallback(callback);
            }
        } catch (Throwable unused3) {
        }
        try {
            Handler handler = this.a;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, 8);
            }
        } catch (Throwable unused4) {
        }
        this.C = 0;
        this.A = 0L;
        this.v = 0L;
        this.d = 0L;
        this.B = 0;
        this.w = 0;
        this.f.a();
        this.i = null;
        this.f8268m = 0L;
        this.n = 0.0f;
        this.G = null;
        this.f8267J = false;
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
                fv.a(th, "GpsLocation", "setLastGeoLocation");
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
        i();
    }

    public final void b(AMapLocationClientOption aMapLocationClientOption) {
        Handler handler;
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        this.c = aMapLocationClientOption;
        if (aMapLocationClientOption.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors && (handler = this.a) != null) {
            QmiHandler.removeMessages2(handler, 8);
        }
        if (this.r != this.c.getGeoLanguage()) {
            synchronized (this.o) {
                y = null;
            }
        }
        this.r = this.c.getGeoLanguage();
    }

    public final boolean b() {
        return gd.b() - this.d <= 2800;
    }

    public final void c() {
        this.w = 0;
    }

    public final int d() {
        LocationManager locationManager = this.b;
        if (locationManager == null || !a(locationManager)) {
            return 1;
        }
        int i = Settings.Secure.getInt(this.z.getContentResolver(), "location_mode", 0);
        if (i == 0) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        return !this.s ? 4 : 0;
    }

    public final int e() {
        return this.C;
    }

    public final boolean f() {
        AMapLocationClientOption aMapLocationClientOption = this.c;
        return (aMapLocationClientOption == null || aMapLocationClientOption.isOnceLocation() || gd.b() - this.d <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) ? false : true;
    }
}
