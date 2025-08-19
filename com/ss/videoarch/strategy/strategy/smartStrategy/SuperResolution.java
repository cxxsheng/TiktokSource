package com.ss.videoarch.strategy.strategy.smartStrategy;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.network.ThreadPoolApi;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SuperResolution extends BaseSmartStrategy {
    public static volatile SuperResolution sInstance;
    public int mEnableDynamicSRPredict;
    public int mEnableSRAsyncInit;
    public int mEnableSRPredictAlgorithum;
    public int mEnableSRScreenResControl;
    public Handler mHandler;
    public TextureRenderManager mTextureRenderer;
    public List<Integer> mPlayingSRPredictTimeList = new ArrayList();
    public int mSRPredictMinInterval = 5000;
    public int mSRMaxTextureWidth = OpenOptimizeTakePhotoMaxH.OPTION_H;
    public int mSRMaxTextureHeight = 600;
    public int mSRMaxAlgorithumType = 0;
    public int mSROpenMaliSync = 0;
    public boolean mIsInited = false;
    public final ThreadPoolApi mThreadPoolApi = new ThreadPoolApi();
    public List<VideoSurface> mPlayingTextureSurfaceList = new CopyOnWriteArrayList();
    public int mScreenWidth = -1;
    public int mScreenHeight = -1;
    public double mSupportSRHighCpuRate = -1.0d;
    public double mSupportSRLowCpuRate = -1.0d;
    public long mSupportSRHighAvaliableMem = -1;
    public long mSupportSRLowAvaliableMem = -1;
    public long mSupportSRHighTotalMem = -1;
    public long mSupportSRLowTotalMem = -1;
    public int mSupportSRHighBatteryLevel = -1;
    public int mSupportSRLowBatteryLevel = -1;
    public double mSupportSRHighTemperature = -1.0d;
    public double mSupportSRLowTemperature = -1.0d;
    public long mLastSRPredictTime = -1;
    public int mEnableUseSR = -1;
    public int mLastEnableUseSR = -1;
    public int mEnableUseSRType = 0;
    public int mCurSupportMaxSRType = 0;
    public int mFirstSRPredict = 0;
    public List<Integer> mSRPredictScheduleTimeList = new ArrayList();
    public int mSupportSRScene = -1;

    public static SuperResolution inst() {
        if (sInstance == null) {
            synchronized (SuperResolution.class) {
                if (sInstance == null) {
                    sInstance = new SuperResolution();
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
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.SuperResolution", "getSRPredictResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public void updateSettings() {
        JSONObject jSONObject = LSSettings.inst().mSettings;
        if (jSONObject != null) {
            try {
                if (jSONObject.has("BatchSettingsParams")) {
                    String strOptString = jSONObject.optJSONObject("BatchSettingsParams").optJSONObject("live_stream_strategy_engine").optString("2");
                    if (strOptString != null && strOptString.startsWith("\ufeff")) {
                        strOptString = strOptString.substring(1);
                    }
                    JSONObject jSONObjectOptJSONObject = new JSONObject(strOptString).optJSONObject("SRConfig");
                    if (jSONObjectOptJSONObject != null) {
                        parseSettings(jSONObjectOptJSONObject);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.SuperResolution", "uset1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void init() {
        String str = (String) LSSettings.inst().getAppInfoForKey("SCREEN_RESOLTION", "{}");
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.mScreenWidth = jSONObject.optInt("width");
                this.mScreenHeight = jSONObject.optInt("height");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.SuperResolution", "in", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.mEnableSRAsyncInit = ((Integer) LSSettings.inst().getAppInfoForKey("live_stream_strategy_enable_sr_asyncinit", 0)).intValue();
        this.mEnableDynamicSRPredict = ((Integer) LSSettings.inst().getAppInfoForKey("live_stream_strategy_enable_dynamic_sr", 0)).intValue();
        String str2 = (String) LSSettings.inst().getAppInfoForKey("live_stream_strategy_sr_config", "{}");
        try {
            if (!TextUtils.isEmpty(str2)) {
                parseSettings(new JSONObject(str2));
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.str.str.sma11.SuperResolution", "in", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (this.mEnableSRAsyncInit == 1) {
            String str3 = (String) LSSettings.inst().getAppInfoForKey("live_stream_strategy_sr_kernal_bin_path", "none");
            this.mTextureRenderer = TextureRenderManager.getManager();
            asyncInitSR(this.mSRMaxAlgorithumType, str3, this.mSRMaxTextureWidth, this.mSRMaxTextureHeight, this.mSROpenMaliSync);
        }
        this.mIsInited = true;
    }

    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    public void addSRPredictTask(boolean z) {
        asyncSRPredictTask(z);
        if (!this.mSRPredictScheduleTimeList.isEmpty()) {
            this.mHandler.sendEmptyMessageDelayed(1025, this.mSRPredictScheduleTimeList.get(0).intValue() * 1000);
            this.mSRPredictScheduleTimeList.remove(0);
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

    public void parseSettings(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        try {
            if (jSONObject.has("EnableSRAsyncInit")) {
                this.mEnableSRAsyncInit = jSONObject.optInt("EnableSRAsyncInit", 0);
            }
            if (this.mEnableSRAsyncInit == 1) {
                this.mSRMaxTextureWidth = jSONObject.optInt("MaxTextureWidth", OpenOptimizeTakePhotoMaxH.OPTION_H);
                this.mSRMaxTextureHeight = jSONObject.optInt("MaxTextureHeight", 600);
                this.mSRMaxAlgorithumType = jSONObject.optInt("MaxAlgorithumType", 0);
                this.mSROpenMaliSync = jSONObject.optInt("OpenMaliSync", 1);
            }
            if (jSONObject.has("EnableDynamicSRPredict")) {
                this.mEnableDynamicSRPredict = jSONObject.optInt("EnableDynamicSRPredict", 0);
            }
            if (this.mEnableDynamicSRPredict == 1) {
                this.mEnableSRPredictAlgorithum = jSONObject.optInt("EnableSRPredictAlgorithum", 0);
                this.mSupportSRHighCpuRate = jSONObject.optDouble("HighCpuRate", -1.0d);
                this.mSupportSRLowCpuRate = jSONObject.optDouble("LowCpuRate", -1.0d);
                this.mSupportSRHighAvaliableMem = jSONObject.optLong("HighAvaliableMem", -1L);
                this.mSupportSRLowAvaliableMem = jSONObject.optLong("LowAvaliableMem", -1L);
                this.mSupportSRHighTotalMem = jSONObject.optLong("HighTotalMem", -1L);
                this.mSupportSRLowTotalMem = jSONObject.optLong("LowTotalMem", -1L);
                this.mSupportSRHighBatteryLevel = jSONObject.optInt("HighBatteryLevel", -1);
                this.mSupportSRLowBatteryLevel = jSONObject.optInt("LowBatteryLevel", -1);
                this.mSupportSRHighTemperature = jSONObject.optDouble("HighTemperature", -1.0d);
                this.mSupportSRLowTemperature = jSONObject.optDouble("LowTemperature", -1.0d);
                if (jSONObject.has("PredictTimeList") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("PredictTimeList")) != null) {
                    if (!this.mPlayingSRPredictTimeList.isEmpty()) {
                        this.mPlayingSRPredictTimeList.clear();
                    }
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        this.mPlayingSRPredictTimeList.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(jSONArrayOptJSONArray, i)));
                    }
                }
                this.mSRPredictMinInterval = jSONObject.optInt("PredictMinInterval", 5000);
            }
            this.mEnableSRScreenResControl = jSONObject.optInt("ScreenResControl", 0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.SuperResolution", "paset1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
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
            this.mCurSupportMaxSRType = this.mSRMaxAlgorithumType;
            if (this.mEnableSRScreenResControl == 1) {
                if (this.mScreenWidth <= 0 || this.mScreenHeight <= 0) {
                    String str = (String) LSSettings.inst().getAppInfoForKey("SCREEN_RESOLTION", "{}");
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(str);
                            this.mScreenWidth = jSONObject2.optInt("width");
                            this.mScreenHeight = jSONObject2.optInt("height");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.SuperResolution", "triggerSRPredict", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
                if (this.mScreenWidth > 0 && this.mScreenHeight > 0) {
                    int iOptInt = jSONObject.optInt("width");
                    int iOptInt2 = jSONObject.optInt("height");
                    if (iOptInt > 0 && iOptInt2 > 0) {
                        int i = this.mSRMaxAlgorithumType;
                        if (i == 0) {
                            if (iOptInt * 2 > this.mScreenWidth || iOptInt2 * 2 > this.mScreenHeight) {
                                this.mEnableUseSR = 0;
                                return;
                            }
                        } else if (i == 4 && ((iOptInt * 3) / 2 > this.mScreenWidth || (iOptInt2 * 3) / 2 > this.mScreenHeight)) {
                            this.mEnableUseSR = 0;
                            return;
                        }
                    }
                }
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
                handler2.postDelayed(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.smartStrategy.SuperResolution.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        SuperResolution.this.addSRPredictTask(true);
                    }
                }, this.mFirstSRPredict * 1000);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void asyncSRPredictTask(boolean r25) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.strategy.smartStrategy.SuperResolution.asyncSRPredictTask(boolean):void");
    }

    public void asyncInitSR(final int i, final String str, final int i2, final int i3, final int i4) {
        if (this.mTextureRenderer == null) {
            return;
        }
        final EffectConfig effectConfig = new EffectConfig(1);
        effectConfig.setOpenSR(true);
        if (!this.mTextureRenderer.isEffectAvailable(effectConfig, 1)) {
            this.mThreadPoolApi.execute(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.smartStrategy.SuperResolution.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    Bundle bundle = new Bundle();
                    bundle.putInt("effect_type", 5);
                    bundle.putInt("action", 21);
                    bundle.putInt("srAlgType", i);
                    bundle.putInt("srMaxSizeWidth", i2);
                    bundle.putInt("srMaxSizeHeight", i3);
                    bundle.putString("kernelBinPath", str);
                    bundle.putString("oclModleName", "test");
                    bundle.putString("dspModleName", "test");
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bundle.putBoolean("srIsMaliSync", z);
                    VideoSurface videoSurfaceGenAvaiableSurface = SuperResolution.this.mTextureRenderer.genAvaiableSurface(effectConfig, 1);
                    if (videoSurfaceGenAvaiableSurface != null) {
                        videoSurfaceGenAvaiableSurface.setEffect(bundle);
                    }
                }
            });
        }
    }
}
