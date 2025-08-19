package com.bytedance.bdlocation_impl.shake;

import X.C21762219zV;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.network.ServerApi;
import com.bytedance.bdlocation.network.model.LocationInfo;
import com.bytedance.bdlocation.network.model.PlaceInfo;
import com.bytedance.bdlocation.network.model.ShakeUploadInfo;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.bdlocation.utils.background.BackgroundProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class BDShakeCollectService {
    public static BDShakeCollectService collectService;
    public boolean isStartScanTask;
    public long mLastShakeUploadTime;
    public Object scanBpeaCert;
    public String mScanBpeaAction = "";
    public BDShakeScanTask shakeScanTask = new BDShakeScanTask();

    private JsonArray getBleInfos() {
        if (this.shakeScanTask.isBlueToothEnabled()) {
            return BDShakeScanTask.mBleInfos;
        }
        return null;
    }

    private JsonArray getWifiInfos() {
        if (this.shakeScanTask.isWifiEnabled()) {
            return BDShakeScanTask.mWifiInfos;
        }
        return null;
    }

    public synchronized void stopScanTask() {
        this.isStartScanTask = false;
        this.shakeScanTask.stopScan();
    }

    public BDShakeCollectService() {
        registerBackgroundCallback();
    }

    public static BDShakeCollectService getInstance() {
        if (collectService == null) {
            synchronized (BDShakeCollectService.class) {
                if (collectService == null) {
                    collectService = new BDShakeCollectService();
                }
            }
        }
        return collectService;
    }

    private void registerBackgroundCallback() {
        try {
            BDLocationConfig.getAppBackgroundProvider().addCallback(new BackgroundProvider.Callback() { // from class: X.1A02
                @Override // com.bytedance.bdlocation.utils.background.BackgroundProvider.Callback
                public final void onAppBackgroundSwitch(boolean z) {
                    this.LIZ.lambda$registerBackgroundCallback$3(z);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl2.sha16.bds", "regbacal1", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("", e);
        }
    }

    public void setUploadSource(String str) {
        this.shakeScanTask.setUploadSource(str);
    }

    private LocationInfo getGpsInfo(BDLocation bDLocation) {
        return LocationUtil.bdLocationToLocationInfo(bDLocation, BDLocationConfig.isUploadGPS());
    }

    private long getSubdivisionId(BDLocation bDLocation) {
        PlaceInfo[] placeInfoArr;
        if (bDLocation == null || bDLocation.getLocationResult() == null || (placeInfoArr = bDLocation.getLocationResult().subdivisions) == null || placeInfoArr.length <= 0) {
            return 0L;
        }
        return placeInfoArr[0].geoNameID;
    }

    public void shakeSuccess(final ShakeUploadCallback shakeUploadCallback) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BDShakeCollectService_shakeSuccess");
        transmitHandler.post(new Runnable() { // from class: X.19zv
            @Override // java.lang.Runnable
            public final void run() {
                shakeUploadCallback.onSuccess();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerBackgroundCallback$3(boolean z) {
        if (!this.isStartScanTask) {
            return;
        }
        if (z) {
            Logger.i("enter background");
            this.shakeScanTask.stopScan();
        } else {
            Logger.i("enter foreground");
            this.shakeScanTask.startScan(this.scanBpeaCert, this.mScanBpeaAction);
        }
    }

    public void shakeError(final BDLocationException bDLocationException, final ShakeUploadCallback shakeUploadCallback) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BDShakeCollectService_shakeError");
        transmitHandler.post(new Runnable() { // from class: X.19zo
            @Override // java.lang.Runnable
            public final void run() {
                shakeUploadCallback.onError(bDLocationException);
            }
        });
    }

    public synchronized boolean startScanTask(Object obj, String str) {
        if (LocationUtil.checkBackground()) {
            return false;
        }
        this.isStartScanTask = true;
        this.scanBpeaCert = obj;
        this.mScanBpeaAction = str;
        return this.shakeScanTask.startScan(obj, str);
    }

    private boolean refreshShake(String str, JSONObject jSONObject) {
        try {
            ShakeUploadInfo shakeUploadInfo = new ShakeUploadInfo();
            shakeUploadInfo.busiName = str;
            if (jSONObject != null) {
                shakeUploadInfo.extra = (JsonObject) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), JsonObject.class);
            }
            shakeUploadInfo.timeStamp = System.currentTimeMillis();
            Logger.d("BDShakeTask", "BDShakeCollectService try to refreshShake");
            return ServerApi.uploadShakeInfo(shakeUploadInfo, true, 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl2.sha16.bds", "refsha", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Logger.d("BDShakeTask", "BDShakeCollectService try to refreshShake error:" + e);
            return false;
        }
    }

    private void executeShakeRefresh(String str, JSONObject jSONObject, ShakeUploadCallback shakeUploadCallback) {
        if (refreshShake(str, jSONObject)) {
            Logger.d("BDShakeTask", "BDShakeCollectService refreshShakeInfo success");
            shakeSuccess(shakeUploadCallback);
        } else {
            Logger.d("BDShakeTask", "BDShakeCollectService refreshShakeInfo error");
            shakeError(new BDLocationException("refresh shake info error", "UG_LOCATION_SHAKE", "56"), shakeUploadCallback);
        }
    }

    private boolean shakeUpload(String str, BDLocation bDLocation, JSONObject jSONObject) {
        try {
            ShakeUploadInfo shakeUploadInfo = new ShakeUploadInfo();
            shakeUploadInfo.busiName = str;
            if (bDLocation != null) {
                shakeUploadInfo.subdivisionId = getSubdivisionId(bDLocation);
                shakeUploadInfo.locationInfo = getGpsInfo(bDLocation);
            }
            if (BDShakeConfig.isShakeUploadWifi()) {
                shakeUploadInfo.wifiInfo = getWifiInfos();
            }
            if (BDShakeConfig.isShakeUploadBle()) {
                shakeUploadInfo.bleInfo = getBleInfos();
            }
            shakeUploadInfo.timeStamp = System.currentTimeMillis();
            if (jSONObject != null) {
                shakeUploadInfo.extra = (JsonObject) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), JsonObject.class);
            }
            Logger.d("BDShakeTask", "BDShakeCollectService try to upload");
            return ServerApi.uploadShakeInfo(shakeUploadInfo, false, 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl2.sha16.bds", "shaup", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Logger.d("BDShakeTask", "BDShakeCollectService try to upload error:" + e);
            return false;
        }
    }

    public void executeShakeUpload(String str, BDLocation bDLocation, JSONObject jSONObject, ShakeUploadCallback shakeUploadCallback) {
        if (shakeUpload(str, bDLocation, jSONObject)) {
            this.mLastShakeUploadTime = System.currentTimeMillis();
            Logger.d("BDShakeTask", "BDShakeCollectService uploadShakeInfo success");
            shakeSuccess(shakeUploadCallback);
        } else {
            Logger.d("BDShakeTask", "BDShakeCollectService uploadShakeInfo error");
            shakeError(new BDLocationException("upload shake info error", "UG_LOCATION_SHAKE", "56"), shakeUploadCallback);
        }
    }

    public synchronized void startShakeUpload(final Object obj, final String str, final JSONObject jSONObject, final ShakeUploadCallback shakeUploadCallback) {
        Logger.d("BDShakeTask", "BDShakeCollectService startShakeUpload");
        if (obj != null) {
            try {
                BDLocationExtrasService.getBPEAManager().checkAndTranslateCert(obj, "startShakeUpload");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl2.sha16.bds", "stshaup", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                Logger.d("BDShakeTask", "BDShakeCollectService uploadShakeInfo check cert error");
                shakeError(new BDLocationException("upload shake info check cert error", "UG_LOCATION_SHAKE", "58"), shakeUploadCallback);
            }
        }
        AppExecutors.getInstance().networkIO().execute(new Runnable() { // from class: X.19zl
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startShakeUpload$0(str, jSONObject, shakeUploadCallback, obj, "startShakeUpload");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startShakeUpload$0(String str, JSONObject jSONObject, ShakeUploadCallback shakeUploadCallback, Object obj, String str2) {
        String string;
        if (System.currentTimeMillis() - this.mLastShakeUploadTime < BDShakeConfig.getShakeUploadInterval()) {
            Logger.d("BDShakeTask", "BDShakeCollectService refresh data");
            executeShakeRefresh(str, jSONObject, shakeUploadCallback);
            return;
        }
        try {
            Logger.d("BDShakeTask", "BDShakeCollectService upload data");
            long gpsCacheTime = BDShakeConfig.getGpsCacheTime() + 15000;
            String bpeaToken = "location_shake_upload";
            if (obj != null) {
                bpeaToken = BDLocationExtrasService.getBPEAManager().getBpeaToken(obj);
            }
            BDLocation bDLocationLIZ = C21762219zV.LIZ(getShakeUploadOption(bpeaToken, 1, true, 10000, gpsCacheTime, obj, str2));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDShakeCollectService upload location:");
            if (bDLocationLIZ != null) {
                string = bDLocationLIZ.toString();
            } else {
                string = "";
            }
            sb.append(string);
            Logger.d("BDShakeTask", StringBuilderCache.release(sb));
            executeShakeUpload(str, bDLocationLIZ, jSONObject, shakeUploadCallback);
        } catch (BDLocationException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl2.sha16.bds", "lam8shaupl4", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Logger.d("BDShakeTask", "BDShakeCollectService getLocation error");
            executeShakeUpload(str, null, jSONObject, shakeUploadCallback);
        }
    }

    private LocationOption getShakeUploadOption(String str, int i, boolean z, int i2, long j, Object obj, String str2) {
        LocationOption locationOption = new LocationOption();
        locationOption.setUploadSource(str);
        locationOption.setCert(true);
        locationOption.setMaxCacheTime(j);
        locationOption.setTriggerType(i);
        locationOption.setLocateType(BDLocationConfig.getLocateType());
        locationOption.setUpload(z);
        locationOption.setLocationTimeOutMs(i2);
        locationOption.setBpeaCert(obj);
        locationOption.setBpeaAction(str2);
        locationOption.setScanBle(false);
        return locationOption;
    }
}
