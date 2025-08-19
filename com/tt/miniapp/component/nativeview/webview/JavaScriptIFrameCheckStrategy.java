package com.tt.miniapp.component.nativeview.webview;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.util.AssetsIoUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class JavaScriptIFrameCheckStrategy implements IFrameCheckStrategy {
    public static final Companion Companion = new Companion();
    public static volatile String iFrameChecker;
    public final BdpAppContext appContext;
    public final WebViewDomainInterceptor domainInterceptor;
    public final WebView webView;

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getIFrameChecker$annotations() {
        }
    }

    public final WebView getWebView() {
        return this.webView;
    }

    @Override // com.tt.miniapp.component.nativeview.webview.IFrameCheckStrategy
    public void doOnInit() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("IFrameCheckStrategy_JavaScript", "doOnInit, addJavaScriptInterface");
        }
        this.webView.addJavascriptInterface(new Object() { // from class: com.tt.miniapp.component.nativeview.webview.JavaScriptIFrameCheckStrategy.doOnInit.1
            @JavascriptInterface
            public final void checkIFrameSrc(String str) {
                if (str != null) {
                    JavaScriptIFrameCheckStrategy.this.resolveSubFrameSrc(str);
                }
            }
        }, "ttWebBridge");
    }

    public final void checkSubFrameUrl() {
        if (iFrameChecker == null) {
            BdpLogger.i("IFrameCheckStrategy_JavaScript", "check script is null, load from assets");
            iFrameChecker = AssetsIoUtil.getFromAssets(this.webView.getContext().getApplicationContext(), "checkIFrame.js");
        }
        String str = iFrameChecker;
        if (str != null) {
            this.webView.evaluateJavascript(str, new ValueCallback() { // from class: com.tt.miniapp.component.nativeview.webview.JavaScriptIFrameCheckStrategy.checkSubFrameUrl.1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("eval check iFrame script result:");
                    sb.append(str2);
                    BdpLogger.i("IFrameCheckStrategy_JavaScript", StringBuilderCache.release(sb));
                }
            });
        }
    }

    public final void resolveSubFrameSrc(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            if (length < 1) {
                return;
            }
            int i = 0;
            do {
                String url = jSONArray.optString(i);
                if (!TextUtils.isEmpty(url)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resolve iframe,do domain check. url : ");
                    sb.append(url);
                    BdpLogger.i("IFrameCheckStrategy_JavaScript", StringBuilderCache.release(sb));
                    WebViewDomainInterceptor webViewDomainInterceptor = this.domainInterceptor;
                    Intrinsics.checkNotNullExpressionValue(url, "url");
                    if (webViewDomainInterceptor.interceptUrl(url, true)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("iframe domain check block! url : ");
                        sb2.append(url);
                        BdpLogger.i("IFrameCheckStrategy_JavaScript", StringBuilderCache.release(sb2));
                        Event.Builder builder = Event.builder("mp_iframe_domain_intercept", this.appContext, null, null);
                        builder.kv("webview_url", this.webView.getUrl());
                        builder.kv("iframe_url", url);
                        builder.flush();
                    }
                }
                i++;
            } while (i < length);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.jav5", "res5subfrasr", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("IFrameCheckStrategy_JavaScript", e);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.webview.IFrameCheckStrategy
    public WebResourceResponse doOnResourceIntercept(WebView webView, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(request, "request");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("IFrameCheckStrategy_JavaScript", "doOnResourceIntercept,do nothing");
            return null;
        }
        return null;
    }

    @Override // com.tt.miniapp.component.nativeview.webview.IFrameCheckStrategy
    public void doOnPageFinished(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("IFrameCheckStrategy_JavaScript", "doOnPageFinished,evaluateJavaScript");
        }
        checkSubFrameUrl();
    }

    public JavaScriptIFrameCheckStrategy(WebView webView, BdpAppContext appContext, WebViewDomainInterceptor domainInterceptor) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(domainInterceptor, "domainInterceptor");
        this.webView = webView;
        this.appContext = appContext;
        this.domainInterceptor = domainInterceptor;
    }
}
