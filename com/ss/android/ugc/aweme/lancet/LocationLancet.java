package com.ss.android.ugc.aweme.lancet;

import android.app.PendingIntent;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.Executor;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class LocationLancet {

    @SettingsKey("lbs_should_req_location")
    public interface LbsShouldReqLocation {

        @Group
        public static final boolean DEFAULT = false;
    }

    public static void requestLocationUpdate() {
        if (shouldRequestLocation("void android.telephony.CellLocation.requestLocationUpdate()")) {
            Origin.callVoid();
        }
    }

    public Location getLastLocation() {
        if (shouldRequestLocation("Location android.location.LocationManager.getLastLocation()")) {
            return (Location) Origin.call();
        }
        return new Location("unknown");
    }

    public Location getLastKnownLocation(String str) {
        if (shouldRequestLocation("Location android.location.LocationManager.getLastKnownLocation(String)")) {
            return (Location) Origin.call();
        }
        return new Location(str);
    }

    public static boolean shouldRequestLocation(String str) {
        if (SettingsManager.getInstance().getBooleanValue("lbs_should_req_location", false)) {
            return true;
        }
        boolean zShouldRequestLocation = SimpleLocationHelper.Companion.getINSTANCE().shouldRequestLocation();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(zShouldRequestLocation);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new Exception(StringBuilderCache.release(sb)));
        return zShouldRequestLocation;
    }

    public void requestSingleUpdate(Criteria criteria, PendingIntent pendingIntent) {
        if (shouldRequestLocation("void android.location.LocationManager.requestSingleUpdate(Criteria,PendingIntent)")) {
            Origin.callVoid();
        }
    }

    public void requestSingleUpdate(String str, PendingIntent pendingIntent) {
        if (shouldRequestLocation("void android.location.LocationManager.requestSingleUpdate(String,PendingIntent)")) {
            Origin.callVoid();
        }
    }

    public void requestSingleUpdate(String str, LocationListener locationListener, Looper looper) {
        if (shouldRequestLocation("void android.location.LocationManager.requestSingleUpdate(String,LocationListener,Looper)")) {
            Origin.callVoid();
        }
    }

    public void requestSingleUpdate(Criteria criteria, LocationListener locationListener, Looper looper) {
        if (shouldRequestLocation("void android.location.LocationManager.requestSingleUpdate(Criteria,LocationListener,Looper)")) {
            Origin.callVoid();
        }
    }

    public void requestLocationUpdates(long j, float f, Criteria criteria, PendingIntent pendingIntent) {
        if (shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(long,float,Criteria,PendingIntent)")) {
            Origin.callVoid();
        }
    }

    public void requestLocationUpdates(String str, long j, float f, LocationListener locationListener) {
        if (shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(String,long,float,LocationListener)")) {
            Origin.callVoid();
        }
    }

    public void requestLocationUpdates(String str, long j, float f, PendingIntent pendingIntent) {
        if (shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(String,long,float,PendingIntent)")) {
            Origin.callVoid();
        }
    }

    public void requestLocationUpdates(String str, long j, float f, Executor executor, LocationListener locationListener) {
        if (shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(String,long,float,Executor,LocationListener)")) {
            Origin.callVoid();
        }
    }

    public void requestLocationUpdates(long j, float f, Criteria criteria, LocationListener locationListener, Looper looper) {
        if (shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(long,float,Criteria,LocationListener,Looper)")) {
            Origin.callVoid();
        }
    }

    public void requestLocationUpdates(String str, long j, float f, LocationListener locationListener, Looper looper) {
        if (shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(String,long,float,LocationListener,Looper)")) {
            Origin.callVoid();
        }
    }

    public void requestLocationUpdates(long j, float f, Criteria criteria, Executor executor, LocationListener locationListener) {
        if (shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(long,float,Criteria,Executor,LocationListener)")) {
            Origin.callVoid();
        }
    }
}
