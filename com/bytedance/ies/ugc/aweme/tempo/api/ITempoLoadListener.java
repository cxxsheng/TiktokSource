package com.bytedance.ies.ugc.aweme.tempo.api;

import org.json.JSONObject;

/* loaded from: classes32.dex */
public interface ITempoLoadListener {
    void LIZ(JSONObject jSONObject);

    void onLoadFail();

    void onLoadFail(LoadResult loadResult);

    void onLoadSuccess(String str, LoadResult loadResult, JSONObject jSONObject);
}
