package com.ss.videoarch.strategy.strategy.smartStrategy;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import com.ss.videoarch.strategy.strategy.abr.DecisionMaker;
import com.ss.videoarch.strategy.strategy.smartStrategy.ABRSwitchStrategy;
import com.ss.videoarch.strategy.utils.smartStrategy.PitayaWrapper;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ABRSwitchStrategy extends BaseSmartStrategy {
    public static volatile ABRSwitchStrategy sInstance;
    public boolean mPitayaReady;

    public ABRSwitchStrategy() {
        this.mStrategyName = "live_stream_strategy_abr_predict_bitrate";
        this.mProjectKey = "2";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_abr_predict_bitrate";
            strategyConfigInfo.mDefaultInputFeatureList = new JSONArray().put("PLAY-BitrateList");
        }
    }

    public static ABRSwitchStrategy inst() {
        if (sInstance == null) {
            synchronized (ABRSwitchStrategy.class) {
                if (sInstance == null) {
                    sInstance = new ABRSwitchStrategy();
                }
            }
        }
        return sInstance;
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runLocalStrategy(JSONObject jSONObject) {
        return runABRStrategy(jSONObject);
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runSmartStrategy(JSONObject jSONObject) {
        return runABRStrategy(jSONObject);
    }

    public JSONObject runABRStrategy(JSONObject jSONObject) {
        this.mPitayaReady = PitayaWrapper.inst().getPtyInitResult();
        return DecisionMaker.getInstance().makeDecision(jSONObject);
    }

    private String runPitayaStrategy(String str, String str2) {
        JSONObject jSONObject;
        if (!this.mPitayaReady) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str2);
            if (str == null) {
                str = this.mStrategyName;
            }
            final JSONObject[] jSONObjectArr = {null};
            if (!PitayaWrapper.inst().runPtyPacket(str, jSONObject2, new PTYTaskResultCallback() { // from class: X.0Gxs
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public final void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                    ABRSwitchStrategy.lambda$runPitayaStrategy$0(jSONObjectArr, z, pTYError, pTYTaskData, pTYPackageInfo);
                }
            }) || (jSONObject = jSONObjectArr[0]) == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.abr3", "rupistr3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static /* synthetic */ void lambda$runPitayaStrategy$0(JSONObject[] jSONObjectArr, boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
        if (pTYTaskData != null) {
            jSONObjectArr[0] = pTYTaskData.getParams();
        }
    }
}
