package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UserTotalInfoObj {
    public final String ttcode;
    public final boolean withPhoneNumber;

    public final String paramErrMsg() {
        if (this.ttcode.length() == 0) {
            return "ttcode is empty!";
        }
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ttcode", this.ttcode);
        jSONObject.put("withPhoneNumber", this.withPhoneNumber);
        return jSONObject;
    }

    public UserTotalInfoObj(String ttcode, boolean z) {
        Intrinsics.checkNotNullParameter(ttcode, "ttcode");
        this.ttcode = ttcode;
        this.withPhoneNumber = z;
    }
}
