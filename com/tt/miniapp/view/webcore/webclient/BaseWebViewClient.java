package com.tt.miniapp.view.webcore.webclient;

import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class BaseWebViewClient extends WebViewClient {
    public WebRenderProcessGoneCallback mWebRenderProcessGoneCallback;

    public final void setWebRenderProcessGoneCallback(WebRenderProcessGoneCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mWebRenderProcessGoneCallback = callback;
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(final WebView webView, final RenderProcessGoneDetail renderProcessGoneDetail) {
        Integer numValueOf;
        StringBuilder sb = new StringBuilder("onRenderProcessGone(web:");
        if (webView != null) {
            numValueOf = Integer.valueOf(webView.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("):");
        sb.append(renderProcessGoneDetail);
        BdpPool.directRun(sb.toString(), new Callable() { // from class: com.tt.miniapp.view.webcore.webclient.BaseWebViewClient.onRenderProcessGone.1
            @Override // java.util.concurrent.Callable
            public final Unit call() {
                Boolean boolValueOf;
                RenderProcessGoneDetail renderProcessGoneDetail2;
                boolean zBooleanValue = false;
                BdpLogger.e("BaseWebViewClient", "onRenderProcessGone");
                if (Build.VERSION.SDK_INT >= 26 && (renderProcessGoneDetail2 = renderProcessGoneDetail) != null) {
                    boolValueOf = Boolean.valueOf(renderProcessGoneDetail2.didCrash());
                } else {
                    boolValueOf = null;
                }
                WebRenderProcessGoneCallback webRenderProcessGoneCallback = this.mWebRenderProcessGoneCallback;
                if (webRenderProcessGoneCallback == null) {
                    return null;
                }
                WebView webView2 = webView;
                if (boolValueOf != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                }
                webRenderProcessGoneCallback.processGone(webView2, zBooleanValue);
                return Unit.INSTANCE;
            }
        });
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }
}
