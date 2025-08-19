package com.bytedance.bdlocation.client;

import X.C21761319zM;
import X.C21762019zT;
import X.RunnableC21763919zm;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LBSLightLocationTraceLogger;
import com.bytedance.bdlocation.monitor.LocationTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class BDLocationClient {
    public static String COMMON_UPLOAD_SOURCE = "from_client";
    public Context mContext;
    public LocationOption mOption;

    private long getPollUploadInterval() {
        return C21762019zT.LIZ().LIZIZ();
    }

    public boolean initIfNeed() {
        if (BDLocationConfig.initIfNeed()) {
            return true;
        }
        Logger.i("Must be called after BDLocation initialization!");
        return false;
    }

    public void stopLocation() {
        synchronized (this) {
            Logger.d("BDLocationClient:stopLocation");
            C21761319zM c21761319zMLJII = C21761319zM.LJII();
            c21761319zMLJII.getClass();
            C21761319zM.LJIIL.post(new RunnableC21763919zm(c21761319zMLJII));
        }
    }

    public BDLocation getLocation() throws JSONException, BDLocationException {
        Logger.d("BDLocationClient:getLocation synchronization");
        LocationTraceLogger locationTraceLogger = new LocationTraceLogger();
        locationTraceLogger.begin("total_duration");
        locationTraceLogger.begin("location_rule_check_duration");
        LBSLightLocationTraceLogger lBSLightLocationTraceLogger = new LBSLightLocationTraceLogger();
        lBSLightLocationTraceLogger.begin("total");
        lBSLightLocationTraceLogger.begin("prepare");
        if (!initIfNeed()) {
            Logger.i("BDLocationClient:getLocation not init");
            locationTraceLogger.locationErrorReport(new BDLocationException("Must be called after BDLocation initialization", "bdlocation", "80"));
            return null;
        }
        LocationOption locationOption = this.mOption;
        if (locationOption != null) {
            locationOption.setLocationTraceLogger(locationTraceLogger);
            this.mOption.setLBSLightLocationTraceLogger(lBSLightLocationTraceLogger);
            this.mOption.setOnceLocation(true);
            this.mOption.setBpeaAction("getLocationCert");
            LocationUtil.checkBpeaCertNull("execLocation", this.mOption.getBpeaCert());
            return C21761319zM.LJII().LJFF(new LocationOption(this.mOption));
        }
        Logger.i("BDLocationClient:getLocation option is null");
        BDLocationException bDLocationException = new BDLocationException("getLocation option is null", "unknown", "92");
        locationTraceLogger.locationErrorReport(bDLocationException);
        throw bDLocationException;
    }

    public BDLocationClient(Context context) {
        this.mContext = context;
    }

    private LocationOption getOption(BDLocationClientOption bDLocationClientOption) {
        LocationOption locationOption = new LocationOption();
        locationOption.setLocateType(bDLocationClientOption.getLocateType());
        locationOption.setLocationTimeOutMs(bDLocationClientOption.getLocationTimeOut());
        locationOption.setMaxCacheTime(bDLocationClientOption.getMaxCacheTime());
        locationOption.setUploadSource(bDLocationClientOption.getUploadSource());
        locationOption.setCert(bDLocationClientOption.isCert());
        locationOption.setAccuracyLevel(bDLocationClientOption.getAccuracyLevel());
        locationOption.setInterval(bDLocationClientOption.getInterval());
        locationOption.setHostSwitchThreadDuration(bDLocationClientOption.getHostSwitchThreadDuration());
        locationOption.setTriggerType(bDLocationClientOption.getTriggerType());
        locationOption.setMode(bDLocationClientOption.getLocationMode());
        locationOption.setBpeaCert(bDLocationClientOption.getBpeaCert());
        locationOption.setLatestAdminVersion(bDLocationClientOption.isLatestAdminVersion());
        locationOption.setUpload(bDLocationClientOption.isUpload());
        if (TextUtils.isEmpty(locationOption.getUploadSource())) {
            locationOption.setUploadSource(COMMON_UPLOAD_SOURCE);
        }
        locationOption.setExtra(bDLocationClientOption.getExtra());
        return locationOption;
    }

    public void setClientOption(BDLocationClientOption bDLocationClientOption) {
        if (bDLocationClientOption.getBpeaCert() == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setClientOption bpea cert is null,trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.i(StringBuilderCache.release(sb));
        }
        LocationOption option = getOption(bDLocationClientOption);
        this.mOption = option;
        if (option != null && option.getMaxCacheTime() > 0 && BDLocationConfig.isPollingUpload()) {
            this.mOption.setMaxCacheTime(getPollUploadInterval());
        }
    }

    public void startLocation(BDLocationCallback bDLocationCallback) {
        synchronized (this) {
            Logger.d("BDLocationClient:startLocation");
            if (!initIfNeed()) {
                if (bDLocationCallback != null) {
                    bDLocationCallback.onError(new BDLocationException("Must be called after BDLocation initialization", "bdlocation", "80"));
                }
                return;
            }
            LocationOption locationOption = this.mOption;
            if (locationOption == null && bDLocationCallback != null) {
                bDLocationCallback.onError(new BDLocationException("getLocation option is null", "unknown", "92"));
                return;
            }
            locationOption.setOnceLocation(false);
            this.mOption.setBpeaAction("startLocation");
            try {
                LocationUtil.checkBpeaCertNull("startLocation", this.mOption.getBpeaCert());
                C21761319zM.LJII().LJIIZILJ(bDLocationCallback, new LocationOption(this.mOption));
            } catch (BDLocationException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.cli.BDLocationClient", "stloc1", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
                if (bDLocationCallback != null) {
                    bDLocationCallback.onError(e);
                }
            }
        }
    }

    public void getLocation(BDLocationCallback bDLocationCallback) throws JSONException {
        Logger.d("BDLocationClient:getLocation asynchronous");
        LocationTraceLogger locationTraceLogger = new LocationTraceLogger();
        locationTraceLogger.begin("total_duration");
        locationTraceLogger.begin("location_rule_check_duration");
        LBSLightLocationTraceLogger lBSLightLocationTraceLogger = new LBSLightLocationTraceLogger();
        lBSLightLocationTraceLogger.begin("total");
        lBSLightLocationTraceLogger.begin("prepare");
        lBSLightLocationTraceLogger.begin("sub_prepare");
        if (!initIfNeed()) {
            Logger.i("BDLocationClient:getLocation not init");
            reportNotInitError(locationTraceLogger, bDLocationCallback);
            return;
        }
        LocationOption locationOption = this.mOption;
        if (locationOption == null && bDLocationCallback != null) {
            Logger.i("BDLocationClient:getLocation option is null");
            reportNotInitError(locationTraceLogger, bDLocationCallback);
            return;
        }
        locationOption.setLocationTraceLogger(locationTraceLogger);
        this.mOption.setLBSLightLocationTraceLogger(lBSLightLocationTraceLogger);
        this.mOption.setOnceLocation(true);
        this.mOption.setBpeaAction("getLocation");
        try {
            LocationUtil.checkBpeaCertNull("getLocation", this.mOption.getBpeaCert());
            C21761319zM.LJII().LJIIZILJ(bDLocationCallback, new LocationOption(this.mOption));
        } catch (BDLocationException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.cli.BDLocationClient", "getLocation", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
            if (bDLocationCallback != null) {
                bDLocationCallback.onError(e);
            }
            locationTraceLogger.locationErrorReport(e);
        }
    }

    public void reportNotInitError(LocationTraceLogger locationTraceLogger, BDLocationCallback bDLocationCallback) {
        if (bDLocationCallback == null) {
            return;
        }
        try {
            BDLocationException bDLocationException = new BDLocationException("Must be called after BDLocation initialization", "bdlocation", "80");
            bDLocationCallback.onError(bDLocationException);
            locationTraceLogger.locationErrorReport(bDLocationException);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.cli.BDLocationClient", "reportNotInitError", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportNotInitError error: ");
            sb.append(th);
            Logger.e(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
