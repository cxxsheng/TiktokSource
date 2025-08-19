package com.bytedance.ug.sdk.luckydog.api.view;

import X.InterfaceC1158220g8X;
import android.view.View;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public interface ILuckyLynxView {
    String getContainerId();

    View getRealView();

    void loadUrl(String str);

    void loadUrl(String str, Map<String, Object> map, InterfaceC1158220g8X interfaceC1158220g8X);

    void sendEvent(String str, JSONObject jSONObject);

    void updateData(Map<String, ? extends Object> map);
}
