package com.bytedance.ug.sdk.luckydog.api.depend;

import android.app.Activity;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface ILuckyDogAdapterCatConfig {
    String getCurrentLuckyCatUrl(Activity activity);

    void sendEventToLuckyCatWebView(String str, JSONObject jSONObject);

    void sendEventToLynxView(String str, JSONObject jSONObject);
}
