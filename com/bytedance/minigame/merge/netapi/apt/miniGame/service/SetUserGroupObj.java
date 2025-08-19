package com.bytedance.minigame.merge.netapi.apt.miniGame.service;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SetUserGroupObj {
    public String groupid;

    public final String paramErrMsg() {
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.groupid;
        if (str != null) {
            jSONObject.put("group_id", str);
        }
        return jSONObject;
    }
}
