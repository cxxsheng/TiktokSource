package com.ss.videoarch.strategy.strategy.smartStrategy;

import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import com.ss.videoarch.strategy.network.ThreadPoolApi;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SuperResolutionStrategy extends BaseSmartStrategy {
    public static int BatteryNotSupport = 4;
    public static int CpuNotSupport = 1;
    public static int FpsNotSupport = 6;
    public static int GpuNotSupport = 2;
    public static int MemNotSupport = 3;
    public static int ScreenNotSupport = 7;
    public static int TemperatureNotSupport = 5;
    public static volatile SuperResolutionStrategy sInstance;
    public int mEnableDynamicSRPredict;
    public int mEnableSRAsyncInit;
    public int mEnableSRPredictAlgorithum;
    public int mEnableSRScreenResControl;
    public Handler mHandler;
    public TextureRenderManager mTextureRenderer;
    public List<Integer> mPlayingSRPredictTimeList = new ArrayList();
    public int mSRPredictMinInterval = 5000;
    public boolean mIsInited = false;
    public final ThreadPoolApi mThreadPoolApi = new ThreadPoolApi();
    public List<VideoSurface> mPlayingTextureSurfaceList = new CopyOnWriteArrayList();
    public int mScreenWidth = -1;
    public int mScreenHeight = -1;
    public double mSupportSRCpuRate = -1.0d;
    public double mSupportSRGpuUsage = -1.0d;
    public long mSupportSRAvaliableMem = -1;
    public long mSupportSRTotalMem = -1;
    public double mSupportSRBatteryLevel = -1.0d;
    public double mSupportSRTemperature = -1.0d;
    public double mSupportSRFps = -1.0d;
    public long mLastSRPredictTime = -1;
    public int mEnableUseSR = -1;
    public int mLastEnableUseSR = -1;
    public int mEnableUseSRType = 0;
    public int mFirstSRPredict = 0;
    public List<Integer> mSRPredictScheduleTimeList = new ArrayList();
    public int mSupportSRScene = -1;

    public boolean getEnableDynamicSR() {
        if (this.mEnableDynamicSRPredict == 1) {
            return true;
        }
        return false;
    }

    public static SuperResolutionStrategy inst() {
        if (sInstance == null) {
            synchronized (SuperResolutionStrategy.class) {
                if (sInstance == null) {
                    sInstance = new SuperResolutionStrategy();
                }
            }
        }
        return sInstance;
    }

    public JSONObject getSRPredictResult() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enable_sr", this.mEnableUseSR);
            jSONObject.put("sr_type", this.mEnableUseSRType);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.SuperResolutionStrategy", "getSRPredictResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public SuperResolutionStrategy() {
        this.mStrategyName = "live_stream_strategy_super_resolution";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_super_resolution";
        }
    }

    public void updateSettings() {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        boolean z;
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null && (jSONObject = strategyConfigInfo.mInputSettingsParam) != null) {
            try {
                this.mEnableSRAsyncInit = jSONObject.optInt("EnableSRAysncInit", 0);
                this.mEnableDynamicSRPredict = this.mStrategyConfigInfo.mInputSettingsParam.optInt("EnableDynamicSR", 0);
                if (this.mEnableSRAsyncInit == 1 && (jSONObjectOptJSONObject = this.mStrategyConfigInfo.mInputSettingsParam.optJSONObject("SRAysncInitConfig")) != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("ShorterSideUpperBound", 1300);
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("LongerSideUpperBound", 750);
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("SRAlgType", 0);
                    this.mEnableUseSRType = iOptInt3;
                    int iOptInt4 = jSONObjectOptJSONObject.optInt("OpenMaliSync", 1);
                    int iOptInt5 = jSONObjectOptJSONObject.optInt("EnableBMFSR");
                    int iOptInt6 = jSONObjectOptJSONObject.optInt("BMFSRBackEnd");
                    int iOptInt7 = jSONObjectOptJSONObject.optInt("BMFSRScaleType");
                    int iOptInt8 = jSONObjectOptJSONObject.optInt("BMFSRPoolSize");
                    String str = (String) LSSettings.inst().getAppInfoForKey("live_stream_strategy_sr_kernal_bin_path", "none");
                    Bundle bundle = new Bundle();
                    bundle.putInt("effect_type", 5);
                    bundle.putInt("action", 21);
                    bundle.putInt("srAlgType", iOptInt3);
                    bundle.putInt("srMaxSizeWidth", iOptInt);
                    bundle.putInt("srMaxSizeHeight", iOptInt2);
                    bundle.putString("kernelBinPath", str);
                    bundle.putString("oclModleName", "test");
                    bundle.putString("dspModleName", "test");
                    if (iOptInt4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bundle.putBoolean("srIsMaliSync", z);
                    bundle.putInt("enable_bmf", iOptInt5);
                    if (iOptInt5 == 1) {
                        bundle.putInt("sr_backend", iOptInt6);
                        bundle.putInt("scale_type", iOptInt7);
                        bundle.putInt("pool_size", iOptInt8);
                        bundle.putString("programCacheDir", str);
                    }
                    asyncInitSR(bundle);
                }
                if (this.mEnableDynamicSRPredict == 1) {
                    this.mEnableSRPredictAlgorithum = this.mStrategyConfigInfo.mInputSettingsParam.optInt("EnableSRPredictAlgorithum", 0);
                    this.mSupportSRGpuUsage = this.mStrategyConfigInfo.mInputSettingsParam.optDouble("GpuUsageThres", -1.0d);
                    this.mSupportSRCpuRate = this.mStrategyConfigInfo.mInputSettingsParam.optDouble("CpuRateThres", -1.0d);
                    this.mSupportSRAvaliableMem = this.mStrategyConfigInfo.mInputSettingsParam.optLong("AvaliableMemThres", -1L);
                    this.mSupportSRTotalMem = this.mStrategyConfigInfo.mInputSettingsParam.optLong("TotalMemThres", -1L);
                    this.mSupportSRBatteryLevel = this.mStrategyConfigInfo.mInputSettingsParam.optDouble("BatteryLevelThres", -1.0d);
                    this.mSupportSRTemperature = this.mStrategyConfigInfo.mInputSettingsParam.optDouble("TemperatureThres", -1.0d);
                    this.mSupportSRFps = this.mStrategyConfigInfo.mInputSettingsParam.optDouble("FpsThres", -1.0d);
                    if (this.mStrategyConfigInfo.mInputSettingsParam.has("PredictTimeList") && (jSONArrayOptJSONArray = this.mStrategyConfigInfo.mInputSettingsParam.optJSONArray("PredictTimeList")) != null) {
                        if (!this.mPlayingSRPredictTimeList.isEmpty()) {
                            this.mPlayingSRPredictTimeList.clear();
                        }
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            this.mPlayingSRPredictTimeList.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(jSONArrayOptJSONArray, i)));
                        }
                    }
                    this.mSRPredictMinInterval = this.mStrategyConfigInfo.mInputSettingsParam.optInt("PredictMinInterval", 20000);
                }
                this.mEnableSRScreenResControl = this.mStrategyConfigInfo.mInputSettingsParam.optInt("ScreenResControl", 0);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.SuperResolutionStrategy", "uset1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.mIsInited = true;
        }
    }

    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    public void addSRPredictTask(boolean z) {
        asyncSRPredictTask(z);
        if (!this.mSRPredictScheduleTimeList.isEmpty()) {
            this.mHandler.sendEmptyMessageDelayed(1025, this.mSRPredictScheduleTimeList.get(0).intValue());
            this.mSRPredictScheduleTimeList.remove(0);
        }
    }

    public void asyncInitSR(final Bundle bundle) {
        if (this.mTextureRenderer == null) {
            return;
        }
        final EffectConfig effectConfig = new EffectConfig(1);
        effectConfig.setOpenSR(true);
        if (!this.mTextureRenderer.isEffectAvailable(effectConfig, 1)) {
            this.mThreadPoolApi.execute(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.smartStrategy.SuperResolutionStrategy.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    VideoSurface videoSurfaceGenAvaiableSurface = SuperResolutionStrategy.this.mTextureRenderer.genAvaiableSurface(effectConfig, 1);
                    if (videoSurfaceGenAvaiableSurface != null) {
                        videoSurfaceGenAvaiableSurface.setEffect(bundle);
                    }
                }
            });
        }
    }

    public void setSupportSRScene(boolean z) {
        if (this.mSupportSRScene == 0 && z && this.mEnableUseSR != 0 && !this.mPlayingTextureSurfaceList.isEmpty()) {
            for (VideoSurface videoSurface : this.mPlayingTextureSurfaceList) {
                if (videoSurface != null) {
                    videoSurface.setSuperResolutionMode(1);
                }
            }
        }
        this.mSupportSRScene = z ? 1 : 0;
    }

    public void stopSession(JSONObject jSONObject) {
        if (this.mIsInited && this.mEnableDynamicSRPredict != 0 && jSONObject != null) {
            Handler handler = this.mHandler;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, 1025);
            }
            Object objOpt = jSONObject.opt("textureSurface");
            if (objOpt != null && (objOpt instanceof VideoSurface)) {
                this.mPlayingTextureSurfaceList.remove(objOpt);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void triggerSRPredict(JSONObject jSONObject) {
        if (this.mEnableDynamicSRPredict != 0 && jSONObject != null && this.mIsInited) {
            this.mLastEnableUseSR = this.mEnableUseSR;
            this.mSRPredictScheduleTimeList.clear();
            Handler handler = this.mHandler;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, 1025);
            }
            Object objOpt = jSONObject.opt("textureSurface");
            if (objOpt != null && (objOpt instanceof VideoSurface)) {
                this.mPlayingTextureSurfaceList.add(objOpt);
            }
            this.mSRPredictScheduleTimeList.addAll(this.mPlayingSRPredictTimeList);
            if (!this.mSRPredictScheduleTimeList.isEmpty()) {
                this.mFirstSRPredict = this.mSRPredictScheduleTimeList.get(0).intValue();
                this.mSRPredictScheduleTimeList.remove(0);
            }
            Handler handler2 = this.mHandler;
            if (handler2 != null) {
                if (this.mFirstSRPredict > 0) {
                    this.mEnableUseSR = 0;
                }
                handler2.postDelayed(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.smartStrategy.SuperResolutionStrategy.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        SuperResolutionStrategy.this.addSRPredictTask(true);
                    }
                }, this.mFirstSRPredict);
            }
        }
    }

    public void asyncSRPredictTask(boolean z) throws JSONException {
        int iOptInt;
        if (this.mLastSRPredictTime != -1 && System.currentTimeMillis() - this.mLastSRPredictTime <= this.mSRPredictMinInterval) {
            this.mEnableUseSR = this.mLastEnableUseSR;
            if (!this.mPlayingTextureSurfaceList.isEmpty()) {
                for (VideoSurface videoSurface : this.mPlayingTextureSurfaceList) {
                    if (videoSurface != null) {
                        if (this.mEnableUseSR != 0) {
                            videoSurface.setSuperResolutionMode(1);
                        } else {
                            videoSurface.setSuperResolutionMode(0);
                        }
                    }
                }
                return;
            }
            return;
        }
        this.mLastSRPredictTime = System.currentTimeMillis();
        JSONObject jSONObjectRunStrategy = runStrategy();
        if (jSONObjectRunStrategy != null) {
            if (jSONObjectRunStrategy.has("enable_sr")) {
                iOptInt = jSONObjectRunStrategy.optInt("enable_sr");
            } else {
                iOptInt = 1;
            }
            uploadPredictValue(jSONObjectRunStrategy);
        } else {
            iOptInt = 1;
        }
        if (!this.mPlayingTextureSurfaceList.isEmpty()) {
            for (VideoSurface videoSurface2 : this.mPlayingTextureSurfaceList) {
                if (this.mSupportSRScene == 1 && iOptInt != 0) {
                    videoSurface2.setSuperResolutionMode(iOptInt);
                } else {
                    videoSurface2.setSuperResolutionMode(0);
                }
            }
        }
        this.mEnableUseSR = iOptInt;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012b A[Catch: JSONException -> 0x017c, TryCatch #0 {JSONException -> 0x017c, blocks: (B:9:0x0022, B:11:0x0027, B:13:0x002b, B:15:0x002f, B:17:0x0044, B:45:0x00de, B:47:0x00e4, B:48:0x00ea, B:50:0x00f0, B:18:0x005a, B:20:0x007a, B:22:0x0085, B:23:0x0089, B:25:0x008f, B:26:0x0093, B:28:0x009d, B:30:0x00a8, B:31:0x00ac, B:33:0x00b2, B:34:0x00b6, B:36:0x00bc, B:37:0x00c0, B:103:0x0177, B:67:0x011a, B:73:0x0128, B:101:0x016e, B:74:0x012b, B:78:0x0135, B:79:0x0138, B:83:0x0142, B:88:0x014b, B:90:0x0151, B:91:0x0154, B:93:0x015a, B:95:0x0160, B:97:0x0166, B:99:0x016b), top: B:109:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0138 A[Catch: JSONException -> 0x017c, TryCatch #0 {JSONException -> 0x017c, blocks: (B:9:0x0022, B:11:0x0027, B:13:0x002b, B:15:0x002f, B:17:0x0044, B:45:0x00de, B:47:0x00e4, B:48:0x00ea, B:50:0x00f0, B:18:0x005a, B:20:0x007a, B:22:0x0085, B:23:0x0089, B:25:0x008f, B:26:0x0093, B:28:0x009d, B:30:0x00a8, B:31:0x00ac, B:33:0x00b2, B:34:0x00b6, B:36:0x00bc, B:37:0x00c0, B:103:0x0177, B:67:0x011a, B:73:0x0128, B:101:0x016e, B:74:0x012b, B:78:0x0135, B:79:0x0138, B:83:0x0142, B:88:0x014b, B:90:0x0151, B:91:0x0154, B:93:0x015a, B:95:0x0160, B:97:0x0166, B:99:0x016b), top: B:109:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0154 A[Catch: JSONException -> 0x017c, TryCatch #0 {JSONException -> 0x017c, blocks: (B:9:0x0022, B:11:0x0027, B:13:0x002b, B:15:0x002f, B:17:0x0044, B:45:0x00de, B:47:0x00e4, B:48:0x00ea, B:50:0x00f0, B:18:0x005a, B:20:0x007a, B:22:0x0085, B:23:0x0089, B:25:0x008f, B:26:0x0093, B:28:0x009d, B:30:0x00a8, B:31:0x00ac, B:33:0x00b2, B:34:0x00b6, B:36:0x00bc, B:37:0x00c0, B:103:0x0177, B:67:0x011a, B:73:0x0128, B:101:0x016e, B:74:0x012b, B:78:0x0135, B:79:0x0138, B:83:0x0142, B:88:0x014b, B:90:0x0151, B:91:0x0154, B:93:0x015a, B:95:0x0160, B:97:0x0166, B:99:0x016b), top: B:109:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x016b A[Catch: JSONException -> 0x017c, TryCatch #0 {JSONException -> 0x017c, blocks: (B:9:0x0022, B:11:0x0027, B:13:0x002b, B:15:0x002f, B:17:0x0044, B:45:0x00de, B:47:0x00e4, B:48:0x00ea, B:50:0x00f0, B:18:0x005a, B:20:0x007a, B:22:0x0085, B:23:0x0089, B:25:0x008f, B:26:0x0093, B:28:0x009d, B:30:0x00a8, B:31:0x00ac, B:33:0x00b2, B:34:0x00b6, B:36:0x00bc, B:37:0x00c0, B:103:0x0177, B:67:0x011a, B:73:0x0128, B:101:0x016e, B:74:0x012b, B:78:0x0135, B:79:0x0138, B:83:0x0142, B:88:0x014b, B:90:0x0151, B:91:0x0154, B:93:0x015a, B:95:0x0160, B:97:0x0166, B:99:0x016b), top: B:109:0x0022 }] */
    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject runLocalStrategy(org.json.JSONObject r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.strategy.smartStrategy.SuperResolutionStrategy.runLocalStrategy(org.json.JSONObject):org.json.JSONObject");
    }
}
