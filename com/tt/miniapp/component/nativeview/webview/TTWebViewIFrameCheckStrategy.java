package com.tt.miniapp.component.nativeview.webview;

import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.Event;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TTWebViewIFrameCheckStrategy implements IFrameCheckStrategy {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final WebViewDomainInterceptor domainInterceptor;
    public final IFrameCheckStrategy downgradeStrategy;

    public static final class Companion {
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.tt.miniapp.component.nativeview.webview.IFrameCheckStrategy
    public void doOnInit() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("IFrameCheckStrategy_TTWebView", "doOnInit, do nothing");
        }
    }

    @Override // com.tt.miniapp.component.nativeview.webview.IFrameCheckStrategy
    public void doOnPageFinished(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("IFrameCheckStrategy_TTWebView", "doOnPageFinished, do nothing");
        }
    }

    @Override // com.tt.miniapp.component.nativeview.webview.IFrameCheckStrategy
    public WebResourceResponse doOnResourceIntercept(WebView webView, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(request, "request");
        Map<String, String> requestHeaders = request.getRequestHeaders();
        if (!requestHeaders.containsKey("Resource-Type")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTWebView not support Resource-Type identify,try downgrade check,downgradeStrategy: ");
            sb.append(this.downgradeStrategy.getClass().getSimpleName());
            BdpLogger.e("IFrameCheckStrategy_TTWebView", StringBuilderCache.release(sb));
            this.domainInterceptor.updateIFrameCheckStrategy(this.downgradeStrategy);
            return this.downgradeStrategy.doOnResourceIntercept(webView, request);
        }
        String str = requestHeaders.get("Referer");
        if (TextUtils.equals(requestHeaders.get("Resource-Type"), ProfileManager.VERSION)) {
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("confirm iFrame,do domain check! url : ");
            sb2.append(string);
            BdpLogger.i("IFrameCheckStrategy_TTWebView", StringBuilderCache.release(sb2));
            if (this.domainInterceptor.interceptUrl(string, true)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("iframe domain check block! url : ");
                sb3.append(string);
                BdpLogger.i("IFrameCheckStrategy_TTWebView", StringBuilderCache.release(sb3));
                Event.Builder builder = Event.builder("mp_iframe_domain_intercept", this.appContext, null, null);
                builder.kv("webview_url", str);
                builder.kv("iframe_url", string);
                builder.flush();
                return new WebResourceResponse("text/html", "utf-8", null);
            }
        }
        return null;
    }

    public TTWebViewIFrameCheckStrategy(BdpAppContext appContext, WebViewDomainInterceptor domainInterceptor, IFrameCheckStrategy downgradeStrategy) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(domainInterceptor, "domainInterceptor");
        Intrinsics.checkNotNullParameter(downgradeStrategy, "downgradeStrategy");
        this.appContext = appContext;
        this.domainInterceptor = domainInterceptor;
        this.downgradeStrategy = downgradeStrategy;
    }
}
