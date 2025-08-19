package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class SubscribeShowObj {
    public final List<String> tplids;

    public final String paramErrMsg() {
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        List<String> list = this.tplids;
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("tpl_ids", jSONArray);
        return jSONObject;
    }

    public SubscribeShowObj(List<String> tplids) {
        Intrinsics.checkNotNullParameter(tplids, "tplids");
        this.tplids = tplids;
    }
}
