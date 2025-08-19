package com.bytedance.bdlocation.scan.gps;

import android.content.Context;
import android.location.GnssStatus;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.api.IBPEALocal;
import com.bytedance.bdlocation.api.ILocate;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationExtraDataTraceLogger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.thread.ThreadLooperManager;
import com.bytedance.bdlocation.trace.StackTraceRecorder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class GpsInfoManager {
    public int collectLocateNum;
    public boolean enableCollectAMapLocation;
    public boolean enableCollectGPSLocation;
    public boolean enableCollectNetworkLocation;
    public volatile boolean enableGPSContinuousOverSingleLocate;
    public IBPEALocal mBPEAManager;
    public GpsCollectCallback mCallback;
    public Context mContext;
    public ContinuousGPSLocationInfoListener mContinuousGpsLocationListener;
    public LocationExtraDataTraceLogger mExtraDataTraceLogger;
    public GnssStatusCallback mGnssStatusCallback;
    public LocationInfoListener mGpsLocationListener;
    public GpsStatusListener mGpsStatusListener;
    public Handler mHandler;
    public volatile boolean mIsCollectGpsFinishedForSteal;
    public volatile boolean mIsGpsStatusReady;
    public volatile boolean mIsLocationInfoReady;
    public AtomicInteger mLocateNum;
    public LocationManager mLocationManager;
    public LocationInfoListener mNetworkLocationListener;
    public LocationOption mOption;
    public volatile BDScanLocationInfo mScanLocationInfo;
    public TimeOutTask mTimeOutTask;
    public volatile long mStartCollectClock = -1;
    public final AtomicBoolean hasMonitorGpsCollect = new AtomicBoolean(false);

    public BDScanLocationInfo getScanLocationInfo() {
        return this.mScanLocationInfo;
    }

    public boolean isCollectGpsFinishedForSteal() {
        return this.mIsCollectGpsFinishedForSteal;
    }

    public class GnssStatusCallback extends GnssStatus.Callback {
        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            super.onStarted();
            Logger.i("GnssStatusCallback: onStarted");
            GpsInfoManager.this.mScanLocationInfo.cleanGnssInfo();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            super.onStopped();
            Logger.i("GnssStatusCallback: onStopped");
            GpsInfoManager.this.unregisterGnssCallback();
            GpsInfoManager.this.mIsGpsStatusReady = true;
            GpsInfoManager.this.callbackAndRemoveTimeOutTask();
        }

        public GnssStatusCallback() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            if (GpsInfoManager.this.mScanLocationInfo != null && gnssStatus != null) {
                int satelliteCount = gnssStatus.getSatelliteCount();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < satelliteCount; i++) {
                    arrayList.add(Float.valueOf(gnssStatus.getCn0DbHz(i)));
                }
                BDGnssInfo bDGnssInfo = new BDGnssInfo();
                bDGnssInfo.satelliteNum = satelliteCount;
                bDGnssInfo.snr = arrayList;
                bDGnssInfo.timestamp = System.currentTimeMillis();
                bDGnssInfo.callbackClock = SystemClock.elapsedRealtime();
                GpsInfoManager.this.mScanLocationInfo.addGnssInfo(bDGnssInfo);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GnssStatusCallback: onSatelliteStatusChanged, maxSatelliteCount:");
                sb.append(satelliteCount);
                Logger.i(StringBuilderCache.release(sb));
                return;
            }
            Logger.i("GpsStatusListener: mScanLocationInfo | gnssStatus is null");
        }
    }

    public void markGpsFinishForSteal() {
        synchronized (this) {
            this.mIsCollectGpsFinishedForSteal = true;
            notifyAll();
        }
    }

    public void stopGpsCollect() {
        Logger.i("GpsInfoManager: stopGpsCollect");
        removeLocationListener();
        unregisterGnssCallback();
    }

    public String getContinuousGpsConfigCategory() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(BDLocationConfig.getCollectContinuousGPSInterval());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(BDLocationConfig.getCollectContinuousGPSDuration());
        return StringBuilderCache.release(sb);
    }

    public class ContinuousGPSLocationInfoListener implements LocationListener {
        public AsyncContext _async_context;
        public final AtomicBoolean hasReportStealLocation;

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            Object[] objArr = {location};
            if (!(HeliosOptimize.shouldSkip(100038, this, objArr) | HeliosOptimize.shouldSkip(100038, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/Location;)V");
                extraInfo.setHashTokenValue(1071284625);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100038, "com/bytedance/bdlocation/scan/gps/GpsInfoManager$ContinuousGPSLocationInfoListener", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_bdlocation_scan_gps_GpsInfoManager$ContinuousGPSLocationInfoListener_fork_by_transmit_onLocationChanged(location);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        private void reportLocateFinish() throws JSONException {
            if (GpsInfoManager.this.mScanLocationInfo.getGpsInfo().isEmpty()) {
                Logger.i("ContinuousGPSLocationInfoListener: onLocationChanged location is null");
                LocationMonitor.locationExtraDataTracePutCategoryData(GpsInfoManager.this.mExtraDataTraceLogger, "gps_or_network_location_is_null", Boolean.TRUE);
            } else {
                GpsInfoManager.this.gpsCollectMonitor();
            }
            GpsInfoManager.this.executeLocationChangedFinish();
        }

        public ContinuousGPSLocationInfoListener() {
            this.hasReportStealLocation = new AtomicBoolean(false);
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ContinuousGPSLocationInfoListener: onProviderDisabled, provider:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ContinuousGPSLocationInfoListener: onProviderEnabled, provider:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
        }

        public void com_bytedance_bdlocation_scan_gps_GpsInfoManager$ContinuousGPSLocationInfoListener_fork_by_transmit_onLocationChanged(Location location) throws JSONException {
            if (location == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ContinuousGPSLocationInfoListener: receive new location input, provider:");
            sb.append(location.getProvider());
            Logger.i(StringBuilderCache.release(sb));
            GpsInfoManager.this.recordGpsInfo(location);
            List<Long> gpsInfoReportClocks = GpsInfoManager.this.mScanLocationInfo.getGpsInfoReportClocks();
            if (gpsInfoReportClocks.size() >= 2 && gpsInfoReportClocks.get(gpsInfoReportClocks.size() - 1).longValue() - gpsInfoReportClocks.get(0).longValue() >= BDLocationConfig.getCollectContinuousGPSDuration()) {
                Logger.i("ContinuousGPSLocationInfoListener: collect enough gps, report finish.");
                reportLocateFinish();
            } else {
                Logger.i("ContinuousGPSLocationInfoListener: still need wait, but can steal.");
                if (!this.hasReportStealLocation.compareAndSet(false, true)) {
                    return;
                }
                GpsInfoManager.this.markGpsFinishForSteal();
            }
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ContinuousGPSLocationInfoListener: onStatusChanged, provider:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
        }
    }

    public class TimeOutTask implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            Logger.i("GpsInfoManager: collect timeout");
            GpsInfoManager.this.stopGpsCollect();
            if (GpsInfoManager.this.enableGPSContinuousOverSingleLocate && GpsInfoManager.this.mScanLocationInfo != null && !GpsInfoManager.this.mScanLocationInfo.getGpsInfo().isEmpty()) {
                GpsInfoManager.this.gpsCollectMonitor();
            }
            GpsInfoManager.this.callbackGpsInfo();
            GpsInfoManager.this.markGpsFinishForSteal();
        }

        public TimeOutTask() {
        }
    }

    public synchronized void callbackAndRemoveTimeOutTask() {
        TimeOutTask timeOutTask;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GpsInfoManager: mIsLocationInfoReady:");
        sb.append(this.mIsLocationInfoReady);
        sb.append(", mIsGpsStatusReady:");
        sb.append(this.mIsGpsStatusReady);
        Logger.i(StringBuilderCache.release(sb));
        if (this.mIsLocationInfoReady && this.mIsGpsStatusReady) {
            Logger.i("GpsInfoManager: callbackAndRemoveTimeOutTask");
            Handler handler = this.mHandler;
            if (handler != null && (timeOutTask = this.mTimeOutTask) != null) {
                QmiHandler.removeCallbacks2(handler, timeOutTask);
            }
            callbackGpsInfo();
        }
    }

    public void executeLocationChangedFinish() {
        int iIncrementAndGet = this.mLocateNum.incrementAndGet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeLocationChangedFinish num:");
        sb.append(iIncrementAndGet);
        Logger.i(StringBuilderCache.release(sb));
        if (iIncrementAndGet == this.collectLocateNum) {
            removeLocationListener();
            this.mIsLocationInfoReady = true;
            callbackAndRemoveTimeOutTask();
        }
    }

    public GpsInfoManager() throws JSONException {
        Context context = BDLocationConfig.getContext();
        this.mContext = context;
        if (context == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mContext is null");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.i(StringBuilderCache.release(sb));
            LocationMonitor.uploadAllStackTraces("GpsInfoManager", LocationUtil.getStackTrace());
            LocationMonitor.uploadAllStackTraces("ColdBootManager", StackTraceRecorder.getColdBootStackTrace());
            return;
        }
        this.mLocationManager = (LocationManager) context.getSystemService("location");
        TransmitHandler transmitHandler = new TransmitHandler(ThreadLooperManager.getLocationWorker());
        QmiHandler.setName2(transmitHandler, "GpsInfoManager_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mBPEAManager = BDLocationExtrasService.getBPEAManager();
    }

    private void collectAMapLocation() {
        ILocate locate;
        if (!this.enableCollectAMapLocation) {
            return;
        }
        Logger.i("GpsInfoManager: requestSingleUpdate aMap");
        if (BDLocationConfig.isAMapGPSCollectAlwaysUseNewAMapClient()) {
            locate = BDLocationExtrasService.getNewAMapLocate();
        } else {
            locate = BDLocationExtrasService.getLocate(this.mContext, 1);
        }
        if (locate != null) {
            LocationOption locationOption = new LocationOption();
            locationOption.setMode(2);
            locationOption.setMaxCacheTime(0L);
            locationOption.setOnceLocation(true);
            locationOption.setLocationTimeOutMs(30000L);
            locate.startLocation(new LocationInfoListener("AMap"), locationOption, this.mHandler.getLooper());
            Logger.i("GpsInfoManager: startLocation aMap");
            LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "request_amap_location", Boolean.TRUE);
        }
    }

    private void removeLocationListener() {
        try {
            this.mStartCollectClock = -1L;
            LocationManager locationManager = this.mLocationManager;
            if (locationManager != null) {
                LocationInfoListener locationInfoListener = this.mGpsLocationListener;
                if (locationInfoListener != null) {
                    locationManager.removeUpdates(locationInfoListener);
                    this.mGpsLocationListener = null;
                }
                ContinuousGPSLocationInfoListener continuousGPSLocationInfoListener = this.mContinuousGpsLocationListener;
                if (continuousGPSLocationInfoListener != null) {
                    this.mLocationManager.removeUpdates(continuousGPSLocationInfoListener);
                    this.mContinuousGpsLocationListener = null;
                }
                LocationInfoListener locationInfoListener2 = this.mNetworkLocationListener;
                if (locationInfoListener2 != null) {
                    this.mLocationManager.removeUpdates(locationInfoListener2);
                    this.mNetworkLocationListener = null;
                }
                Logger.i("GpsInfoManager: removeLocationListener");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.gps.GpsInfoManager", "removeLocationListener", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("GpsInfoManager: removeLocationListener error:" + e);
        }
    }

    public synchronized void callbackGpsInfo() {
        if (this.mCallback != null) {
            if (this.mScanLocationInfo.getAMapLocation() == null && this.mScanLocationInfo.getSysLocation() == null && this.mScanLocationInfo.getGpsInfo().isEmpty()) {
                Logger.i("LocationInfoListener: callbackGpsInfo mScanLocationInfo is null");
                this.mCallback.onFail(2);
                return;
            } else {
                Logger.i("LocationInfoListener: callbackGpsInfo success");
                this.mCallback.onSuccess(this.mScanLocationInfo);
            }
        }
        this.mIsLocationInfoReady = false;
        this.mIsGpsStatusReady = false;
    }

    public void unregisterGnssCallback() {
        try {
            if (this.mLocationManager != null) {
                Logger.i("GpsInfoManager: unregisterGnssCallback");
                if (Build.VERSION.SDK_INT >= 24) {
                    GnssStatusCallback gnssStatusCallback = this.mGnssStatusCallback;
                    if (gnssStatusCallback != null) {
                        this.mLocationManager.unregisterGnssStatusCallback(gnssStatusCallback);
                        this.mGnssStatusCallback = null;
                        return;
                    }
                    return;
                }
                GpsStatusListener gpsStatusListener = this.mGpsStatusListener;
                if (gpsStatusListener != null) {
                    this.mLocationManager.removeGpsStatusListener(gpsStatusListener);
                    this.mGpsStatusListener = null;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.gps.GpsInfoManager", "unregisterGnssCallback", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("GpsInfoManager: unregisterGnssCallback error:" + e);
        }
    }

    public void gpsCollectMonitor() throws JSONException {
        long jLongValue;
        if (!this.hasMonitorGpsCollect.compareAndSet(false, true)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mStartCollectClock:");
        sb.append(this.mStartCollectClock);
        Logger.i(StringBuilderCache.release(sb));
        if (this.mScanLocationInfo == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mStartCollectClock;
        List<Long> gpsInfoReportClocks = this.mScanLocationInfo.getGpsInfoReportClocks();
        List<BDGpsInfo> gpsInfo = this.mScanLocationInfo.getGpsInfo();
        if (gpsInfo.isEmpty()) {
            return;
        }
        if (!gpsInfoReportClocks.isEmpty()) {
            jLongValue = gpsInfoReportClocks.get(0).longValue() - this.mStartCollectClock;
        } else {
            jLongValue = jElapsedRealtime;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<BDGpsInfo> it = gpsInfo.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(it.next().accuracy));
        }
        Iterator<Long> it2 = gpsInfoReportClocks.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(it2.next().longValue() - this.mStartCollectClock));
        }
        LocationMonitor.gpsCollectMonitor(jLongValue, gpsInfo.get(0).provider, this.mScanLocationInfo.isContinuousGps(), getContinuousGpsConfigCategory(), jElapsedRealtime, this.mScanLocationInfo.getGpsInfo().size(), arrayList, arrayList2);
    }

    public class GpsStatusListener implements GpsStatus.Listener {
        public static GpsStatus com_bytedance_bdlocation_scan_gps_GpsInfoManager$GpsStatusListener_1811880055_android_location_LocationManager_getGpsStatus(LocationManager locationManager, GpsStatus gpsStatus) {
            if (HeliosOptimize.shouldSkip(100040, locationManager)) {
                return locationManager.getGpsStatus(gpsStatus);
            }
            Object[] objArr = {gpsStatus};
            if (HeliosOptimize.shouldSkip(100040, locationManager, objArr)) {
                return locationManager.getGpsStatus(gpsStatus);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/GpsStatus;)Landroid/location/GpsStatus;");
            extraInfo.setHashTokenValue(1811880055);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100040, "android/location/LocationManager", "getGpsStatus", locationManager, objArr, "android.location.GpsStatus", extraInfo);
            return resultPreInvoke.isIntercept() ? (GpsStatus) resultPreInvoke.getReturnValue() : locationManager.getGpsStatus(gpsStatus);
        }

        public GpsStatusListener() {
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i) {
            Logger.i("GpsStatusListener: onGpsStatusChanged");
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            GpsInfoManager gpsInfoManager = GpsInfoManager.this;
                            if (gpsInfoManager.mLocationManager == null) {
                                Logger.i("GpsStatusListener: location manager is null");
                                return;
                            }
                            if (gpsInfoManager.mScanLocationInfo == null) {
                                Logger.i("GpsStatusListener: mScanLocationInfo is null");
                                return;
                            }
                            GpsStatus gpsStatusCom_bytedance_bdlocation_scan_gps_GpsInfoManager$GpsStatusListener_1811880055_android_location_LocationManager_getGpsStatus = com_bytedance_bdlocation_scan_gps_GpsInfoManager$GpsStatusListener_1811880055_android_location_LocationManager_getGpsStatus(GpsInfoManager.this.mLocationManager, null);
                            if (gpsStatusCom_bytedance_bdlocation_scan_gps_GpsInfoManager$GpsStatusListener_1811880055_android_location_LocationManager_getGpsStatus == null) {
                                Logger.i("GpsStatusListener: gpsStatus is null");
                                return;
                            }
                            int maxSatellites = gpsStatusCom_bytedance_bdlocation_scan_gps_GpsInfoManager$GpsStatusListener_1811880055_android_location_LocationManager_getGpsStatus.getMaxSatellites();
                            ArrayList arrayList = new ArrayList();
                            Iterator<GpsSatellite> it = gpsStatusCom_bytedance_bdlocation_scan_gps_GpsInfoManager$GpsStatusListener_1811880055_android_location_LocationManager_getGpsStatus.getSatellites().iterator();
                            int i2 = 0;
                            while (it.hasNext() && i2 < maxSatellites) {
                                arrayList.add(Float.valueOf(it.next().getSnr()));
                                i2++;
                            }
                            BDGnssInfo bDGnssInfo = new BDGnssInfo();
                            bDGnssInfo.satelliteNum = maxSatellites;
                            bDGnssInfo.snr = arrayList;
                            bDGnssInfo.timestamp = System.currentTimeMillis();
                            bDGnssInfo.callbackClock = SystemClock.elapsedRealtime();
                            GpsInfoManager.this.mScanLocationInfo.addGnssInfo(bDGnssInfo);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GpsStatusListener: onGpsStatusChanged GPS_EVENT_SATELLITE_STATUS, satellite count:");
                            sb.append(i2);
                            Logger.i(StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    Logger.i("GpsStatusListener: onGpsStatusChanged receive GPS_EVENT_FIRST_FIX");
                    GpsInfoManager.this.mScanLocationInfo.cleanGnssInfo();
                    return;
                }
                Logger.i("GpsStatusListener: onGpsStatusChanged receive GPS_EVENT_STOPPED");
                GpsInfoManager.this.unregisterGnssCallback();
                GpsInfoManager.this.mIsGpsStatusReady = true;
                GpsInfoManager.this.callbackAndRemoveTimeOutTask();
                return;
            }
            Logger.i("GpsStatusListener: onGpsStatusChanged receive GPS_EVENT_STARTED");
        }
    }

    public void updateAMapLocation(BDLocation bDLocation) {
        if (bDLocation != null && this.mScanLocationInfo != null) {
            this.mScanLocationInfo.setAMapLocation(bDLocation);
        }
    }

    public class LocationInfoListener implements LocationListener, BDLocationCallback {
        public AsyncContext _async_context;
        public final String intentProvider;

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            Object[] objArr = {location};
            if (!(HeliosOptimize.shouldSkip(100038, this, objArr) | HeliosOptimize.shouldSkip(100038, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/Location;)V");
                extraInfo.setHashTokenValue(-1973624366);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100038, "com/bytedance/bdlocation/scan/gps/GpsInfoManager$LocationInfoListener", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_bdlocation_scan_gps_GpsInfoManager$LocationInfoListener_fork_by_transmit_onLocationChanged(location);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // com.bytedance.bdlocation.callback.BDLocationCallback
        public void onLocationChanged(BDLocation bDLocation) {
            Object[] objArr = {bDLocation};
            if (!(HeliosOptimize.shouldSkip(100038, this, objArr) | HeliosOptimize.shouldSkip(100038, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/bdlocation/BDLocation;)V");
                extraInfo.setHashTokenValue(-1134959068);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100038, "com/bytedance/bdlocation/scan/gps/GpsInfoManager$LocationInfoListener", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_bdlocation_scan_gps_GpsInfoManager$LocationInfoListener_fork_by_transmit_onLocationChanged(bDLocation);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocationInfoListener: onProviderDisabled, provider:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocationInfoListener: onProviderEnabled, provider:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
        }

        public void com_bytedance_bdlocation_scan_gps_GpsInfoManager$LocationInfoListener_fork_by_transmit_onLocationChanged(BDLocation bDLocation) {
            if (bDLocation == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocationInfoListener: amap onLocationChanged provider:");
            sb.append(bDLocation.getProvider());
            Logger.i(StringBuilderCache.release(sb));
            LocationMonitor.locationExtraDataTracePutCategoryData(GpsInfoManager.this.mExtraDataTraceLogger, "amap_location_changed", Boolean.TRUE);
            GpsInfoManager.this.updateAMapLocation(bDLocation);
            GpsInfoManager.this.executeLocationChangedFinish();
        }

        @Override // com.bytedance.bdlocation.callback.BDLocationCallback
        public void onError(BDLocationException bDLocationException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocationInfoListener: amap onError:");
            sb.append(bDLocationException.getDetailMessage());
            Logger.i(StringBuilderCache.release(sb));
            LocationMonitor.locationExtraDataTracePutCategoryData(GpsInfoManager.this.mExtraDataTraceLogger, "amap_location_error", Boolean.TRUE);
            GpsInfoManager.this.executeLocationChangedFinish();
        }

        public void com_bytedance_bdlocation_scan_gps_GpsInfoManager$LocationInfoListener_fork_by_transmit_onLocationChanged(Location location) throws JSONException {
            if (location == null) {
                Logger.i("GpsInfoManager: onLocationChanged location is null");
                LocationMonitor.locationExtraDataTracePutCategoryData(GpsInfoManager.this.mExtraDataTraceLogger, "gps_or_network_location_is_null", Boolean.TRUE);
                GpsInfoManager.this.executeLocationChangedFinish();
                if ("gps".equals(this.intentProvider)) {
                    GpsInfoManager.this.markGpsFinishForSteal();
                    return;
                }
                return;
            }
            String provider = location.getProvider();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocationInfoListener: onLocationChanged provider:");
            sb.append(provider);
            Logger.i(StringBuilderCache.release(sb));
            if ("gps".equals(provider)) {
                LocationMonitor.locationExtraDataTracePutCategoryData(GpsInfoManager.this.mExtraDataTraceLogger, "gps_location_changed", Boolean.TRUE);
                GpsInfoManager.this.updateSingleGpsLocation(location);
            } else {
                LocationMonitor.locationExtraDataTracePutCategoryData(GpsInfoManager.this.mExtraDataTraceLogger, "network_location_changed", Boolean.TRUE);
                GpsInfoManager.this.updateNetworkLocation(location);
            }
            GpsInfoManager.this.executeLocationChangedFinish();
            if ("gps".equals(this.intentProvider)) {
                GpsInfoManager.this.markGpsFinishForSteal();
            }
        }

        public LocationInfoListener(String str) {
            this.intentProvider = str;
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocationInfoListener: onStatusChanged, provider:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
        }
    }

    private boolean checkEnableContinuousGps(LocationOption locationOption) {
        if (!BDLocationConfig.enableCollectContinuousGPSLocation()) {
            return false;
        }
        String collectContinuousTokenBlacklist = BDLocationConfig.getCollectContinuousTokenBlacklist();
        if (collectContinuousTokenBlacklist != null && collectContinuousTokenBlacklist.contains(locationOption.getUploadSource())) {
            return false;
        }
        return true;
    }

    private boolean transformGCJ_02(Location location) {
        boolean zConvertLocationToGCJ_O2 = LocationUtil.convertLocationToGCJ_O2(location, "wgs84");
        if (!zConvertLocationToGCJ_O2) {
            Logger.i("GpsInfoManager: convertLocationToGCJ_O2 error");
            LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "convert_location_to_gcj02_success", Boolean.FALSE);
        }
        return zConvertLocationToGCJ_O2;
    }

    public void updateSingleGpsLocation(Location location) throws JSONException {
        this.mScanLocationInfo.cleanGpsInfo();
        this.mScanLocationInfo.cleanGpsLocation();
        if (recordGpsInfo(location) != null) {
            gpsCollectMonitor();
        }
    }

    public BDGpsInfo recordGpsInfo(Location location) {
        if (location == null) {
            Logger.i("GpsInfoManager: updateGPSInfo location is null");
            return null;
        }
        if (!transformGCJ_02(location)) {
            return null;
        }
        BDGpsInfo bDGpsInfoTransformGpsInfo = transformGpsInfo(location);
        this.mScanLocationInfo.addGpsInfo(bDGpsInfoTransformGpsInfo);
        this.mScanLocationInfo.addGpsLocation(new BDLocation(location, "Android"));
        return bDGpsInfoTransformGpsInfo;
    }

    public void updateNetworkLocation(Location location) {
        if (location != null && this.mScanLocationInfo != null) {
            BDLocation bDLocation = new BDLocation(location, "Android");
            bDLocation.setLocationType(4);
            bDLocation.setLocationMs(System.currentTimeMillis());
            LocationUtil.convertLocation(bDLocation);
            this.mScanLocationInfo.setSysLocation(bDLocation);
        }
    }

    private void registerGnssCallback(Object obj) {
        try {
            if (PermissionManager.hasAnyPermission("android.permission.ACCESS_FINE_LOCATION") && this.mLocationManager != null) {
                Logger.i("GpsInfoManager: registerGnssCallback");
                if (Build.VERSION.SDK_INT >= 24) {
                    if (this.mGnssStatusCallback == null) {
                        this.mGnssStatusCallback = new GnssStatusCallback();
                    }
                    this.mBPEAManager.registerGnssStatusCallback(this.mLocationManager, this.mGnssStatusCallback, obj);
                } else {
                    if (this.mGpsStatusListener == null) {
                        this.mGpsStatusListener = new GpsStatusListener();
                    }
                    this.mBPEAManager.addGpsStatusListener(this.mLocationManager, this.mGpsStatusListener, obj);
                }
                LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "register_gnss", Boolean.TRUE);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.gps.GpsInfoManager", "registerGnssCallback", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GpsInfoManager: registerGnssCallback error:");
            sb.append(e);
            Logger.e(StringBuilderCache.release(sb));
        }
    }

    private void setLocationCollectConditions(LocationOption locationOption) {
        boolean zHasLocationPermissions;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GpsInfoManager: setLocationCollectConditions enableCollectAMapLocationInBatterySavingMode:");
        sb.append(BDLocationConfig.enableCollectAMapLocationInBatterySavingMode());
        sb.append("--locateMode:");
        sb.append(this.mOption.getMode());
        Logger.i(StringBuilderCache.release(sb));
        boolean zHasAnyPermission = PermissionManager.hasAnyPermission("android.permission.ACCESS_FINE_LOCATION");
        if (BDLocationConfig.enableUseCoarseLocation()) {
            zHasLocationPermissions = PermissionManager.hasLocationPermissions(this.mContext);
        } else {
            zHasLocationPermissions = zHasAnyPermission;
        }
        if ((BDLocationConfig.getCollectGpsType() == 2 || BDLocationConfig.getCollectGpsType() == 0) && !BDLocationConfig.getDisableCollectAMapLocationSource().contains(locationOption.getUploadSource()) && ((BDLocationConfig.enableCollectAMapLocationInBatterySavingMode() || this.mOption.getMode() != 0) && zHasLocationPermissions)) {
            Logger.i("enable collect amap location");
            this.enableCollectAMapLocation = true;
            this.collectLocateNum++;
        }
        if ((BDLocationConfig.getCollectGpsType() == 1 || BDLocationConfig.getCollectGpsType() == 0) && ((BDLocationConfig.enableCollectNetworkLocationInBatterySavingMode() || this.mOption.getMode() != 0) && zHasLocationPermissions)) {
            Logger.i("enable collect network location");
            this.enableCollectNetworkLocation = true;
            this.collectLocateNum++;
        }
        if ((BDLocationConfig.enableCollectGPSLocationInBatterySavingMode() || this.mOption.getMode() != 0) && zHasAnyPermission) {
            Logger.i("enable collect gps location");
            this.enableCollectGPSLocation = true;
            this.collectLocateNum++;
        }
    }

    private BDGpsInfo transformGpsInfo(Location location) {
        BDGpsInfo bDGpsInfo = new BDGpsInfo();
        bDGpsInfo.altitude = location.getAltitude();
        bDGpsInfo.accuracy = location.getAccuracy();
        bDGpsInfo.latitude = location.getLatitude();
        bDGpsInfo.longitude = location.getLongitude();
        bDGpsInfo.coordinateSystem = "gcj02";
        bDGpsInfo.provider = location.getProvider();
        Bundle extras = location.getExtras();
        if (extras != null && extras.getBoolean("QUICKGPS", false)) {
            Logger.i("GpsInfoManager: updateGPSInfo and provider is network");
            LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "quick_gps", Boolean.TRUE);
            bDGpsInfo.provider = "network";
        }
        bDGpsInfo.speed = location.getSpeed();
        bDGpsInfo.orientation = location.getBearing();
        bDGpsInfo.timestamp = System.currentTimeMillis();
        bDGpsInfo.callbackClock = SystemClock.elapsedRealtime();
        bDGpsInfo.realTimestamp = location.getTime();
        int i = Build.VERSION.SDK_INT;
        bDGpsInfo.elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
        if (i >= 29) {
            bDGpsInfo.elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
            bDGpsInfo.verticalAccuracyMeters = location.getVerticalAccuracyMeters();
        } else {
            if (i >= 26) {
            }
            if (location.getExtras() != null && !location.getExtras().isEmpty()) {
                bDGpsInfo.sysExtras = location.getExtras().toString();
            }
            return bDGpsInfo;
        }
        bDGpsInfo.speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
        bDGpsInfo.bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
        if (location.getExtras() != null) {
            bDGpsInfo.sysExtras = location.getExtras().toString();
        }
        return bDGpsInfo;
    }

    private void addLocationListener(Object obj, LocationOption locationOption) {
        try {
            if (this.mLocationManager != null) {
                if (this.mStartCollectClock == -1) {
                    this.mStartCollectClock = SystemClock.elapsedRealtime();
                }
                Logger.i("GpsInfoManager: addLocationListener mStartCollectClock:" + this.mStartCollectClock + "-CollectGpsType:" + BDLocationConfig.getCollectGpsType() + "-DisableCollectAMapLocationSource:" + BDLocationConfig.getDisableCollectAMapLocationSource() + "-UploadSource:" + locationOption.getUploadSource());
                LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "byte_location_libra_param", BDLocationConfig.getByteLocationLibraParam());
                LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "collect_gps_type", Integer.valueOf(BDLocationConfig.getCollectGpsType()));
                LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "disable_collect_amap_location_source", BDLocationConfig.getDisableCollectAMapLocationSource());
                setLocationCollectConditions(locationOption);
                collectGPSLocation(locationOption, obj);
                if ("v2".equals(BDLocationConfig.getByteLocationLibraParam())) {
                    collectNetworkLocation(locationOption, obj);
                    collectAMapLocation();
                    return;
                }
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.gps.GpsInfoManager", "addLocationListener", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("GpsInfoManager: addLocationListener error", e);
            this.mStartCollectClock = -1L;
        }
        markGpsFinishForSteal();
    }

    private void collectNetworkLocation(LocationOption locationOption, Object obj) {
        if (!this.enableCollectNetworkLocation) {
            return;
        }
        if (BDLocationConfig.getByteLocationWhiteList().contains(locationOption.getUploadSource())) {
            if (BDLocationConfig.getColdBootCollectGpsStrategy() == 2) {
                this.mNetworkLocationListener = new LocationInfoListener("network");
                this.mNetworkLocationListener.onLocationChanged(this.mBPEAManager.getLastKnownLocation(this.mLocationManager, "network", obj));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addLocationListener: ColdBootCollectGpsStrategy == ");
                sb.append(BDLocationConfig.getColdBootCollectGpsStrategy());
                sb.append(" getLastKnownLocation NETWORK");
                Logger.i(StringBuilderCache.release(sb));
                LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "request_network_location", Boolean.TRUE);
            }
            if (BDLocationConfig.getColdBootCollectGpsStrategy() == 1 || BDLocationConfig.getColdBootCollectGpsStrategy() == 3 || BDLocationConfig.getColdBootCollectGpsStrategy() == 4) {
                this.mNetworkLocationListener = new LocationInfoListener("network");
                Logger.i("GpsInfoManager: requestSingleUpdate NETWORK_PROVIDER");
                this.mBPEAManager.requestSingleUpdate(this.mLocationManager, "network", this.mNetworkLocationListener, this.mHandler.getLooper(), obj);
                LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "request_network_location", Boolean.TRUE);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addLocationListener: ColdBootCollectGpsStrategy == ");
                sb2.append(BDLocationConfig.getColdBootCollectGpsStrategy());
                sb2.append(" requestSingleUpdate NETWORK");
                Logger.i(StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        this.mNetworkLocationListener = new LocationInfoListener("network");
        Logger.i("GpsInfoManager: requestSingleUpdate NETWORK_PROVIDER");
        this.mBPEAManager.requestSingleUpdate(this.mLocationManager, "network", this.mNetworkLocationListener, this.mHandler.getLooper(), obj);
        LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "request_network_location", Boolean.TRUE);
    }

    private void collectGPSLocation(LocationOption locationOption, Object obj) {
        if (!this.enableCollectGPSLocation) {
            markGpsFinishForSteal();
            return;
        }
        if (BDLocationConfig.getByteLocationWhiteList().contains(locationOption.getUploadSource())) {
            if (BDLocationConfig.getColdBootCollectGpsStrategy() == 1) {
                if (this.enableGPSContinuousOverSingleLocate) {
                    this.mContinuousGpsLocationListener = new ContinuousGPSLocationInfoListener();
                    this.mBPEAManager.requestLocationUpdates(this.mLocationManager, "gps", BDLocationConfig.getCollectContinuousGPSInterval(), 0.0f, this.mContinuousGpsLocationListener, this.mHandler.getLooper(), obj);
                } else {
                    LocationInfoListener locationInfoListener = new LocationInfoListener("gps");
                    this.mGpsLocationListener = locationInfoListener;
                    this.mBPEAManager.requestSingleUpdate(this.mLocationManager, "gps", locationInfoListener, this.mHandler.getLooper(), obj);
                }
                LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "request_gps_location", Boolean.TRUE);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addLocationListener: ColdBootCollectGpsStrategy == ");
                sb.append(BDLocationConfig.getColdBootCollectGpsStrategy());
                sb.append(" requestSingleUpdate GPS");
                Logger.i(StringBuilderCache.release(sb));
            }
            if (BDLocationConfig.getColdBootCollectGpsStrategy() == 2 || BDLocationConfig.getColdBootCollectGpsStrategy() == 3) {
                this.mGpsLocationListener = new LocationInfoListener("gps");
                this.mGpsLocationListener.onLocationChanged(this.mBPEAManager.getLastKnownLocation(this.mLocationManager, "gps", obj));
                LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "request_gps_location", Boolean.TRUE);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addLocationListener: ColdBootCollectGpsStrategy == ");
                sb2.append(BDLocationConfig.getColdBootCollectGpsStrategy());
                sb2.append(" getLastKnownLocation GPS");
                Logger.i(StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (this.enableGPSContinuousOverSingleLocate) {
            this.mContinuousGpsLocationListener = new ContinuousGPSLocationInfoListener();
            this.mBPEAManager.requestLocationUpdates(this.mLocationManager, "gps", BDLocationConfig.getCollectContinuousGPSInterval(), 0.0f, this.mContinuousGpsLocationListener, this.mHandler.getLooper(), obj);
        } else {
            LocationInfoListener locationInfoListener2 = new LocationInfoListener("gps");
            this.mGpsLocationListener = locationInfoListener2;
            this.mBPEAManager.requestSingleUpdate(this.mLocationManager, "gps", locationInfoListener2, this.mHandler.getLooper(), obj);
        }
        LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "request_gps_location", Boolean.TRUE);
    }

    public void startGpsCollect(GpsCollectCallback gpsCollectCallback, LocationOption locationOption) {
        boolean z;
        if (gpsCollectCallback == null) {
            Logger.i("GpsInfoManager: startGpsCollect and callback is null");
            return;
        }
        boolean z2 = true;
        if (locationOption == null) {
            Logger.i("GpsInfoManager: startGpsCollect and option is null");
            gpsCollectCallback.onFail(1);
            return;
        }
        this.mOption = locationOption;
        LocationExtraDataTraceLogger locationExtraDataTraceLogger = locationOption.getLocationExtraDataTraceLogger();
        this.mExtraDataTraceLogger = locationExtraDataTraceLogger;
        LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "is_enable_gps_scan", Boolean.valueOf(BDLocationConfig.isEnableGpsScan()));
        LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "gps_scan_interval", Long.valueOf(BDLocationConfig.getGpsScanInterval()));
        LocationExtraDataTraceLogger locationExtraDataTraceLogger2 = this.mExtraDataTraceLogger;
        if (BDLocationConfig.getGpsScanInterval() > 0) {
            z = true;
        } else {
            z = false;
        }
        LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger2, "has_gps_scan_interval", Boolean.valueOf(z));
        LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "is_downgrade_location", Boolean.valueOf(this.mOption.isDownGradeLocation()));
        LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "is_mock_enable", Boolean.valueOf(BDLocationConfig.isMockEnable()));
        LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "enable_collect_gps_location_in_battery_saving_mode", Boolean.valueOf(BDLocationConfig.enableCollectGPSLocationInBatterySavingMode()));
        LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "enable_network_location_in_battery_saving_mode", Boolean.valueOf(BDLocationConfig.enableCollectNetworkLocationInBatterySavingMode()));
        LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "enable_amap_location_in_battery_saving_mode", Boolean.valueOf(BDLocationConfig.enableCollectAMapLocationInBatterySavingMode()));
        LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "locate_mode", Integer.valueOf(locationOption.getMode()));
        if (BDLocationConfig.isEnableGpsScan() && BDLocationConfig.getGpsScanInterval() > 0) {
            if (this.mOption.isDownGradeLocation()) {
                Logger.i("location-trace-core GpsInfoManager: location is DownGrade Location");
                gpsCollectCallback.onFail(1);
                return;
            }
            if (BDLocationConfig.isMockEnable()) {
                Logger.i("location-trace-core GpsInfoManager: mock location");
                gpsCollectCallback.onFail(1);
                return;
            }
            String strAllowUseLocation = LocationUtil.allowUseLocation(true);
            LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "allow_use_location_code", strAllowUseLocation);
            if (!ProfileManager.VERSION.equals(strAllowUseLocation)) {
                Logger.i("location-trace-core GpsInfoManager: startGpsCollect and location is not allowed");
                gpsCollectCallback.onFail(1);
                return;
            }
            if (BDLocationConfig.getByteLocationWhiteList().contains(locationOption.getUploadSource()) && BDLocationConfig.getColdBootCollectGpsStrategy() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("location-trace-core startGpsCollect: ColdBootCollectGpsStrategy == ");
                sb.append(BDLocationConfig.getColdBootCollectGpsStrategy());
                sb.append(" COLD_BOOT_NOT_COLLECT");
                Logger.i(StringBuilderCache.release(sb));
                gpsCollectCallback.onFail(1);
                return;
            }
            this.mLocateNum = new AtomicInteger(0);
            this.mCallback = gpsCollectCallback;
            this.mIsLocationInfoReady = false;
            this.mIsGpsStatusReady = false;
            this.enableGPSContinuousOverSingleLocate = checkEnableContinuousGps(locationOption);
            LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "use_continuous_gps", Boolean.valueOf(this.enableGPSContinuousOverSingleLocate));
            if (this.enableGPSContinuousOverSingleLocate) {
                LocationMonitor.locationExtraDataTracePutCategoryData(this.mExtraDataTraceLogger, "gps_continuous_conf", getContinuousGpsConfigCategory());
            }
            this.mScanLocationInfo = new BDScanLocationInfo(locationOption.getLocateId(), this.enableGPSContinuousOverSingleLocate);
            Object bpeaCert = locationOption.getBpeaCert();
            registerGnssCallback(bpeaCert);
            addLocationListener(bpeaCert, locationOption);
            if (this.mTimeOutTask == null) {
                this.mTimeOutTask = new TimeOutTask();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("location-trace-core GpsInfoManager: startGpsCollect and handler: ");
            if (this.mHandler == null) {
                z2 = false;
            }
            sb2.append(z2);
            Logger.i(StringBuilderCache.release(sb2));
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.postDelayed(this.mTimeOutTask, BDLocationConfig.getGpsScanInterval());
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("location-trace-core GpsInfoManager: startGpsCollect and gps scan is not enabled, enable: ");
        sb3.append(BDLocationConfig.isEnableGpsScan());
        sb3.append(", scan interval: ");
        sb3.append(BDLocationConfig.getGpsScanInterval());
        Logger.i(StringBuilderCache.release(sb3));
        gpsCollectCallback.onFail(1);
    }
}
