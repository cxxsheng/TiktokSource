package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CleanShareObj {
    public final long hostid;
    public String session;
    public final String sharetoken;

    public final String paramErrMsg() {
        if (this.sharetoken.length() == 0) {
            return "sharetoken is empty!";
        }
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("host_id", this.hostid);
        String str = this.session;
        if (str != null) {
            jSONObject.put("session", str);
        }
        jSONObject.put("share_token", this.sharetoken);
        return jSONObject;
    }

    public CleanShareObj(long j, String sharetoken) {
        Intrinsics.checkNotNullParameter(sharetoken, "sharetoken");
        this.hostid = j;
        this.sharetoken = sharetoken;
    }
}
