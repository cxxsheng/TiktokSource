package com.bytedance.bpea.entry.api.location;

import android.app.PendingIntent;
import android.location.Criteria;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.CancellationSignal;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS0S0400101_20;
import kotlin.jvm.internal.ALambdaS0S1200101_20;
import kotlin.jvm.internal.ALambdaS0S1300101_20;
import kotlin.jvm.internal.ALambdaS139S0400000_20;
import kotlin.jvm.internal.ALambdaS149S1200000_20;
import kotlin.jvm.internal.ALambdaS196S1100000_20;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS89S1300000_20;

/* loaded from: classes14.dex */
public final class LocationEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final Boolean addGpsStatusListener(LocationManager locationManager, GpsStatus.Listener listener, Cert cert) {
        return Companion.addGpsStatusListener(locationManager, listener, cert);
    }

    @JvmStatic
    public static final void getCurrentLocation(LocationManager locationManager, String str, CancellationSignal cancellationSignal, Executor executor, Consumer<Location> consumer, Cert cert) {
        Companion.getCurrentLocation(locationManager, str, cancellationSignal, executor, consumer, cert);
    }

    @JvmStatic
    public static final Location getLastKnownLocation(LocationManager locationManager, String str, Cert cert) {
        return Companion.getLastKnownLocation(locationManager, str, cert);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, PendingIntent pendingIntent, Cert cert) {
        Companion.requestLocationUpdates(locationManager, j, f, criteria, pendingIntent, cert);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, LocationListener locationListener, Looper looper, Cert cert) {
        Companion.requestLocationUpdates(locationManager, j, f, criteria, locationListener, looper, cert);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, Executor executor, LocationListener locationListener, Cert cert) {
        Companion.requestLocationUpdates(locationManager, j, f, criteria, executor, locationListener, cert);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, PendingIntent pendingIntent, Cert cert) {
        Companion.requestLocationUpdates(locationManager, str, j, f, pendingIntent, cert);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Looper looper, Cert cert) {
        Companion.requestLocationUpdates(locationManager, str, j, f, locationListener, looper, cert);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Cert cert) {
        Companion.requestLocationUpdates(locationManager, str, j, f, locationListener, cert);
    }

    @JvmStatic
    public static final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, Executor executor, LocationListener locationListener, Cert cert) {
        Companion.requestLocationUpdates(locationManager, str, j, f, executor, locationListener, cert);
    }

    @JvmStatic
    public static final void requestSingleUpdate(LocationManager locationManager, Criteria criteria, PendingIntent pendingIntent, Cert cert) {
        Companion.requestSingleUpdate(locationManager, criteria, pendingIntent, cert);
    }

    @JvmStatic
    public static final void requestSingleUpdate(LocationManager locationManager, Criteria criteria, LocationListener locationListener, Looper looper, Cert cert) {
        Companion.requestSingleUpdate(locationManager, criteria, locationListener, looper, cert);
    }

    @JvmStatic
    public static final void requestSingleUpdate(LocationManager locationManager, String str, PendingIntent pendingIntent, Cert cert) {
        Companion.requestSingleUpdate(locationManager, str, pendingIntent, cert);
    }

    @JvmStatic
    public static final void requestSingleUpdate(LocationManager locationManager, String str, LocationListener locationListener, Looper looper, Cert cert) {
        Companion.requestSingleUpdate(locationManager, str, locationListener, looper, cert);
    }

    public static final class Companion {
        private final CertContext buildLocationContext(Cert cert, String str, int i) {
            return new CertContext(cert, str, i, new String[]{"latitudeAndLongitude"}, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
        }

        @JvmStatic
        public final Boolean addGpsStatusListener(LocationManager locationManager, GpsStatus.Listener listener, Cert cert) {
            return (Boolean) BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_addGpsStatusListener", 100005), new ALambdaS545S0200000_20(locationManager, listener, 15));
        }

        @JvmStatic
        public final Location getLastKnownLocation(LocationManager locationManager, String str, Cert cert) {
            return (Location) BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_getLastKnownLocation", 100000), new ALambdaS196S1100000_20(locationManager, str, 2));
        }

        @JvmStatic
        public final void requestSingleUpdate(LocationManager locationManager, String str, PendingIntent pendingIntent, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_requestSingleUpdate", 100002), new ALambdaS149S1200000_20(locationManager, str, pendingIntent, 2));
        }

        @JvmStatic
        public final void requestSingleUpdate(LocationManager locationManager, Criteria criteria, PendingIntent pendingIntent, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_requestSingleUpdate", 100002), new ALambdaS294S0300000_20(locationManager, criteria, pendingIntent, 4));
        }

        @JvmStatic
        public final void requestSingleUpdate(LocationManager locationManager, String str, LocationListener locationListener, Looper looper, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_requestSingleUpdate", 100002), new ALambdaS89S1300000_20(locationManager, str, locationListener, looper, 0));
        }

        @JvmStatic
        public final void requestSingleUpdate(LocationManager locationManager, Criteria criteria, LocationListener locationListener, Looper looper, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_requestSingleUpdate", 100002), new ALambdaS139S0400000_20(locationManager, criteria, locationListener, looper, 2));
        }

        @JvmStatic
        public final void getCurrentLocation(final LocationManager locationManager, final String str, final CancellationSignal cancellationSignal, final Executor executor, final Consumer<Location> consumer, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_getCurrentLocation", 100004), new Function0<Unit>() { // from class: com.bytedance.bpea.entry.api.location.LocationEntry$Companion$getCurrentLocation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* renamed from: com_bytedance_bpea_entry_api_location_LocationEntry$Companion$getCurrentLocation$1_-889570490_android_location_LocationManager_getCurrentLocation, reason: not valid java name */
                public static void m388xb3d937a9(LocationManager locationManager2, String str2, CancellationSignal cancellationSignal2, Executor executor2, Consumer consumer2) {
                    if (HeliosOptimize.shouldSkip(100004, locationManager2)) {
                        locationManager2.getCurrentLocation(str2, cancellationSignal2, executor2, consumer2);
                        return;
                    }
                    Object[] objArr = {str2, cancellationSignal2, executor2, consumer2};
                    if (HeliosOptimize.shouldSkip(100004, locationManager2, objArr)) {
                        locationManager2.getCurrentLocation(str2, cancellationSignal2, executor2, consumer2);
                        return;
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Ljava/util/function/Consumer;)V");
                    extraInfo.setHashTokenValue(-889570490);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100004, "android/location/LocationManager", "getCurrentLocation", locationManager2, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                    locationManager2.getCurrentLocation(str2, cancellationSignal2, executor2, consumer2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    m388xb3d937a9(locationManager, str, cancellationSignal, executor, consumer);
                    return Unit.INSTANCE;
                }
            });
        }

        @JvmStatic
        public final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_requestLocationUpdates", 100001), new ALambdaS0S1200101_20(locationManager, str, j, f, locationListener, 0));
        }

        @JvmStatic
        public final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, PendingIntent pendingIntent, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_requestLocationUpdates", 100001), new ALambdaS0S1200101_20(locationManager, str, j, f, pendingIntent, 1));
        }

        @JvmStatic
        public final void requestLocationUpdates(final LocationManager locationManager, final long j, final float f, final Criteria criteria, final PendingIntent pendingIntent, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_requestLocationUpdates", 100001), new Function0<Unit>() { // from class: com.bytedance.bpea.entry.api.location.LocationEntry$Companion$requestLocationUpdates$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(locationManager, j, f, criteria, pendingIntent);
                    return Unit.INSTANCE;
                }
            });
        }

        @JvmStatic
        public final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Looper looper, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_requestLocationUpdates", 100001), new ALambdaS0S1300101_20(locationManager, str, j, f, locationListener, looper, 0));
        }

        @JvmStatic
        public final void requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, LocationListener locationListener, Looper looper, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_requestLocationUpdates", 100001), new ALambdaS0S0400101_20(locationManager, j, f, criteria, locationListener, looper, 0));
        }

        @JvmStatic
        public final void requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, Executor executor, LocationListener locationListener, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_requestLocationUpdates", 100001), new ALambdaS0S0400101_20(locationManager, j, f, criteria, executor, locationListener, 1));
        }

        @JvmStatic
        public final void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, Executor executor, LocationListener locationListener, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildLocationContext(cert, "location_requestLocationUpdates", 100001), new ALambdaS0S1300101_20(locationManager, str, j, f, executor, locationListener, 1));
        }
    }
}
