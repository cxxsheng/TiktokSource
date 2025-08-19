package com.bytedance.bdlocation.service;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.BaseLocate;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.client.BDPoint;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class SystemBaseLocationImpl extends BaseLocate {
    public final Handler mHandler;
    public LocationManager mManager;

    @Override // com.bytedance.bdlocation.api.ILocate
    public float calculateLineDistance(BDPoint bDPoint, BDPoint bDPoint2) {
        return -1.0f;
    }

    public boolean checkProviderDisabled(int i, boolean z, boolean z2) {
        return i == 2 ? z && z2 : i == 0 ? z2 : z;
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public BDPoint convertGCJ02(BDPoint bDPoint) {
        return null;
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public String getLocateName() {
        return "Android";
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public boolean isAMapDataAvailable(double d, double d2) {
        return false;
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public void stopLocation() {
    }

    public class TimeOutRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public BDLocationCallback mCallback;
        public LocationListener mListener;
        public LocationOption mOption;
        public long mTimeoutStartTime = SystemClock.elapsedRealtime();

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            SystemBaseLocationImpl.this.onError(this.mListener, "timeout", "0", this.mCallback, this.mTimeoutStartTime, this.mOption);
        }

        public TimeOutRunnable(LocationListener locationListener, LocationOption locationOption, BDLocationCallback bDLocationCallback) {
            this.mListener = locationListener;
            this.mCallback = bDLocationCallback;
            this.mOption = locationOption;
        }
    }

    public int getLocationType(BDLocation bDLocation) {
        if (bDLocation != null) {
            return bDLocation.getLocationType();
        }
        return 0;
    }

    public class SystemLocationListener implements LocationListener {
        public AsyncContext _async_context;
        public BDLocationCallback mCallback;
        public boolean mGpsDisabled;
        public long mLocationStartTime;
        public boolean mNetworkDisabled;
        public LocationOption mOption;
        public TimeOutRunnable mTimeOutRunnable;

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            Object[] objArr = {location};
            if (!(HeliosOptimize.shouldSkip(100038, this, objArr) | HeliosOptimize.shouldSkip(100038, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/Location;)V");
                extraInfo.setHashTokenValue(-1291267324);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100038, "com/bytedance/bdlocation/service/SystemBaseLocationImpl$SystemLocationListener", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_bdlocation_service_SystemBaseLocationImpl$SystemLocationListener_fork_by_transmit_onLocationChanged(location);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SystemBaseLocationImpl:onProviderEnabled:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
            this.mNetworkDisabled = false;
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) throws JSONException {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SystemBaseLocationImpl:onProviderDisabled:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
            if ("gps".equals(str)) {
                this.mGpsDisabled = true;
            } else {
                this.mNetworkDisabled = true;
            }
            if (SystemBaseLocationImpl.this.checkProviderDisabled(this.mOption.getMode(), this.mGpsDisabled, this.mNetworkDisabled)) {
                TimeOutRunnable timeOutRunnable = this.mTimeOutRunnable;
                if (timeOutRunnable != null) {
                    QmiHandler.removeCallbacks2(SystemBaseLocationImpl.this.mHandler, timeOutRunnable);
                }
                SystemBaseLocationImpl.this.onError(this, "provider disabled", "62", this.mCallback, this.mLocationStartTime, this.mOption);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 10, insn: 0x00a9: IGET (r9 I:com.bytedance.bdlocation.service.SystemBaseLocationImpl) = (r10 I:com.bytedance.bdlocation.service.SystemBaseLocationImpl$SystemLocationListener) (LINE:17170601) com.bytedance.bdlocation.service.SystemBaseLocationImpl.SystemLocationListener.this$0 com.bytedance.bdlocation.service.SystemBaseLocationImpl, block:B:19:0x0099 */
        /* JADX WARN: Type inference failed for: r10v0, types: [android.location.LocationListener, com.bytedance.bdlocation.service.SystemBaseLocationImpl$SystemLocationListener] */
        public void com_bytedance_bdlocation_service_SystemBaseLocationImpl$SystemLocationListener_fork_by_transmit_onLocationChanged(Location location) throws JSONException {
            ?? r10;
            BDLocation bDLocationTransform;
            try {
                SystemBaseLocationImpl.this.removeListener(this);
                TimeOutRunnable timeOutRunnable = this.mTimeOutRunnable;
                if (timeOutRunnable != null) {
                    QmiHandler.removeCallbacks2(SystemBaseLocationImpl.this.mHandler, timeOutRunnable);
                }
                if (this.mOption.isLocationChanged()) {
                    Logger.d("Network Location Changed!");
                    return;
                }
                this.mOption.setLocationChanged(true);
                String provider = location.getProvider();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SystemBaseLocationImpl onLocationChanged provider:");
                sb.append(provider);
                Logger.d(StringBuilderCache.release(sb));
                if (provider.equals("gps")) {
                    bDLocationTransform = SystemBaseLocationImpl.this.transform(location, 1);
                } else if (provider.equals("network")) {
                    bDLocationTransform = SystemBaseLocationImpl.this.transform(location, 4);
                } else {
                    bDLocationTransform = null;
                }
                LocationMonitor.locationTraceLogEnd(this.mOption.getLocationTraceLogger(), "core_locate_duration");
                SystemBaseLocationImpl.this.geocodeAndCallback(bDLocationTransform, this.mOption, this.mCallback, this.mLocationStartTime);
                LocationMonitor.doDesiredLocationDuration(SystemBaseLocationImpl.this.getLocateName(), SystemClock.elapsedRealtime() - this.mLocationStartTime, "200", "success", null, this.mOption.isChineseRegion(), SystemBaseLocationImpl.this.getLocationType(bDLocationTransform));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.se.SystemBaseLocationImpl$SystemLocationListener", "com_bytedance_bdlocation_service_SystemBaseLocationImpl$SystemLocationListener_fork_by_transmit_onLocationChanged", "java/lang/Exception", ProfileManager.VERSION);
                Logger.e("SystemBaseLocationImpl:network listener error", e);
                SystemBaseLocationImpl.this.onError(r10, e.getMessage(), "24", r10.mCallback, r10.mLocationStartTime, r10.mOption);
            }
        }

        public SystemLocationListener(LocationOption locationOption, BDLocationCallback bDLocationCallback) {
            this.mOption = locationOption;
            this.mCallback = bDLocationCallback;
            TimeOutRunnable timeOutRunnable = SystemBaseLocationImpl.this.new TimeOutRunnable(this, locationOption, bDLocationCallback);
            this.mTimeOutRunnable = timeOutRunnable;
            SystemBaseLocationImpl.this.mHandler.postDelayed(timeOutRunnable, locationOption.getLocationTimeOutMs());
            this.mLocationStartTime = SystemClock.elapsedRealtime();
            LocationMonitor.locationTraceLogBegin(locationOption.getLocationTraceLogger(), "core_locate_duration");
        }
    }

    public SystemBaseLocationImpl(Context context) {
        super(context);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SystemBaseLocationImpl_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mManager = (LocationManager) context.getSystemService("location");
    }

    public void removeListener(LocationListener locationListener) {
        if (locationListener != null) {
            try {
                this.mManager.removeUpdates(locationListener);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.se.SystemBaseLocationImpl", "remlis", "java/lang/Exception", ProfileManager.VERSION);
                Logger.e("SystemBaseLocationImpl:android stop location error", e);
                return;
            }
        }
        Logger.d("SystemBaseLocationImpl:Android stopLocation");
    }

    public BDLocation geocode(BDPoint bDPoint) {
        BDLocation bDLocation = new BDLocation(bDPoint.getProvider(), getLocateName());
        bDLocation.setLatitude(bDPoint.getLatitude());
        bDLocation.setLongitude(bDPoint.getLongitude());
        try {
            return LocationUtil.geocode(this.mContext, bDLocation);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.se.SystemBaseLocationImpl", "geocode", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("SystemBaseLocationImpl:geocode error", e);
            return null;
        }
    }

    public BDLocation transform(Location location, int i) {
        if (location != null) {
            BDLocation bDLocation = new BDLocation(location, getLocateName());
            bDLocation.setLocationType(i);
            bDLocation.setLocationMs(System.currentTimeMillis());
            return bDLocation;
        }
        return null;
    }

    public static Location getLastKnownLocation(LocationManager locationManager, String str, LocationOption locationOption) {
        if (locationManager == null || TextUtils.isEmpty(str) || !PermissionManager.hasAnyPermission("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION")) {
            return null;
        }
        return BDLocationExtrasService.getBPEAManager().getLastKnownLocation(locationManager, str, locationOption.getBpeaCert());
    }

    private void singleLocation(LocationOption locationOption, Looper looper, BDLocationCallback bDLocationCallback) {
        SystemLocationListener systemLocationListener = new SystemLocationListener(locationOption, bDLocationCallback);
        int mode = locationOption.getMode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SystemBaseLocationImpl singleLocation mode:");
        sb.append(mode);
        Logger.d(StringBuilderCache.release(sb));
        if (mode == 0) {
            if (PermissionManager.hasAnyPermission("android.permission.ACCESS_COARSE_LOCATION")) {
                BDLocationExtrasService.getBPEAManager().requestSingleUpdate(this.mManager, "network", systemLocationListener, looper, locationOption.getBpeaCert());
            }
        } else if (mode == 1) {
            if (!PermissionManager.hasAnyPermission("android.permission.ACCESS_FINE_LOCATION")) {
                return;
            }
            BDLocationExtrasService.getBPEAManager().requestSingleUpdate(this.mManager, "gps", systemLocationListener, looper, locationOption.getBpeaCert());
        } else {
            if (PermissionManager.hasAnyPermission("android.permission.ACCESS_COARSE_LOCATION")) {
                BDLocationExtrasService.getBPEAManager().requestSingleUpdate(this.mManager, "network", systemLocationListener, looper, locationOption.getBpeaCert());
            }
            if (!PermissionManager.hasAnyPermission("android.permission.ACCESS_FINE_LOCATION")) {
                return;
            }
            BDLocationExtrasService.getBPEAManager().requestSingleUpdate(this.mManager, "gps", systemLocationListener, looper, locationOption.getBpeaCert());
        }
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00a6: INVOKE 
      (r6v0 ?? I:com.bytedance.bdlocation.service.SystemBaseLocationImpl)
      (r7v0 ?? I:android.location.LocationListener)
      (r8v0 ?? I:java.lang.String)
      (r9v0 ?? I:java.lang.String)
      (r10v0 ?? I:com.bytedance.bdlocation.callback.BDLocationCallback)
      (r11v0 ?? I:long)
      (r13 I:com.bytedance.bdlocation.client.LocationOption)
     VIRTUAL call: com.bytedance.bdlocation.service.SystemBaseLocationImpl.onError(android.location.LocationListener, java.lang.String, java.lang.String, com.bytedance.bdlocation.callback.BDLocationCallback, long, com.bytedance.bdlocation.client.LocationOption):void A[MD:(android.location.LocationListener, java.lang.String, java.lang.String, com.bytedance.bdlocation.callback.BDLocationCallback, long, com.bytedance.bdlocation.client.LocationOption):void (m)] (LINE:50725030), block:B:27:0x008f */
    @Override // com.bytedance.bdlocation.api.ILocate
    public void startLocation(BDLocationCallback bDLocationCallback, LocationOption locationOption, Looper looper) throws JSONException {
        LocationOption locationOptionOnError;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!LocationUtil.isLocationEnabled()) {
            bDLocationCallback.onError(new BDLocationException("定位服务没有开启，请在设置中打开定位服务开关", getLocateName(), "86"));
            return;
        }
        if (LocationUtil.checkBackground()) {
            return;
        }
        try {
            Location lastKnownLocation = getLastKnownLocation(this.mManager, "gps", locationOption);
            Location lastKnownLocation2 = getLastKnownLocation(this.mManager, "network", locationOption);
            if (lastKnownLocation2 != null && LocationUtil.checkCacheTime(lastKnownLocation2.getTime(), locationOption.getMaxCacheTime()) && !LocationUtil.isEmpty(lastKnownLocation2)) {
                geocodeAndCallback(transform(lastKnownLocation2, 4), locationOption, bDLocationCallback, jElapsedRealtime);
                return;
            }
            if (lastKnownLocation != null && LocationUtil.checkCacheTime(lastKnownLocation.getTime(), locationOption.getMaxCacheTime()) && !LocationUtil.isEmpty(lastKnownLocation)) {
                geocodeAndCallback(transform(lastKnownLocation, 1), locationOption, bDLocationCallback, jElapsedRealtime);
                return;
            }
            singleLocation(locationOption, looper, bDLocationCallback);
            onLocateStart(getLocateName());
            Logger.d("SystemBaseLocationImpl:Android startLocation");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.se.SystemBaseLocationImpl", "stloc1", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i("start location error");
            onError(null, e.getMessage(), "24", bDLocationCallback, jElapsedRealtime, locationOptionOnError);
        }
    }

    public void geocodeAndCallback(BDLocation bDLocation, LocationOption locationOption, BDLocationCallback bDLocationCallback, long j) throws JSONException {
        BDLocation bDLocationGeocode;
        if (bDLocation == null) {
            onError(null, "location is null", "24", bDLocationCallback, j, locationOption);
        }
        if (LocationUtil.isNeedAddress(locationOption) && (bDLocationGeocode = geocode(new BDPoint(bDLocation.getLatitude(), bDLocation.getLongitude(), bDLocation.getProvider()))) != null) {
            bDLocation = LocationUtil.composeGeocodeLocation(bDLocation, bDLocationGeocode);
        }
        bDLocationCallback.onLocationChanged(bDLocation);
    }

    public void onError(LocationListener locationListener, String str, String str2, BDLocationCallback bDLocationCallback, long j, LocationOption locationOption) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SystemBaseLocationImpl location errorCode:");
        sb.append(str2);
        sb.append("--message:");
        sb.append(str);
        Logger.e(StringBuilderCache.release(sb));
        LocationMonitor.doDesiredLocationDuration(getLocateName(), SystemClock.elapsedRealtime() - j, str2, str, null, locationOption.isChineseRegion(), 0);
        removeListener(locationListener);
        if (bDLocationCallback != null) {
            bDLocationCallback.onError(new BDLocationException(str, "Android", str2));
        }
    }
}
