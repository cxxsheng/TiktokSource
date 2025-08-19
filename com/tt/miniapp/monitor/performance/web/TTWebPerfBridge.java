package com.tt.miniapp.monitor.performance.web;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TTWebPerfBridge {
    public BdpAppContext mApp;
    public final WebView webView;

    public final void bindContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mApp = appContext;
    }

    public TTWebPerfBridge(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
    }

    @JavascriptInterface
    public final void onPerformanceEntryReceived(String entryStr) {
        Intrinsics.checkNotNullParameter(entryStr, "entryStr");
        BdpAppContext bdpAppContext = this.mApp;
        if (bdpAppContext != null) {
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPerformanceEntryReceived: ");
                sb.append(entryStr);
                BdpLogger.d("TTWebPerfBridge", StringBuilderCache.release(sb));
            }
            BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS140S1200000_11(entryStr, bdpAppContext, this, 23));
        }
    }
}
