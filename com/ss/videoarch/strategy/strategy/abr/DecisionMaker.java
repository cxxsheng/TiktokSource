package com.ss.videoarch.strategy.strategy.abr;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class DecisionMaker {

    public static class DecisionMakerInstance {
        public static final DecisionMaker mInstance = new DecisionMaker();
    }

    private native String nativeMakeDecision(String str);

    public static DecisionMaker getInstance() {
        return DecisionMakerInstance.mInstance;
    }

    public JSONObject makeDecision(JSONObject jSONObject) {
        String strNativeMakeDecision = nativeMakeDecision(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (strNativeMakeDecision != null && !strNativeMakeDecision.isEmpty()) {
            try {
                return new JSONObject(strNativeMakeDecision);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.vid8.str.str.abr.DecisionMaker", "makeDecision", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
        return null;
    }
}
