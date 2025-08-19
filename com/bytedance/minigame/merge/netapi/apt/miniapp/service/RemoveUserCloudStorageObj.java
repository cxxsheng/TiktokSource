package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RemoveUserCloudStorageObj {
    public final String keyList;

    public final String paramErrMsg() {
        if (this.keyList.length() == 0) {
            return "keyList is empty!";
        }
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("keyList", this.keyList);
        return jSONObject;
    }

    public RemoveUserCloudStorageObj(String keyList) {
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        this.keyList = keyList;
    }
}
