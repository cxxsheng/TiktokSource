package com.ss.android.ugc.aweme.live.settings;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes16.dex */
public class LiveSDKSettingResponse extends BaseResponse {

    @SerializedName("data")
    public JsonObject a;
    public JsonObject b;

    public final boolean LJJLIIIJLLLLLLLZ() {
        JsonObject jsonObject = this.b;
        if (jsonObject == null || !jsonObject.has("setting_version")) {
            return false;
        }
        return TextUtils.equals("v2", this.b.get("setting_version").getAsString());
    }

    public final void LJJLIIIJLJLI(String str) {
        JsonObject jsonObject;
        JsonObject jsonObject2 = this.a;
        if (jsonObject2 == null || !jsonObject2.has("_setting_extra")) {
            return;
        }
        try {
            JsonElement jsonElement = this.a.get("_setting_extra");
            if (jsonElement != null) {
                this.b = jsonElement.getAsJsonObject();
                if (!TextUtils.isEmpty(str) && (jsonObject = this.b) != null) {
                    jsonObject.addProperty("log_id", str);
                }
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.set1.liv517", "pre27", "java/lang/IllegalStateException", ProfileManager.VERSION);
            this.b = null;
        }
    }
}
