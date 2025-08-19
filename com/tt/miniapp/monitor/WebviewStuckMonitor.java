package com.tt.miniapp.monitor;

import X.C483300Iqb;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class WebviewStuckMonitor implements Runnable {
    public CallbackRunnable _d_p;
    public final BdpAppContext mAppContext;
    public long mPingCnt;
    public volatile long mResponseCnt;
    public final BaseWebView mWebView;
    public boolean mStopped = true;
    public String mPageUrl = "";

    public void start() {
        if (this.mStopped) {
            this.mStopped = false;
            checkAlive();
        }
    }

    private void checkAlive() {
        if (this.mWebView != null && !this.mStopped) {
            this.mPingCnt = this.mResponseCnt;
            this.mWebView.evaluateJavascript("true;", new ValueCallback<String>() { // from class: com.tt.miniapp.monitor.WebviewStuckMonitor.1
                @Override // android.webkit.ValueCallback
                public void onReceiveValue(String str) {
                    if ("true".equals(str)) {
                        WebviewStuckMonitor webviewStuckMonitor = WebviewStuckMonitor.this;
                        webviewStuckMonitor.mResponseCnt = webviewStuckMonitor.mPingCnt + 1;
                    }
                }
            });
            BdpPool.postMain(this.mAppContext, 4000L, this);
        }
    }

    public void stop() {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop:");
            sb.append(this.mWebView.hashCode());
            BdpLogger.d("WebviewStuckMonitor", StringBuilderCache.release(sb));
        }
        this.mStopped = true;
        BdpPool.cancelRunnable(this);
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        if (this.mResponseCnt > this.mPingCnt) {
            checkAlive();
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("stateCode", this.mWebView.getLoadingStatusCode());
            jSONObject.put("pingCnt", this.mPingCnt);
            jSONObject.put("pageUrl", this.mPageUrl);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.mon.web61", "ru", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        BdpLogger.e("WebviewStuckMonitor", "webview stuck, page=" + this.mPageUrl + ",ping=" + this.mPingCnt + ",code=" + this.mWebView.getLoadingStatusCode());
        AppBrandMonitor.statusRate(this.mAppContext, null, null, "mp_webview_stuck", C483300Iqb.b.isTTWebView() ? 1 : 0, jSONObject);
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = new StringBuilder("#run (webview not alive) data=");
        sb.append(jSONObject);
        log.e("WebviewStuckMonitor", sb.toString());
        stop();
    }

    public void setPageUrl(String str) {
        this.mPageUrl = str;
    }

    public WebviewStuckMonitor(BaseWebView baseWebView, BdpAppContext bdpAppContext) {
        this.mWebView = baseWebView;
        this.mAppContext = bdpAppContext;
    }
}
