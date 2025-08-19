package com.ss.android.download.api.clean;

import org.json.JSONObject;

/* loaded from: classes41.dex */
public interface IJsonable {
    void parse(JSONObject jSONObject);

    JSONObject toJson();
}
