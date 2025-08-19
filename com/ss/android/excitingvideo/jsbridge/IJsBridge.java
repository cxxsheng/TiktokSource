package com.ss.android.excitingvideo.jsbridge;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface IJsBridge {
    Context getContext();

    void invokeJsCallback(JSONObject jSONObject);

    void sendJsEvent(String str, JSONObject jSONObject);
}
