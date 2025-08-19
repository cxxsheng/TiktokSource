package com.bytedance.bdp.bdpbase.core.preload;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpAppPreloadListener {
    void onPreloadFinish(int i, String str, JSONObject jSONObject);

    void onPreloadPause(String str);

    void onPreloadProgress(int i);

    void onPreloadResume();

    void onPreloadStart();
}
