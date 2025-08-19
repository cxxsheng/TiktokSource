package com.tt.miniapp.webbridge;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpApiOptAb;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.webview.NativeWebView;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.msg.MiniAppApiInvokeParam;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.util.JsonBuilder;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.SoftReference;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class WebComponentBridge {
    public static final boolean enablePublishIntercept;
    public static final List<String> mBridgedApi = Arrays.asList("getLocation", "getClipboardData");
    public static final List<String> publishEventAllowlist;
    public final IAsyncApiHandleScheduler mAsyncApiHandleExecutor = new IAsyncApiHandleScheduler() { // from class: com.tt.miniapp.webbridge.WebComponentBridge.2
        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler
        public void scheduleHandle(ApiInfoEntity apiInfoEntity, Runnable runnable) {
            BdpPool.postLogic(runnable);
        }
    };
    public SoftReference<NativeWebView> mSoftWebView;
    public int mWebViewId;

    static {
        boolean z = true;
        JSONObject settingsNonNull = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_WEBVIEW_AUTH});
        if (settingsNonNull.optInt(Settings.BdpWebViewAuth.ENABLE_PUBLISH_INTERCEPT.toString()) != 1) {
            z = false;
        }
        enablePublishIntercept = z;
        publishEventAllowlist = MiniAppSettingsHelper.optListString(settingsNonNull, Settings.BdpWebViewAuth.PUBLISH_EVENT_ALLOWLIST_NEW.toString());
    }

    public WebComponentBridge(NativeWebView nativeWebView) {
        if (nativeWebView != null) {
            this.mWebViewId = nativeWebView.getWebViewId();
            this.mSoftWebView = new SoftReference<>(nativeWebView);
        }
    }

    public final class WebBridgeAsyncApiCallbackExecutor implements IAsyncApiCallbackExecutor {
        public final int mCallbackId;

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor
        public void executeCallback(ApiCallbackData apiCallbackData) {
            if (DebugUtil.debug() && DebugUtil.DEBUGLOG) {
                BdpLogger.d("WebComponentBridge", "ApiService async callback:", apiCallbackData.toString());
            }
            if (BdpApiOptAb.isHitNoCallbackOpt(apiCallbackData.getApiName())) {
                return;
            }
            WebComponentBridge.this.callbackWebView(this.mCallbackId, apiCallbackData.toString());
        }

        public WebBridgeAsyncApiCallbackExecutor(String str, int i) {
            this.mCallbackId = i;
        }
    }

    public void callbackWebView(int i, String str) {
        if (DebugUtil.debug() && DebugUtil.DEBUGLOG) {
            BdpLogger.d("WebComponentBridge", "invokeHandlerForBridgeH5 webViewId ", Integer.valueOf(this.mWebViewId), " callbackId ", Integer.valueOf(i), " msg ", str);
        }
        final WebView webView = this.mSoftWebView.get().getWebView();
        if (webView == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttJSBridgeH5.invokeHandlerForBridgeH5(");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(str);
        sb.append(")");
        final String strRelease = StringBuilderCache.release(sb);
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.webbridge.WebComponentBridge.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                webView.evaluateJavascript(strRelease, null);
            }
        });
    }

    @JavascriptInterface
    public String invoke(String str, String str2, int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("WebComponentBridge", "invoke native webView event---", str);
        }
        SoftReference<NativeWebView> softReference = this.mSoftWebView;
        if (softReference != null && softReference.get() != null) {
            NativeWebView nativeWebView = this.mSoftWebView.get();
            InnerEventHelper.mpInvokeWebViewComponentUnSafeApi(nativeWebView.getMiniAppContext(), "invoke", "", str);
            if ("reload".equals(str)) {
                nativeWebView.reloadErrorUrl();
            } else if (mBridgedApi.contains(str)) {
                return doInvoke(str, str2, i, nativeWebView);
            }
        }
        return "";
    }

    @JavascriptInterface
    public String publish(String str, String str2, int[] iArr) {
        List<String> list;
        SoftReference<NativeWebView> softReference = this.mSoftWebView;
        if (softReference != null && softReference.get() != null) {
            NativeWebView nativeWebView = this.mSoftWebView.get();
            InnerEventHelper.mpInvokeWebViewComponentUnSafeApi(nativeWebView.getMiniAppContext(), "publish", "", str);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("WebComponentBridge", " publish event ", str, " param ", str2, " webviewIds ", iArr);
            }
            if (enablePublishIntercept && (list = publishEventAllowlist) != null && !list.contains(str)) {
                BdpLogger.e("WebComponentBridge", "intercept illegal event: ", str);
                return null;
            }
            ((JsRuntimeService) nativeWebView.getMiniAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore(str, str2, this.mWebViewId);
        }
        return null;
    }

    private String doInvoke(String str, final String str2, int i, NativeWebView nativeWebView) {
        if (DebugUtil.debug() && DebugUtil.DEBUGLOG) {
            BdpLogger.d("WebComponentBridge", "invoke event", str, "param", str2, "callbackId", Integer.valueOf(i));
        }
        MiniAppApiInvokeParam miniAppApiInvokeParam = new MiniAppApiInvokeParam(new Callable<JSONObject>() { // from class: com.tt.miniapp.webbridge.WebComponentBridge.1
            @Override // java.util.concurrent.Callable
            public JSONObject call() {
                JsonBuilder jsonBuilder = new JsonBuilder(str2);
                jsonBuilder.put("webViewId", Integer.valueOf(WebComponentBridge.this.mWebViewId));
                return jsonBuilder.build();
            }
        });
        IApiRuntime apiRuntime = ((CpApiService) nativeWebView.getMiniAppContext().getService(CpApiService.class)).getApiRuntime();
        ApiInvokeInfo.Builder builderCreate = ApiInvokeInfo.Builder.create(apiRuntime, str, miniAppApiInvokeParam);
        builderCreate.asyncApiConfig(this.mAsyncApiHandleExecutor, new WebBridgeAsyncApiCallbackExecutor(str, i));
        ApiInvokeResult apiInvokeResultHandleApiInvoke = apiRuntime.handleApiInvoke(builderCreate.build());
        if (apiInvokeResultHandleApiInvoke.isHandle()) {
            ApiCallbackData syncApiCallbackData = apiInvokeResultHandleApiInvoke.getSyncApiCallbackData();
            if (syncApiCallbackData == null) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("WebComponentBridge", "ApiService handle asyncEvent:", str);
                }
                return CharacterUtils.empty();
            }
            String string = syncApiCallbackData.toString();
            if (DebugUtil.debug() && DebugUtil.DEBUGLOG) {
                BdpLogger.d("WebComponentBridge", "ApiService handle syncEvent:", str, "result:", string);
            }
            return string;
        }
        return ApiCallbackData.Builder.createFail(str, "api is not exist", 0).build().toString();
    }
}
