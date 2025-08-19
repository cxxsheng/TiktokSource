package com.ss.videoarch.strategy.featureCenter.featureType;

import android.os.BatteryManager;
import com.GlobalProxyLancet;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.graphics.GraphicsMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.config.model.FeatureConfigInfo;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TypeDeviceFeaturesCollector extends BaseTypeFeaturesCollector {
    public static volatile TypeDeviceFeaturesCollector sInstance;
    public long mCpuRateCacheLatestUpdateTime;
    public long mCpuSpeedCacheLatestUpdateTime;
    public long mGpuUsageCacheLatestUpdateTime;
    public double mCpuRateCache = -1.0d;
    public double mCpuSpeedCache = -1.0d;
    public double mGpuUsageCache = -1.0d;
    public double mFps = -1.0d;
    public JSONObject mMemoryInfoCache = new JSONObject();
    public long mMemoryInfoCacheLatestUpdateTime = 0;
    public JSONObject mBatteryCacheInfo = new JSONObject();
    public long mBatteryCacheLatestUpdateTime = 0;
    public ConcurrentHashMap<String, FpsTracer> mFpsTracerMap = new ConcurrentHashMap<>();
    public boolean mInitGraphicsAlready = false;

    public static TypeDeviceFeaturesCollector inst() {
        if (sInstance == null) {
            synchronized (TypeDeviceFeaturesCollector.class) {
                if (sInstance == null) {
                    sInstance = new TypeDeviceFeaturesCollector();
                }
            }
        }
        return sInstance;
    }

    public void initGraphicsMonitor() {
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDeviceFeatureData == 1 && !this.mInitGraphicsAlready) {
            GraphicsMonitor.init();
            GraphicsMonitor.start();
            this.mInitGraphicsAlready = true;
        }
    }

    public TypeDeviceFeaturesCollector() {
        this.mTypeKey = "TypeDeviceFeature";
        FeatureConfigInfo featureConfigInfo = this.mFeatureConfigInfo;
        if (featureConfigInfo != null) {
            featureConfigInfo.mFeatureTypeName = "TypeDeviceFeature";
        }
    }

    public JSONObject getBatteryInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (LiveStrategyManager.inst().mBatteryIntent != null) {
            float intExtra = LiveStrategyManager.inst().mBatteryIntent.getIntExtra("temperature", 0) / 10;
            try {
                BatteryManager batteryManager = (BatteryManager) LiveStrategyManager.inst().mContext.getSystemService("batterymanager");
                if (batteryManager != null) {
                    jSONObject.put("battery_percentage", batteryManager.getIntProperty(4)).put("battery_status", batteryManager.getIntProperty(6)).put("battery_temperature", intExtra);
                    return jSONObject;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.featureType.TypeDeviceFeaturesCollector", "gbat2i", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public void startFpsCollect(JSONObject jSONObject) {
        String strOptString;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("PLAY-SessionID");
        } else {
            strOptString = "";
        }
        FpsTracer fpsTracer = new FpsTracer(strOptString);
        fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: com.ss.videoarch.strategy.featureCenter.featureType.TypeDeviceFeaturesCollector.1
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
            public void fpsCallBack(double d) {
                TypeDeviceFeaturesCollector.this.mFps = d;
            }
        });
        this.mFpsTracerMap.put(strOptString, fpsTracer);
        fpsTracer.start();
    }

    public void stopFpsCollect(JSONObject jSONObject) {
        String strOptString;
        FpsTracer fpsTracer;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("PLAY-SessionID");
        } else {
            strOptString = "";
        }
        ConcurrentHashMap<String, FpsTracer> concurrentHashMap = this.mFpsTracerMap;
        if (concurrentHashMap != null && concurrentHashMap.containsKey(strOptString) && (fpsTracer = this.mFpsTracerMap.get(strOptString)) != null) {
            fpsTracer.stop();
            this.mFpsTracerMap.remove(strOptString);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018 A[Catch: Exception -> 0x0185, TryCatch #0 {Exception -> 0x0185, blocks: (B:6:0x000f, B:7:0x0015, B:8:0x0018, B:10:0x0027, B:12:0x0033, B:41:0x00f0, B:13:0x003c, B:15:0x0044, B:17:0x0056, B:42:0x00f7, B:18:0x005d, B:20:0x0065, B:21:0x006c, B:23:0x0074, B:25:0x0086, B:43:0x0104, B:26:0x008d, B:28:0x0095, B:30:0x00a7, B:44:0x0116, B:31:0x00ae, B:33:0x00b6, B:35:0x00c8, B:45:0x0128, B:36:0x00cf, B:38:0x00d7, B:40:0x00e9, B:46:0x0134, B:48:0x0145, B:49:0x0181), top: B:54:0x000f }] */
    @Override // com.ss.videoarch.strategy.featureCenter.featureType.BaseTypeFeaturesCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject fillInputFeatures(org.json.JSONObject r11, org.json.JSONArray r12, java.lang.String r13, java.lang.String r14, org.json.JSONObject r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.featureCenter.featureType.TypeDeviceFeaturesCollector.fillInputFeatures(org.json.JSONObject, org.json.JSONArray, java.lang.String, java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }
}
