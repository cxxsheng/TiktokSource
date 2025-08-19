package com.bytedance.bdp.serviceapi.hostimpl.share;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ShareImCallbackInfo {
    public static final Companion Companion = new Companion();
    public String icon;
    public String name;
    public JSONObject shareData = new JSONObject();
    public String userId;

    public final String getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUserId() {
        return this.userId;
    }

    public String toString() {
        JSONObject jSONObject = this.shareData;
        if (jSONObject == null) {
            return "";
        }
        return String.valueOf(jSONObject);
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public static final class Companion {
        public final boolean isInviteChannel(JSONObject jSONObject) {
            if (jSONObject == null) {
                return false;
            }
            return Intrinsics.areEqual("invite", jSONObject.optString("channel"));
        }

        public final ShareImCallbackInfo praseData(JSONObject jSONObject) {
            if (jSONObject != null) {
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                    if (Intrinsics.areEqual("invite", jSONObject.optString("channel")) && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, 0);
                        return new ShareImCallbackInfo(jSONObject2.optString("icon"), jSONObject2.optString("name"), jSONObject2.optString("uid"));
                    }
                    return null;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.sha.sha92", "pra1d", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
            return null;
        }
    }

    public final String clipData(boolean z) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject = this.shareData;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null) {
            if (jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    if (!z) {
                        jSONObject2.remove("uid");
                    }
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("data", jSONArrayOptJSONArray);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            }
        }
        return null;
    }

    public ShareImCallbackInfo(String str, String str2, String str3) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", str2);
        jSONObject.put("icon", str);
        jSONObject.put("uid", str3);
        jSONArray.put(jSONObject);
        JSONObject jSONObject2 = this.shareData;
        if (jSONObject2 != null) {
            jSONObject2.put("data", jSONArray);
        }
        JSONObject jSONObject3 = this.shareData;
        if (jSONObject3 != null) {
            jSONObject3.put("channel", "invite");
        }
    }
}
