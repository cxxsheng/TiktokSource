package com.bytedance.bdp.serviceapi.hostimpl.aweme;

import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface RequestAuthInfoListener {
    void onFail(String str, String str2);

    void onSuccess(JSONObject jSONObject);
}
