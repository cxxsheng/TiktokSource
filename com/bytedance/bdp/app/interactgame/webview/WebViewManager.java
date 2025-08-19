package com.bytedance.bdp.app.interactgame.webview;

import X.C0J5R;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class WebViewManager extends ContextService<BdpAppContext> {
    public final ConcurrentHashMap<Integer, C0J5R> a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        this.a.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewManager(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new ConcurrentHashMap<>();
    }

    public final C0J5R getWebView(int i) {
        return this.a.get(Integer.valueOf(i));
    }

    public final void removeRender(int i) {
        this.a.remove(Integer.valueOf(i));
    }

    public final void addWebView(C0J5R webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.a.put(Integer.valueOf(webView.LIZIZ), webView);
    }

    public final void publish(int i, String event, String msg) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("publish webId:");
            sb.append(i);
            BdpLogger.d("WebViewManager", StringBuilderCache.release(sb), " event ", event, " msg ", msg);
        }
        ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).interceptWebviewPublishData(i, event, msg);
        C0J5R webView = getWebView(i);
        if (webView == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#publish (failed: webview not found) event=");
            sb2.append(event);
            sb2.append(" webId:");
            sb2.append(i);
            log.e("WebViewManager", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ttJSBridge.subscribeHandler('");
        sb3.append(event);
        sb3.append("',");
        sb3.append(msg);
        sb3.append(')');
        BdpPool.runOnMain(new ALambdaS187S1100000_11(webView.LIZ, StringBuilderCache.release(sb3), 3));
    }
}
