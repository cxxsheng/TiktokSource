package com.bytedance.bdlocation_impl.shake;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.entity.bpea.BPEACertCheckResult;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class BDShakeConfig {
    public static boolean isStartLocationTask = true;
    public static long sBleScanInterval = 20000;
    public static long sBleScanTime = 2000;
    public static int sBleUploadNum = 50;
    public static long sClassicScanTime = 2000;
    public static long sGetLocationInterval = 60000;
    public static long sGpsCacheTime = 60000;
    public static long sScanTimeoutMS = 1800000;
    public static boolean sShakeUploadBle = true;
    public static long sShakeUploadInterval = 60000;
    public static boolean sShakeUploadWifi = true;
    public static long sWifiScanInterval = 30000;
    public static int sWifiUploadNum = 30;
    public static String userId = "";

    public static long getBleScanInterval() {
        return sBleScanInterval;
    }

    public static long getBleScanTime() {
        return sBleScanTime;
    }

    public static int getBleUploadNum() {
        return sBleUploadNum;
    }

    public static long getClassicScanTime() {
        return sClassicScanTime;
    }

    public static long getGpsCacheTime() {
        return sGpsCacheTime;
    }

    public static long getLocationInterval() {
        return sGetLocationInterval;
    }

    public static long getScanTimeoutMS() {
        return sScanTimeoutMS;
    }

    public static long getShakeUploadInterval() {
        return sShakeUploadInterval;
    }

    public static long getWifiScanInterval() {
        return sWifiScanInterval;
    }

    public static int getWifiUploadNum() {
        return sWifiUploadNum;
    }

    public static boolean isShakeUploadBle() {
        return sShakeUploadBle;
    }

    public static boolean isShakeUploadWifi() {
        return sShakeUploadWifi;
    }

    public static boolean isStartLocationTask() {
        return isStartLocationTask;
    }

    public static String getTestUserId() {
        if (!TextUtils.isEmpty(userId)) {
            return userId;
        }
        String strSubstring = String.valueOf(System.currentTimeMillis()).substring(7);
        userId = strSubstring;
        return strSubstring;
    }

    public static void stopScanTask() {
        if (!BDLocationConfig.initIfNeed()) {
            Logger.i("startShakeUpload Must be called after BDLocation initialization!");
        } else {
            BDShakeCollectService.getInstance().stopScanTask();
        }
    }

    public static void setShakeUploadBle(boolean z) {
        sShakeUploadBle = z;
    }

    public static void setShakeUploadWifi(boolean z) {
        sShakeUploadWifi = z;
    }

    public static void setStartLocationTask(boolean z) {
        isStartLocationTask = z;
    }

    public static void setBleUploadNum(int i) {
        if (i < 10) {
            return;
        }
        sBleUploadNum = i;
    }

    public static void setWifiUploadNum(int i) {
        if (i < 10) {
            return;
        }
        sWifiUploadNum = i;
    }

    public static void setBleScanInterval(long j) {
        if (j < 2000) {
            return;
        }
        sBleScanInterval = j;
    }

    public static void setBleScanTime(long j) {
        if (j < 2000) {
            return;
        }
        sBleScanTime = j;
    }

    public static void setClassicScanTime(long j) {
        if (j < 2000) {
            return;
        }
        sClassicScanTime = j;
    }

    public static void setGpsCacheTime(long j) {
        if (j < 60000) {
            return;
        }
        sGpsCacheTime = j;
    }

    public static void setLocationInterval(long j) {
        if (j < 60000) {
            return;
        }
        sGetLocationInterval = j;
    }

    public static void setScanTimeoutMS(long j) {
        if (j < 600000) {
            return;
        }
        sScanTimeoutMS = j;
    }

    public static void setShakeUploadInterval(long j) {
        if (sShakeUploadInterval < 60000) {
            return;
        }
        sShakeUploadInterval = j;
    }

    public static void setWifiScanInterval(long j) {
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return;
        }
        sWifiScanInterval = j;
    }

    public static void startScanTask(Object obj) {
        if (!BDLocationConfig.initIfNeed()) {
            Logger.i("startShakeUpload Must be called after BDLocation initialization!");
            return;
        }
        if (LocationUtil.checkBackground()) {
            return;
        }
        try {
            BDShakeCollectService.getInstance().setUploadSource("BDShake");
            LocationUtil.checkBpeaCertNull("startScanTask", obj);
            if (obj != null) {
                BPEACertCheckResult bPEACertCheckResultCheckAndTranslateCert = BDLocationExtrasService.getBPEAManager().checkAndTranslateCert(obj, "startScanTask");
                if (bPEACertCheckResultCheckAndTranslateCert != null) {
                    setShakeParams(bPEACertCheckResultCheckAndTranslateCert.getParams());
                }
                BDShakeCollectService.getInstance().setUploadSource(BDLocationExtrasService.getBPEAManager().getBpeaToken(obj));
            }
            Logger.d("ShakeTaskScan result:" + BDShakeCollectService.getInstance().startScanTask(obj, "startScanTask"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl2.sha16.BDShakeConfig", "startScanTask", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Logger.d("BDLocation" + e.getMessage());
        }
    }

    public static void setShakeParams(JSONObject jSONObject) {
        if (jSONObject != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shake obj:");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Logger.i(StringBuilderCache.release(sb));
            setBleScanInterval(jSONObject.optInt("ble_scan_interval", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            setWifiScanInterval(jSONObject.optInt("wifi_scan_interval", 10000));
            setBleScanTime(jSONObject.optInt("ble_scan_time", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            setClassicScanTime(jSONObject.optInt("classic_scan_time", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            setBleUploadNum(jSONObject.optInt("ble_upload_num", 50));
            setShakeUploadWifi(jSONObject.optBoolean("shake_upload_wifi", true));
            setShakeUploadBle(jSONObject.optBoolean("shake_upload_ble", true));
            setStartLocationTask(jSONObject.optBoolean("start_location_task", true));
            setLocationInterval(jSONObject.optInt("location_interval", 60000));
            setGpsCacheTime(jSONObject.optInt("gps_cache_time", 60000));
            setScanTimeoutMS(jSONObject.optInt("scan_timeout_ms", 1800000));
        }
    }

    public static void startShakeUpload(Object obj, String str, JSONObject jSONObject, ShakeUploadCallback shakeUploadCallback) {
        if (!BDLocationConfig.initIfNeed()) {
            Logger.i("startShakeUpload Must be called after BDLocation initialization!");
            return;
        }
        try {
            LocationUtil.checkBpeaCertNull("startShakeUpload", obj);
            BDShakeCollectService.getInstance().startShakeUpload(obj, str, jSONObject, shakeUploadCallback);
        } catch (BDLocationException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl2.sha16.BDShakeConfig", "stshaup", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
            shakeUploadCallback.onError(e);
        }
    }
}
