package com.bytedance.minigame.merge.netapi.apt.interactgame.service;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class GetPreSignedUrlObj {
    public final String action;
    public final List<String> cloudPaths;

    public final String paramErrMsg() {
        if (this.action.length() == 0) {
            return "action is empty!";
        }
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        List<String> list = this.cloudPaths;
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("cloudPaths", jSONArray);
        jSONObject.put("action", this.action);
        return jSONObject;
    }

    public GetPreSignedUrlObj(List<String> cloudPaths, String action) {
        Intrinsics.checkNotNullParameter(cloudPaths, "cloudPaths");
        Intrinsics.checkNotNullParameter(action, "action");
        this.cloudPaths = cloudPaths;
        this.action = action;
    }
}
