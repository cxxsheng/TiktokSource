package com.bytedance.caijing.sdk.biz.redpacket.api;

import org.json.JSONObject;

/* loaded from: classes42.dex */
public interface CJFaceLiveListener {
    void onFaceDateFailed();

    void onFaceRequestFailed(String str, String str2);

    void onFaceRequestStart();

    void onFaceRequestSuccess(JSONObject jSONObject);
}
