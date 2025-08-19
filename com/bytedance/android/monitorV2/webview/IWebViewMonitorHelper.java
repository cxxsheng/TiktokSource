package com.bytedance.android.monitorV2.webview;

import X.C1519810pXk;
import android.graphics.Bitmap;
import android.webkit.WebView;
import com.bytedance.android.monitorV2.standard.ContainerStandardAction;
import com.bytedance.android.monitorV2.webview.base.IBusinessCustom;
import com.bytedance.android.monitorV2.webview.base.IMonitorConfig;
import com.bytedance.android.monitorV2.webview.base.IWebBlankCallback;
import com.bytedance.android.monitorV2.webview.base.IWebCustom;
import com.bytedance.android.monitorV2.webview.base.IWebExtension;
import com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IWebViewMonitorHelper extends IWebviewLifeCycle, IWebCustom, IMonitorConfig, IWebExtension, IBusinessCustom, ContainerStandardAction {
    /* synthetic */ void addContext(WebView webView, String str, Object obj);

    /* synthetic */ void handleFetchSuccess(WebView webView);

    /* synthetic */ void handleJSBInfo(WebView webView, C1519810pXk c1519810pXk);

    /* synthetic */ void initConfig(Config config);

    /* synthetic */ void onClientOffline(WebView webView, String str, boolean z);

    /* synthetic */ void onOffline(WebView webView, String str, boolean z);

    /* synthetic */ void onPageStarted(WebView webView, String str, Bitmap bitmap);

    void report();

    public static class Config {
        public String[] LIZ;
        public String[] LIZIZ;
        public IHybridMonitor LIZJ;
        public String LJII;
        public String LJIIIIZZ;
        public IWebBlankCallback LJIIIZ;
        public String LIZLLL = "";
        public boolean LJ = true;
        public boolean LJFF = true;
        public String LJI = "";
        public JSONObject LJIIJ = new JSONObject();
        public String LJIIJJI = "";
        public String LJIIL = "";
        public String LJIILIIL = "";

        public Config setPerformanceReportAfterDetach() {
            return this;
        }

        public Config setPerformanceReportAfterTTI() {
            return this;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config{mWebViewClasses=");
            sb.append(Arrays.toString(this.LIZ));
            sb.append(", mWebViewObjKeys=");
            sb.append(Arrays.toString(this.LIZIZ));
            sb.append(", mIsNeedMonitor='");
            sb.append(this.LJFF);
            sb.append('\'');
            sb.append(", mIsNeedInjectBrowser='");
            sb.append(this.LJ);
            sb.append('\'');
            sb.append(", sourceMonitor='");
            sb.append(this.LIZJ);
            sb.append('\'');
            sb.append(", mBid='");
            sb.append(this.LJI);
            sb.append('\'');
            sb.append(", virtualAid='");
            sb.append(this.LJII);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public Config setBid(String str) {
            this.LJI = str;
            return this;
        }

        public Config setBlankDetectCallback(IWebBlankCallback iWebBlankCallback) {
            this.LJIIIZ = iWebBlankCallback;
            return this;
        }

        public Config setIsNeedMonitor(boolean z) {
            this.LJFF = z;
            return this;
        }

        public Config setMonitor(IHybridMonitor iHybridMonitor) {
            this.LIZJ = iHybridMonitor;
            return this;
        }

        public Config setVirtualAID(String str) {
            this.LJII = str;
            return this;
        }

        public Config setWebViewObjKeys(WebView... webViewArr) {
            if (webViewArr != null && webViewArr.length > 0) {
                ArrayList arrayList = new ArrayList();
                for (WebView webView : webViewArr) {
                    if (webView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(webView.hashCode());
                        sb.append("");
                        arrayList.add(StringBuilderCache.release(sb));
                    }
                }
                this.LIZIZ = (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
            return this;
        }
    }
}
