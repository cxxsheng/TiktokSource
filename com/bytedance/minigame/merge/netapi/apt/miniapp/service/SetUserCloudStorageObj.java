package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SetUserCloudStorageObj {
    public final String kVDataList;

    public final String paramErrMsg() {
        if (this.kVDataList.length() == 0) {
            return "kVDataList is empty!";
        }
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("KVDataList", this.kVDataList);
        return jSONObject;
    }

    public SetUserCloudStorageObj(String kVDataList) {
        Intrinsics.checkNotNullParameter(kVDataList, "kVDataList");
        this.kVDataList = kVDataList;
    }
}
