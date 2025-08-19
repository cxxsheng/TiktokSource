package com.bytedance.ttcjpaysdk.code.common.api;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IMiniAppAbility extends IHostAbility {

    public interface OpenCallback {
        void onFail(String str, String str2);

        void onSuccess();
    }

    String appendBdpTimeline(String str, JSONObject jSONObject);

    String launchHostProcess(String str);

    String launchHostStack(String str);

    void openMiniApp(Context context, String str, OpenCallback openCallback);

    void preloadAppProcess(String str);
}
