package com.ss.android.ugc.aweme.audio_metrics_api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@ABKey("audio_metrics_experiment_consume")
/* loaded from: classes36.dex */
public final class FeedAudioMetricsABSwitch {
    public static final FeedAudioMetricsABSwitch INSTANCE = new FeedAudioMetricsABSwitch();
    public static volatile JSONObject LIZ;

    public final int getMinDuration() {
        try {
            JSONObject jSONObjectLIZ = LIZ();
            if (jSONObjectLIZ != null) {
                return jSONObjectLIZ.optInt("min_duration");
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aud3.fee28", "gmindu", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public final JSONObject getParamsJSONObject() {
        try {
            JSONObject jSONObjectLIZ = LIZ();
            if (jSONObjectLIZ != null) {
                return jSONObjectLIZ.optJSONObject("audio_metrics_params");
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aud3.fee28", "gpjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final int getSamplingRate() {
        int iOptInt = -1;
        try {
            JSONObject jSONObjectLIZ = LIZ();
            if (jSONObjectLIZ != null) {
                iOptInt = jSONObjectLIZ.optInt("sampling_rate", -1);
                return iOptInt;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aud3.fee28", "gsam8rat", "java/lang/Exception", ProfileManager.VERSION);
        }
        return iOptInt;
    }

    public final boolean open() {
        JSONObject jSONObjectLIZ;
        try {
            JSONObject jSONObjectLIZ2 = LIZ();
            if (jSONObjectLIZ2 != null && jSONObjectLIZ2.optInt("audio_info_monitor_on") == 1 && (jSONObjectLIZ = LIZ()) != null) {
                if (jSONObjectLIZ.optJSONObject("audio_metrics_params") != null) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aud3.fee28", "op", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static JSONObject LIZ() {
        boolean z;
        JSONObject jSONObject;
        if (LIZ == null) {
            String stringValue = ABManager.getInstance().getStringValue(true, "audio_metrics_experiment_consume", 31744, "");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getExprVal(...)");
            if (stringValue.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                try {
                    jSONObject = new JSONObject(ABManager.getInstance().getStringValue(true, "audio_metrics_experiment_consume", 31744, ""));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aud3.fee28", "gjob", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = null;
                }
                LIZ = jSONObject;
            }
        }
        return LIZ;
    }
}
