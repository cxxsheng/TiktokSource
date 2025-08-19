package com.bytedance.bdp.app.miniapp.ttwebview;

import X.C483310Iqc;
import android.webkit.WebView;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

/* loaded from: classes4.dex */
public interface BdpTTWebSupportService extends IBdpService {
    public static final C483310Iqc Companion = new Object() { // from class: X.0Iqc
    };

    IBdpTTWebViewExtension createTTWebViewExtension(WebView webView);

    void executeHotReload();

    String getFailInfo();

    String getLastDeleteReason();

    String getLoadSoVersionCode();

    long[] getV8pipeInterfaces();

    TTWebSdkState getWebSdkState();

    boolean hasExecuteHotReload();

    boolean isFeatureSupport(int i);

    boolean isFeatureSupport(int i, int i2);

    boolean isTTWebSdkInit();

    boolean isTTWebSdkSharedPrefEnable();

    boolean isTTWebView();

    boolean isTTWebView(WebView webView);

    void preConnectHost(String str, int i);

    boolean pullSettings(long j);

    void registerSpecificEventListener();

    void setTTWebDebuggingEnabled(boolean z);

    void tryDownloadKernel(boolean z, IBdpTTWebLoadListener iBdpTTWebLoadListener, String str);

    public enum TTWebSdkState {
        NORMAL(LiveAudienceAvatarConfig.DEFAULT),
        GL_ERROR("gl_error");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        TTWebSdkState(String str) {
            this.value = str;
        }
    }
}
