package com.ss.avframework.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.INodeListener;
import com.ss.videoarch.strategy.LiveStrategyManager;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NodeOptimizedTools implements INodeListener {
    public static final Object mFence = new Object();
    public static NodeOptimizedTools mInstance;
    public JSONObject mStrategynodeOptimizerInfos;
    public CountDownLatch mCountDownLatch = new CountDownLatch(1);
    public long mBeginWaitStrategyTime = 0;
    public long mEndWaitStrategyTime = 0;
    public long mWaitStrategyCallbackMs = 0;
    public boolean mStrategyTimeout = false;

    public static NodeOptimizedTools getInstance() {
        if (mInstance == null) {
            synchronized (mFence) {
                if (mInstance == null) {
                    mInstance = new NodeOptimizedTools();
                }
            }
        }
        return mInstance;
    }

    @Override // com.ss.videoarch.strategy.INodeListener
    public void onMessage(JSONObject jSONObject) {
        if (!this.mStrategyTimeout) {
            this.mEndWaitStrategyTime = System.currentTimeMillis();
            this.mStrategynodeOptimizerInfos = jSONObject;
            CountDownLatch countDownLatch = this.mCountDownLatch;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    public static String getOptimizedUrl(String str, String str2) {
        return getInstance().getOptimizedUrlWithHostAndUrl(str, str2);
    }

    private String getOptimizedUrlWithHostAndUrl(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("host", str);
            jSONObject.put("stream_session_vv_id", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ut.NodeOptimizedTools", "getOptimizedUrlWithHostAndUrl", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONObject jSONObject2 = (JSONObject) LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(1, 13, null, jSONObject);
        this.mStrategynodeOptimizerInfos = jSONObject2;
        if (jSONObject2 != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        }
        return "{}";
    }
}
