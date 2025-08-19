package com.tt.miniapphost.appbase.listener;

import org.json.JSONObject;

/* loaded from: classes42.dex */
public interface MiniAppPreloadStateListener {
    void onConfigDecodeSuccess(JSONObject jSONObject);

    void onPreloadCancel(String str);

    void onPreloadFail(String str, String str2);

    void onPreloadFinish(String str);

    void onPreloadProgress(String str, int i);

    void onPreloadResume(String str);

    void onPreloadStart(String str);

    void onPreloadStop(String str);
}
