package com.bytedance.sdk.openadsdk.playable;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.playable.PlayableJsBridge;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class PlayableAdJsBridge {
    public Context mContext;
    public Map<String, PlayableJsBridge.Function> mFunctions = new HashMap();

    public Set<String> getJsbFunctions() {
        return this.mFunctions.keySet();
    }

    private void initJsbFunctions() {
        this.mFunctions.put("playable_haptic_engine_supports", new PlayableJsBridge.Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableAdJsBridge.1
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                Context context = PlayableAdJsBridge.this.mContext;
                if (context != null) {
                    jSONObject2.put("result", SensorHub.supportsHaptics(context));
                }
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_haptic_engine_play", new PlayableJsBridge.Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableAdJsBridge.2
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) {
                if (PlayableAdJsBridge.this.mContext != null && jSONObject != null) {
                    SensorHub.playContinuousWithDuration(PlayableAdJsBridge.this.mContext, (long) (jSONObject.optDouble("duration", 0.0d) * 1000.0d), (int) (jSONObject.optDouble("intensity", 0.0d) * 255.0d));
                    return null;
                }
                return null;
            }
        });
        this.mFunctions.put("playable_haptic_engine_play_inner", new PlayableJsBridge.Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableAdJsBridge.3
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) {
                if (PlayableAdJsBridge.this.mContext != null && jSONObject != null) {
                    SensorHub.playWithInnerType(PlayableAdJsBridge.this.mContext, jSONObject.optInt("type"));
                    return null;
                }
                return null;
            }
        });
        this.mFunctions.put("playable_haptic_engine_stop", new PlayableJsBridge.Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableAdJsBridge.4
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) {
                Context context = PlayableAdJsBridge.this.mContext;
                if (context != null) {
                    SensorHub.shakeStop(context);
                    return null;
                }
                return null;
            }
        });
        this.mFunctions.put("playable_haptic_engine_pause", new PlayableJsBridge.Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableAdJsBridge.5
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) {
                Context context = PlayableAdJsBridge.this.mContext;
                if (context != null) {
                    SensorHub.shakePause(context);
                    return null;
                }
                return null;
            }
        });
        this.mFunctions.put("playable_haptic_engine_resume", new PlayableJsBridge.Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableAdJsBridge.6
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) {
                Context context = PlayableAdJsBridge.this.mContext;
                if (context != null) {
                    SensorHub.shakeResume(context);
                    return null;
                }
                return null;
            }
        });
    }

    public PlayableAdJsBridge(Context context) {
        this.mContext = context;
        initJsbFunctions();
    }

    public JSONObject invoke(String str, JSONObject jSONObject) {
        try {
            PlayableJsBridge.Function function = this.mFunctions.get(str);
            if (function == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            return function.invoke(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableAdJsBridge", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayableAdJsBridge", "invoke error", th);
            return null;
        }
    }
}
