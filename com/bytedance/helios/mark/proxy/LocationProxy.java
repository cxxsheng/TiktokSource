package com.bytedance.helios.mark.proxy;

import android.app.PendingIntent;
import android.location.Criteria;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.CancellationSignal;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.location.LocationEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.jvm.JvmStatic;

/* loaded from: classes14.dex */
public final class LocationProxy {
    public static final LocationProxy INSTANCE = new LocationProxy();

    /* renamed from: com_bytedance_helios_mark_proxy_LocationProxy_-775161274_android_location_LocationManager_getCurrentLocation, reason: not valid java name */
    public static void m412xad936c7f(LocationManager locationManager, String str, CancellationSignal cancellationSignal, Executor executor, Consumer consumer) {
        if (HeliosOptimize.shouldSkip(100004, locationManager)) {
            locationManager.getCurrentLocation(str, cancellationSignal, executor, consumer);
            return;
        }
        Object[] objArr = {str, cancellationSignal, executor, consumer};
        if (HeliosOptimize.shouldSkip(100004, locationManager, objArr)) {
            locationManager.getCurrentLocation(str, cancellationSignal, executor, consumer);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Ljava/util/function/Consumer;)V");
        extraInfo.setHashTokenValue(-775161274);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100004, "android/location/LocationManager", "getCurrentLocation", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.getCurrentLocation(str, cancellationSignal, executor, consumer);
    }

    public static boolean com_bytedance_helios_mark_proxy_LocationProxy_1919936622_android_location_LocationManager_addGpsStatusListener(LocationManager locationManager, GpsStatus.Listener listener) {
        if (HeliosOptimize.shouldSkip(100005, locationManager)) {
            return locationManager.addGpsStatusListener(listener);
        }
        Object[] objArr = {listener};
        if (HeliosOptimize.shouldSkip(100005, locationManager, objArr)) {
            return locationManager.addGpsStatusListener(listener);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/GpsStatus$Listener;)Z");
        extraInfo.setHashTokenValue(1919936622);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100005, "android/location/LocationManager", "addGpsStatusListener", locationManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : locationManager.addGpsStatusListener(listener);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, PendingIntent pendingIntent, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                LocationEntry.Companion.requestLocationUpdates(locationManager, j, f, criteria, pendingIntent, cert);
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.LocationProxy", "reloc1upd7", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(locationManager, j, f, criteria, pendingIntent);
    }

    @JvmStatic
    public static final Boolean addGpsStatusListener(LocationManager locationManager, GpsStatus.Listener listener, TokenCert tokenCert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                return LocationEntry.Companion.addGpsStatusListener(locationManager, listener, tokenCert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.LocationProxy", "addGpsStatusListener", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Boolean.FALSE;
            }
        }
        return Boolean.valueOf(com_bytedance_helios_mark_proxy_LocationProxy_1919936622_android_location_LocationManager_addGpsStatusListener(locationManager, listener));
    }

    @JvmStatic
    public static final Location getLastKnownLocation(LocationManager locationManager, String str, TokenCert tokenCert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                return LocationEntry.Companion.getLastKnownLocation(locationManager, str, tokenCert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.LocationProxy", "getLastKnownLocation", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_getLastKnownLocation(locationManager, str);
    }

    @JvmStatic
    public static final void getCurrentLocation(LocationManager locationManager, String str, CancellationSignal cancellationSignal, Executor executor, Consumer<Location> consumer, TokenCert tokenCert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                LocationEntry.Companion.getCurrentLocation(locationManager, str, cancellationSignal, executor, consumer, tokenCert);
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.LocationProxy", "getCurrentLocation", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        m412xad936c7f(locationManager, str, cancellationSignal, executor, consumer);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, PendingIntent pendingIntent, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                LocationEntry.Companion.requestLocationUpdates(locationManager, str, j, f, pendingIntent, cert);
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.LocationProxy", "reloc1upd7", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(locationManager, str, j, f, pendingIntent);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                LocationEntry.Companion.requestLocationUpdates(locationManager, str, j, f, locationListener, cert);
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.LocationProxy", "reloc1upd7", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(locationManager, str, j, f, locationListener);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Looper looper, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                LocationEntry.Companion.requestLocationUpdates(locationManager, str, j, f, locationListener, looper, cert);
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.LocationProxy", "reloc1upd7", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(locationManager, str, j, f, locationListener, looper);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, Executor executor, LocationListener locationListener, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                LocationEntry.Companion.requestLocationUpdates(locationManager, str, j, f, executor, locationListener, cert);
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.LocationProxy", "reloc1upd7", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(locationManager, str, j, f, executor, locationListener);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, Executor executor, LocationListener locationListener, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                LocationEntry.Companion.requestLocationUpdates(locationManager, j, f, criteria, executor, locationListener, cert);
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.LocationProxy", "reloc1upd7", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(locationManager, j, f, criteria, executor, locationListener);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, LocationListener locationListener, Looper looper, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                LocationEntry.Companion.requestLocationUpdates(locationManager, j, f, criteria, locationListener, looper, cert);
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.LocationProxy", "reloc1upd7", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(locationManager, j, f, criteria, locationListener, looper);
    }
}
