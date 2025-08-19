package com.bytedance.unisus.uniservice.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnisusSettingsModel {
    public static final Companion Companion = new Companion();
    public static final UnisusSettingsModel EMPTY = new UnisusSettingsModel(new JSONObject(), 0, new JSONObject());
    public final JSONObject settings;
    public final long settingsTime;
    public final JSONObject vidInfo;

    public static final class Companion {
        public final UnisusSettingsModel getEMPTY() {
            return UnisusSettingsModel.EMPTY;
        }

        public final UnisusSettingsModel parse(String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                long jOptLong = jSONObject.optLong("settings_version", 0L);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("vid_info");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                return new UnisusSettingsModel(jSONObjectOptJSONObject, jOptLong, jSONObjectOptJSONObject2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.set1.UnisusSettingsModel$Companion", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                return getEMPTY();
            }
        }
    }

    public final JSONObject getSettings() {
        return this.settings;
    }

    public final long getSettingsTime() {
        return this.settingsTime;
    }

    public final JSONObject getVidInfo() {
        return this.vidInfo;
    }

    public UnisusSettingsModel(JSONObject jSONObject, long j, JSONObject jSONObject2) {
        this.settings = jSONObject;
        this.settingsTime = j;
        this.vidInfo = jSONObject2;
    }
}
