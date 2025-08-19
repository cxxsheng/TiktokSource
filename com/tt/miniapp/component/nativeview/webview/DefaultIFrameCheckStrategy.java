package com.tt.miniapp.component.nativeview.webview;

import X.C483300Iqb;
import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.Event;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class DefaultIFrameCheckStrategy implements IFrameCheckStrategy {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final LinkedList<String> confirmIFrameList;
    public final WebViewDomainInterceptor domainInterceptor;

    public static final class Companion {
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.tt.miniapp.component.nativeview.webview.IFrameCheckStrategy
    public void doOnInit() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("IFrameCheckStrategy_Default", "doInit,do nothing");
        }
    }

    public DefaultIFrameCheckStrategy(BdpAppContext appContext, WebViewDomainInterceptor domainInterceptor) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(domainInterceptor, "domainInterceptor");
        this.appContext = appContext;
        this.domainInterceptor = domainInterceptor;
        this.confirmIFrameList = new LinkedList<>();
    }

    @Override // com.tt.miniapp.component.nativeview.webview.IFrameCheckStrategy
    public void doOnPageFinished(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("IFrameCheckStrategy_Default", "doOnPageFinishedCheck,do nothing");
        }
    }

    @Override // com.tt.miniapp.component.nativeview.webview.IFrameCheckStrategy
    public WebResourceResponse doOnResourceIntercept(WebView webView, WebResourceRequest request) {
        boolean z;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.isForMainFrame()) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("IFrameCheckStrategy_Default", "doOnResourceInterceptCheck,isMainFrame,skip check");
            }
            return null;
        }
        Map<String, String> requestHeaders = request.getRequestHeaders();
        String str = requestHeaders.get("Referer");
        String str2 = requestHeaders.get("Accept");
        if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "text/html", false, 2, (Object) null)) {
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
            if (this.confirmIFrameList.contains(string)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("confirm iframe request before, not need contentType check. url :  ");
                sb.append(string);
                BdpLogger.i("IFrameCheckStrategy_Default", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("may be iframe request, do contentType check. url : ");
                sb2.append(string);
                BdpLogger.i("IFrameCheckStrategy_Default", StringBuilderCache.release(sb2));
                BdpNetworkManager.Companion companion = BdpNetworkManager.Companion;
                Context context = webView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "webView.context");
                BdpNetResponse bdpNetResponse = companion.with(context).get(this.appContext, string, BdpFromSource.iframe);
                String strContentType = bdpNetResponse.contentType();
                if (strContentType != null && StringsKt__StringsKt.contains$default((CharSequence) strContentType, (CharSequence) "text/html", false, 2, (Object) null)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("response mostly confirm iframe from contentType, contentType: ");
                    sb3.append(bdpNetResponse.contentType());
                    sb3.append(", url: ");
                    sb3.append(string);
                    BdpLogger.i("IFrameCheckStrategy_Default", StringBuilderCache.release(sb3));
                    this.confirmIFrameList.add(string);
                    z = true;
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("response contentType not iframe, contentType: ");
                    sb4.append(bdpNetResponse.contentType());
                    BdpLogger.i("IFrameCheckStrategy_Default", StringBuilderCache.release(sb4));
                    z = false;
                }
                Event.Builder builder = Event.builder("mp_default_iframe_domain_check", this.appContext, null, null);
                builder.kv("webview_url", str);
                builder.kv("iframe_url", string);
                builder.kv("content_type", bdpNetResponse.contentType());
                builder.kv("isTTWebViewReady", Integer.valueOf(C483300Iqb.b.isTTWebView() ? 1 : 0));
                builder.flush();
                if (z) {
                }
            }
            BdpLogger.i("IFrameCheckStrategy_Default", "mostly confirm iframe,do domain check. url : " + string);
            if (this.domainInterceptor.interceptUrl(string, true)) {
                BdpLogger.i("IFrameCheckStrategy_Default", "iframe domain check block! url : " + string);
                Event.Builder builder2 = Event.builder("mp_iframe_domain_intercept", this.appContext, null, null);
                builder2.kv("webview_url", str);
                builder2.kv("iframe_url", string);
                builder2.flush();
                return new WebResourceResponse("text/html", "utf-8", null);
            }
        }
        return null;
    }
}
