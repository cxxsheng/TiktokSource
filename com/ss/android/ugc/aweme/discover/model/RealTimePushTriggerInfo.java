package com.ss.android.ugc.aweme.discover.model;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class RealTimePushTriggerInfo {
    public int insertPosition = -1;
    public String predictUUID;
    public JSONObject ptyAlgInfo;
    public String triggerSource;

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("insert_position", this.insertPosition);
        jSONObject.put("trigger_source", this.triggerSource);
        jSONObject.put("predict_uuid", this.predictUUID);
        jSONObject.put("pty_alg_info", this.ptyAlgInfo);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void LIZ(int i) {
        this.insertPosition = i;
    }

    public final void LIZIZ(String str) {
        this.predictUUID = str;
    }

    public final void LIZJ(String str) {
        this.triggerSource = str;
    }

    public final void setPtyAlgInfo(JSONObject jSONObject) {
        this.ptyAlgInfo = jSONObject;
    }
}
