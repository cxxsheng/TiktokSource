package com.bytedance.minigame.merge.netapi.apt.miniGame.service;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SetRankObj {
    public final JSONObject data;

    public final String paramErrMsg() {
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", this.data);
        return jSONObject;
    }

    public SetRankObj(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
