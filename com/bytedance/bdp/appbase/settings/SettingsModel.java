package com.bytedance.bdp.appbase.settings;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SettingsModel {
    public static final Companion Companion = new Companion();
    public final String ctxInfo;
    public final long lastUpdateTime;
    public String message;
    public String reqFrom;
    public final JSONObject settings;
    public final long settingsTime;
    public final JSONObject vidInfo;

    public final SettingsModel copy(long j, String ctxInfo, JSONObject settings, JSONObject vidInfo, long j2) {
        Intrinsics.checkNotNullParameter(ctxInfo, "ctxInfo");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(vidInfo, "vidInfo");
        return new SettingsModel(j, ctxInfo, settings, vidInfo, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SettingsModel)) {
            return false;
        }
        SettingsModel settingsModel = (SettingsModel) obj;
        return this.lastUpdateTime == settingsModel.lastUpdateTime && Intrinsics.areEqual(this.ctxInfo, settingsModel.ctxInfo) && Intrinsics.areEqual(this.settings, settingsModel.settings) && Intrinsics.areEqual(this.vidInfo, settingsModel.vidInfo) && this.settingsTime == settingsModel.settingsTime;
    }

    public int hashCode() {
        long j = this.lastUpdateTime;
        int iHashCode = ((((((((int) (j ^ (j >>> 32))) * 31) + this.ctxInfo.hashCode()) * 31) + this.settings.hashCode()) * 31) + this.vidInfo.hashCode()) * 31;
        long j2 = this.settingsTime;
        return iHashCode + ((int) ((j2 >>> 32) ^ j2));
    }

    public final String getCtxInfo() {
        return this.ctxInfo;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getReqFrom() {
        return this.reqFrom;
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

    public String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJson());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJson().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final boolean isSettingsValid() {
        if (System.currentTimeMillis() - this.lastUpdateTime < 3600000) {
            return true;
        }
        return false;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("update_time", this.lastUpdateTime);
            jSONObject.put("vid_info", this.vidInfo);
            jSONObject.put("ctx_info", this.ctxInfo);
            jSONObject.put("settings_time", this.settingsTime);
            jSONObject.put("settings_json", this.settings);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.set39", "tj", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("SettingsModel", "toJson", e);
            return jSONObject;
        }
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setReqFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reqFrom = str;
    }

    public static final class Companion {
        public static SettingsModel LIZ(JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
            long jOptLong = data.optLong("update_time");
            JSONObject jSONObjectOptJSONObject = data.optJSONObject("vid_info");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            String strOptString = data.optString("ctx_info");
            if (strOptString == null) {
                strOptString = "";
            }
            long jOptLong2 = data.optLong("settings_time");
            JSONObject jSONObjectOptJSONObject2 = data.optJSONObject("settings_json");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            return new SettingsModel(jOptLong, strOptString, jSONObjectOptJSONObject2, jSONObjectOptJSONObject, jOptLong2);
        }

        public final SettingsModel toSettingsModel(String str) {
            boolean z;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return null;
            }
            try {
                return LIZ(new JSONObject(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.set29", "tset1mod", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.i("SettingsModel", str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                BdpLogger.e("SettingsModel", "toSettingsModel", e);
                return null;
            }
        }
    }

    public SettingsModel(long j, String ctxInfo, JSONObject settings, JSONObject vidInfo, long j2) {
        Intrinsics.checkNotNullParameter(ctxInfo, "ctxInfo");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(vidInfo, "vidInfo");
        this.lastUpdateTime = j;
        this.ctxInfo = ctxInfo;
        this.settings = settings;
        this.vidInfo = vidInfo;
        this.settingsTime = j2;
        this.reqFrom = "unknown";
    }
}
