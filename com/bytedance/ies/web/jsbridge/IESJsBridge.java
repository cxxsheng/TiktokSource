package com.bytedance.ies.web.jsbridge;

import O.O;
import X.C0W73;
import X.C1519890pXs;
import X.C817950Vw6;
import X.InterfaceC1506280pBv;
import X.InterfaceC1519880pXr;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.ies.web.jsbridge.hook.ISendMsgHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class IESJsBridge implements InterfaceC1506280pBv {
    public boolean disablePermissionCheck;
    public ISendMsgHook hook;
    public String mBridgeScheme;
    public Handler mHandler;
    public List<String> mProtectedFunc;
    public InterfaceC1519880pXr mProtectedFuncHandler;
    public List<String> mPublicFunc;
    public List<String> mSafeHost;
    public WebView mWebView;
    public String fetchQueueMethodName = "_fetchQueue";
    public String handleMessageMethod = "_handleMessageFromToutiao";
    public String jsbridge = "javascript:ToutiaoJSBridge";
    public Map<String, IJavaMethod> mRegisterMethod = new ConcurrentHashMap();

    public IESJsBridge disablePermissionCheck() {
        this.disablePermissionCheck = true;
        return this;
    }

    public String getFetchQueueMethodName() {
        return this.fetchQueueMethodName;
    }

    public String getHandleMessageMethod() {
        return this.handleMessageMethod;
    }

    public String getJsBridge() {
        return this.jsbridge;
    }

    public List<String> getProtectedFunc() {
        return this.mProtectedFunc;
    }

    public List<String> getPublicFunc() {
        return this.mPublicFunc;
    }

    public List<String> getSafeHost() {
        return this.mSafeHost;
    }

    public WebView getWebView() {
        return this.mWebView;
    }

    public void onDestroy() {
        this.mWebView = null;
        Handler handler = this.mHandler;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
        this.mProtectedFuncHandler = null;
        this.mRegisterMethod = null;
    }

    private void tryInitWebView() {
        WebView webView = this.mWebView;
        if ((webView instanceof C0W73) && !((C0W73) webView).a) {
            webView.setWebChromeClient(new WebChromeClient());
        }
        try {
            this.mWebView.getSettings().setJavaScriptEnabled(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESJsBridge", "tryInitWebView", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public IESJsBridge setBridgeScheme(String str) {
        this.mBridgeScheme = str;
        return this;
    }

    public void setFetchQueueMethodName(String str) {
        this.fetchQueueMethodName = str;
    }

    public void setHandleMessageMethod(String str) {
        this.handleMessageMethod = str;
    }

    public void setHook(ISendMsgHook iSendMsgHook) {
        this.hook = iSendMsgHook;
    }

    public void setJsBridge(String str) {
        this.jsbridge = str;
    }

    public IESJsBridge setProtectedFunc(List<String> list) {
        this.mProtectedFunc = list;
        return this;
    }

    public IESJsBridge setProtectedFuncHandler(InterfaceC1519880pXr interfaceC1519880pXr) {
        this.mProtectedFuncHandler = interfaceC1519880pXr;
        return this;
    }

    public IESJsBridge setPublicFunc(List<String> list) {
        this.mPublicFunc = list;
        return this;
    }

    public IESJsBridge setSafeHost(List<String> list) {
        this.mSafeHost = list;
        return this;
    }

    public static IESJsBridge create(WebView webView) {
        return new IESJsBridge(webView);
    }

    public IESJsBridge setWebChromeClient(WebChromeClient webChromeClient) {
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.setWebChromeClient(webChromeClient);
        }
        return this;
    }

    public IESJsBridge setWebView(WebView webView) {
        this.mWebView = webView;
        if (webView != null) {
            tryInitWebView();
        }
        return this;
    }

    private boolean isFuncProtected(String str) {
        List<String> list = this.mProtectedFunc;
        if (list != null && list.contains(str)) {
            return true;
        }
        return false;
    }

    private boolean isFuncPublic(String str) {
        List<String> list = this.mPublicFunc;
        if (list != null && list.contains(str)) {
            return true;
        }
        return false;
    }

    public boolean isHttpUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            return false;
        }
        return true;
    }

    public IESJsBridge setWebViewClient(WebViewClient webViewClient) throws JSONException {
        WebView webView = this.mWebView;
        if (webView == null) {
            return this;
        }
        if (webViewClient instanceof C817950Vw6) {
            ((C817950Vw6) webViewClient).LIZ = this;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, webViewClient);
        return this;
    }

    public IESJsBridge(WebView webView) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0ac7
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    Object obj = message.obj;
                    if (obj instanceof JsMsg) {
                        this.r.handleJsMsg((JsMsg) obj);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "IESJsBridge_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mWebView = webView;
        if (webView != null) {
            tryInitWebView();
        }
    }

    private void sendJsMessage(JSONObject jSONObject) {
        WebView webView;
        if (jSONObject != null && (webView = getWebView()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getJsBridge());
            sb.append(".");
            sb.append(getHandleMessageMethod());
            sb.append("(");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            sb.append(")");
            C1519890pXs.LIZ(webView, StringBuilderCache.release(sb));
        }
    }

    public boolean checkJsEventEnable(final ValueCallback<Boolean> valueCallback) {
        if (getWebView() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getJsBridge());
            sb.append(".");
            sb.append(getHandleMessageMethod());
            sb.append("()");
            this.mWebView.evaluateJavascript(StringBuilderCache.release(sb), new ValueCallback<String>() { // from class: X.0Ib4
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str) {
                    if ("true".equals(str)) {
                        valueCallback.onReceiveValue(Boolean.TRUE);
                    } else {
                        valueCallback.onReceiveValue(Boolean.FALSE);
                    }
                }
            });
            return true;
        }
        return false;
    }

    public boolean invokeJavaMethod(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.mBridgeScheme)) {
            return false;
        }
        if (!this.mBridgeScheme.equals(Uri.parse(str).getScheme().toLowerCase()) || !checkBridgeSchema(str)) {
            return false;
        }
        return true;
    }

    public boolean checkBridgeSchema(String str) {
        WebView webView;
        final String url;
        if (str == null || !str.startsWith(this.mBridgeScheme)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mBridgeScheme);
        sb.append("://dispatch_message/");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.mBridgeScheme);
        sb2.append("://private/setresult/");
        String strRelease2 = StringBuilderCache.release(sb2);
        try {
            webView = getWebView();
            url = webView.getUrl();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESJsBridge", "checkBridgeSchema", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (str.equals(strRelease)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(getJsBridge());
            sb3.append(".");
            sb3.append(getFetchQueueMethodName());
            sb3.append("()");
            webView.evaluateJavascript(StringBuilderCache.release(sb3), new ValueCallback<String>() { // from class: X.0pXq
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str2) {
                    this.LIZIZ.parseJsonValueEncodedMsgQueue(str2, url);
                }
            });
            return true;
        }
        if (!str.startsWith(strRelease2)) {
            return false;
        }
        return true;
    }

    public void handleJsMsg(JsMsg jsMsg) throws JSONException {
        Map<String, IJavaMethod> map;
        WebView webView = getWebView();
        if (webView != null && jsMsg != null && TextUtils.equals("call", jsMsg.type) && (map = this.mRegisterMethod) != null && !map.isEmpty()) {
            if (!checkJsBridgePermission(jsMsg, webView.getUrl())) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", -1);
                    if (!TextUtils.isEmpty(jsMsg.iFrameUrl)) {
                        invokeJsCallbackToIFrame(jsMsg.iFrameUrl, jsMsg.callback_id, jSONObject);
                        return;
                    } else {
                        invokeJsCallback(jsMsg.callback_id, jSONObject);
                        return;
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESJsBridge", "handleJsMsg", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                IJavaMethod iJavaMethod = this.mRegisterMethod.get(jsMsg.func);
                if (iJavaMethod != null) {
                    iJavaMethod.call(jsMsg, jSONObject2);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.web.j.IESJsBridge", "handleJsMsg", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (jsMsg.needCallback) {
                if (!TextUtils.isEmpty(jsMsg.iFrameUrl)) {
                    invokeJsCallbackToIFrame(jsMsg.iFrameUrl, jsMsg.callback_id, jSONObject2);
                } else {
                    invokeJsCallback(jsMsg.callback_id, jSONObject2);
                }
            }
        }
    }

    public boolean isSafeHost(String str) {
        String host;
        List<String> list;
        int iIndexOf;
        if (!isHttpUrl(str)) {
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 27 || (iIndexOf = str.indexOf(92)) == -1) {
                host = Uri.parse(str).getHost();
            } else {
                host = Uri.parse(str.substring(0, iIndexOf)).getHost();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESJsBridge", "issafhos", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (host == null || (list = this.mSafeHost) == null || list.isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.mSafeHost.size(); i++) {
            String str2 = this.mSafeHost.get(i);
            if (!host.equals(str2)) {
                if (host.endsWith('.' + str2)) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public IESJsBridge registerJavaMethod(String str, IJavaMethod iJavaMethod) {
        if (!TextUtils.isEmpty(str) && iJavaMethod != null) {
            this.mRegisterMethod.put(str, iJavaMethod);
        }
        return this;
    }

    private void parseBase64EncodedMsgQueue(String str, String str2) {
        try {
            parseMsgQueue(new String(Base64.decode(str, 2)), str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESJsBridge", "pabas2enc3msqu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public boolean checkJsBridgePermission(JsMsg jsMsg, String str) {
        if (!this.disablePermissionCheck && !isSafeHost(str) && !isFuncPublic(jsMsg.func) && !isFuncProtected(jsMsg.func)) {
            return false;
        }
        return true;
    }

    public void invokeJsCallback(String str, JSONObject jSONObject) throws JSONException {
        ISendMsgHook iSendMsgHook = this.hook;
        if (iSendMsgHook != null && iSendMsgHook.beforeSendJsMsg(str, jSONObject, 1) != null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            sendJsMessage(jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESJsBridge", "inv1jscal1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void invokeJsMethod(String str, String... strArr) {
        StringBuilder sb = new StringBuilder("javascript:");
        sb.append(str);
        sb.append("(");
        if (strArr != null) {
            for (int i = 0; i < strArr.length; i++) {
                sb.append(strArr[0]);
                if (i < strArr.length - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        sb.append(")");
        if (this.mWebView != null) {
            C1519890pXs.LIZ(this.mWebView, sb.toString());
        }
    }

    public void parseJsonValueEncodedMsgQueue(String str, String str2) {
        try {
            parseMsgQueue(new JSONObject(O.C("{a=", str, "}")).optString("a", ""), str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESJsBridge", "pajvaenc3msqu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public void sendJsEvent(String str, JSONObject jSONObject) throws JSONException {
        ISendMsgHook iSendMsgHook = this.hook;
        if (iSendMsgHook != null && iSendMsgHook.beforeSendJsMsg(str, jSONObject, 2) != null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "event");
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            sendJsMessage(jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESJsBridge", "senjse", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void sendJsMessageToIFrame(JSONObject jSONObject, String str) {
        WebView webView;
        if (jSONObject != null && (webView = getWebView()) != null) {
            C1519890pXs.LIZ(webView, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str).getBytes(), 2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), Base64.encodeToString(str.getBytes(), 2)));
        }
    }

    private void parseMsgQueue(String str, String str2) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                JsMsg jsMsg = new JsMsg();
                jsMsg.type = JSONObjectProtectorUtils.getString(jSONObject, "__msg_type");
                String url = null;
                jsMsg.callback_id = jSONObject.optString("__callback_id", null);
                jsMsg.func = jSONObject.optString("func");
                jsMsg.params = jSONObject.optJSONObject("params");
                jsMsg.version = jSONObject.optInt("JSSDK");
                jsMsg.LIZ = jSONObject.optString("namespace");
                jsMsg.iFrameUrl = jSONObject.optString("__iframe_url");
                jsMsg.LIZIZ = str2;
                if (!TextUtils.isEmpty(jsMsg.type) && !TextUtils.isEmpty(jsMsg.func)) {
                    InterfaceC1519880pXr interfaceC1519880pXr = this.mProtectedFuncHandler;
                    if (interfaceC1519880pXr != null && interfaceC1519880pXr.needUpdateConfig(jsMsg)) {
                        JSONObject jSONObject2 = new JSONObject();
                        WebView webView = getWebView();
                        if (webView != null) {
                            url = webView.getUrl();
                        }
                        this.mProtectedFuncHandler.updateProtectedFunc(jsMsg, jSONObject2, url, this);
                        return;
                    }
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = jsMsg;
                    this.mHandler.sendMessage(messageObtain);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESJsBridge", "pamsqu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1506280pBv
    public void onUpdate(List<String> list, JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        this.mProtectedFunc = list;
        if (!TextUtils.isEmpty(jsMsg.iFrameUrl)) {
            invokeJsCallbackToIFrame(jsMsg.iFrameUrl, jsMsg.callback_id, jSONObject);
        } else {
            invokeJsCallback(jsMsg.callback_id, jSONObject);
        }
    }

    public void invokeJsCallbackToIFrame(String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str2);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            sendJsMessageToIFrame(jSONObject2, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESJsBridge", "invokeJsCallbackToIFrame", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
