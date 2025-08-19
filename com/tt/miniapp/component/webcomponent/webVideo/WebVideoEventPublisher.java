package com.tt.miniapp.component.webcomponent.webVideo;

import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class WebVideoEventPublisher {
    public final BdpAppContext mBdpAppContext;

    private final int getWebViewId() {
        return ((MiniAppStatusService) this.mBdpAppContext.getService(MiniAppStatusService.class)).getCurrentWebViewId();
    }

    public WebVideoEventPublisher(BdpAppContext mBdpAppContext) {
        Intrinsics.checkNotNullParameter(mBdpAppContext, "mBdpAppContext");
        this.mBdpAppContext = mBdpAppContext;
    }

    public final void publishEventToJsc(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        ((JsRuntimeService) this.mBdpAppContext.getService(JsRuntimeService.class)).sendMsgToJsCore(event, args, getWebViewId());
    }

    public final void publishEventToWebView(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        ((WebViewManager) this.mBdpAppContext.getService(WebViewManager.class)).publish(getWebViewId(), event, args);
    }

    public final void publishEventToJscAndWebView(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        ((JsRuntimeService) this.mBdpAppContext.getService(JsRuntimeService.class)).sendMsgToJsCore(event, args, getWebViewId());
        ((WebViewManager) this.mBdpAppContext.getService(WebViewManager.class)).publish(getWebViewId(), event, args);
    }
}
