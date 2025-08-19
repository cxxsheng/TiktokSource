package com.bytedance.sdk.bridge.js.spec;

import X.C1517670pUI;
import X.C1517690pUK;
import X.C1517730pUO;
import X.InterfaceC1512130pLM;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.model.BridgeResult;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class JsbridgeEventHelper {
    public static final JsbridgeEventHelper INSTANCE = new JsbridgeEventHelper();
    public static final String TAG = "JsbridgeEventHelper";

    public enum Event {
        PAGE_STATE_CHANGE("page_status_change"),
        VISIBLE("visible"),
        INVISIBLE("invisible"),
        SHARE_RESULT("share_result"),
        BATTERY_LEVEL_CHANGE("batteryLevelChanged");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        Event(String str) {
            this.value = str;
        }
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "sendEvent(event: String, data: JSONObject?, webView: WebView)", imports = {}))
    public final boolean sendEvent(Event event, JSONObject jSONObject, WebView webView) {
        return sendEvent(event.getValue(), jSONObject, webView);
    }

    public final boolean sendEvent(String str, JSONObject jSONObject, WebView webView) {
        Logger logger = Logger.INSTANCE;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEvent ");
        sb.append(str);
        sb.append(' ');
        sb.append(String.valueOf(jSONObject));
        logger.d(str2, StringBuilderCache.release(sb));
        ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap = C1517690pUK.LIZ;
        if (C1517690pUK.LIZIZ(webView, webView.getUrl(), str)) {
            String str3 = C1517670pUI.LIZ;
            JSONObject json = BridgeResult.Companion.createSuccessResult(jSONObject, null).toJSON();
            String str4 = C1517670pUI.LIZ;
            C1517670pUI.LJI(str, json, C1517670pUI.LIZ(webView), true, null);
            return true;
        }
        return false;
    }

    public final boolean sendEvent(String str, JSONObject jSONObject, IWebView iWebView) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Logger logger = Logger.INSTANCE;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEvent ");
        sb.append(str);
        sb.append(' ');
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        logger.d(str2, StringBuilderCache.release(sb));
        ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap = C1517690pUK.LIZ;
        if (C1517690pUK.LIZIZ(iWebView, iWebView.getUrl(), str)) {
            String str3 = C1517670pUI.LIZ;
            C1517670pUI.LJI(str, BridgeResult.Companion.createSuccessResult(jSONObject, null).toJSON(), iWebView, true, null);
            return true;
        }
        return false;
    }

    public final void sendEvent(String str, JSONObject jSONObject, WebView webView, InterfaceC1512130pLM interfaceC1512130pLM) throws JSONException {
        Logger logger = Logger.INSTANCE;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEventV2 ");
        sb.append(str);
        sb.append(' ');
        sb.append(String.valueOf(jSONObject));
        logger.d(str2, StringBuilderCache.release(sb));
        ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap = C1517690pUK.LIZ;
        if (C1517690pUK.LIZIZ(webView, webView.getUrl(), str)) {
            String str3 = C1517670pUI.LIZ;
            C1517670pUI.LJI(str, BridgeResult.Companion.createSuccessResult(jSONObject, null).toJSON(), C1517670pUI.LIZ(webView), true, interfaceC1512130pLM);
        } else {
            if (interfaceC1512130pLM == null) {
                return;
            }
            interfaceC1512130pLM.LIZ();
        }
    }

    public final void sendEvent(String str, JSONObject jSONObject, IWebView iWebView, InterfaceC1512130pLM interfaceC1512130pLM) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Logger logger = Logger.INSTANCE;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEventV2 ");
        sb.append(str);
        sb.append(' ');
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        logger.d(str2, StringBuilderCache.release(sb));
        ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap = C1517690pUK.LIZ;
        if (C1517690pUK.LIZIZ(iWebView, iWebView.getUrl(), str)) {
            String str3 = C1517670pUI.LIZ;
            C1517670pUI.LJI(str, BridgeResult.Companion.createSuccessResult(jSONObject, null).toJSON(), iWebView, true, interfaceC1512130pLM);
        } else if (interfaceC1512130pLM != null) {
            interfaceC1512130pLM.LIZ();
        }
    }
}
