package com.bytedance.caijing.sdk.infra.base.api.container;

import android.content.Context;
import android.webkit.WebView;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IXBridgeHelper {

    public static final class DefaultImpls {
    }

    IJSBMethod getHostXBridge(String str, WebView webView, Context context);

    Map<String, Class<? extends Object>> getXBridgeMap();

    void invokeCJPayXBridge(Context context, String str, JSONObject jSONObject, IJSBCallback iJSBCallback);

    void registerMethod();
}
