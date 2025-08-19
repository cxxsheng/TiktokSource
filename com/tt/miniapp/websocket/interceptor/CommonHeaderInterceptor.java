package com.tt.miniapp.websocket.interceptor;

import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.util.ToolUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CommonHeaderInterceptor implements IWebSocketInterceptor {
    private final String buildRequestReferer(BdpAppContext bdpAppContext) {
        String appId = bdpAppContext.getAppInfo().getAppId();
        String version = bdpAppContext.getAppInfo().getVersion();
        StringBuilder sb = new StringBuilder();
        sb.append(AppbrandConstant.OpenApi.getInst().getRequestRefere());
        if (appId != null && version != null) {
            sb.append("?appid=");
            sb.append(appId);
            sb.append("&version=");
            sb.append(version);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "referer.toString()");
        return string;
    }

    public final String buildRequestUserAgent(BdpAppContext bdpAppContext) throws NumberFormatException {
        IBaseBundleVersionInfo currentVersionInfo;
        JsRuntimeService jsRuntimeService;
        BaseBundleModel baseBundle;
        if (bdpAppContext == null || (jsRuntimeService = (JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)) == null || (baseBundle = jsRuntimeService.getBaseBundle()) == null || (currentVersionInfo = baseBundle.getBaseBundleModel().getVersionInfo()) == null) {
            currentVersionInfo = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo();
        }
        String customUA = ToolUtils.getCustomUA(currentVersionInfo);
        Intrinsics.checkNotNullExpressionValue(customUA, "getCustomUA(info)");
        return customUA;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor
    public String interceptUrl(BdpAppContext bdpAppContext, String str, JSONObject jSONObject) {
        return IWebSocketInterceptor.DefaultImpls.interceptUrl(this, bdpAppContext, str, jSONObject);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor
    public JSONObject interceptHeader(BdpAppContext appContext, JSONObject jSONObject, JSONObject requestExtra) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(requestExtra, "requestExtra");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (true) {
            if (!itKeys.hasNext()) {
                break;
            }
            String next = itKeys.next();
            if (StringsKt__StringsJVMKt.equals(next, "referer", true)) {
                jSONObject.remove(next);
            }
            if (StringsKt__StringsJVMKt.equals(next, "User-Agent", true)) {
                jSONObject.remove(next);
            }
        }
        jSONObject.put("User-Agent", buildRequestUserAgent(appContext));
        jSONObject.put("Referer", buildRequestReferer(appContext));
        JSONArray jSONArrayOptJSONArray = requestExtra.optJSONArray("protocols");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(jSONArrayOptJSONArray.optString(0));
            int length = jSONArrayOptJSONArray.length();
            for (i = 1; i < length; i++) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(',');
                sb2.append(jSONArrayOptJSONArray.optString(i));
                sb.append(StringBuilderCache.release(sb2));
            }
            jSONObject.put("Sec-WebSocket-Protocol", sb);
        }
        return jSONObject;
    }
}
