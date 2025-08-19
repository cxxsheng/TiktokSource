package com.tt.miniapp.webbridge.sync.video;

import X.C0JQ4;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.util.VideoFullScreenHelper;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.NestWebView;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class H5RequestFullScreenHandler extends C0JQ4 {
    public boolean isLivePlayer;

    @Override // X.C0JQ4
    public String act() {
        int iOptInt;
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            String strOptString = jSONObject.optString("code");
            if (!TextUtils.isEmpty(strOptString)) {
                BaseWebView webView = this.mRender.getWebView();
                String strOptString2 = "";
                if (jSONObject.has("direction")) {
                    iOptInt = jSONObject.optInt("direction");
                    strOptString2 = jSONObject.optString("id");
                } else {
                    iOptInt = -90;
                }
                requestFullScreen(webView, strOptString, iOptInt, strOptString2);
            } else {
                callbackFailInternalError("render type error");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.vi.h5r", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("H5RequestFullScreenHandler", e);
            callbackFailNativeException(e);
        }
        return CharacterUtils.empty();
    }

    public H5RequestFullScreenHandler(boolean z) {
        this.isLivePlayer = z;
    }

    private void requestFullScreen(final WebView webView, final String str, final int i, final String str2) {
        if (webView != null) {
            ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.video.H5RequestFullScreenHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WebView webView2 = webView;
                    if (webView2 instanceof NestWebView) {
                        NestWebView nestWebView = (NestWebView) webView2;
                        VideoFullScreenHelper videoFullScreenHelper = nestWebView.getVideoFullScreenHelper();
                        if (videoFullScreenHelper == null) {
                            videoFullScreenHelper = new VideoFullScreenHelper(H5RequestFullScreenHandler.this.getAppContext());
                            nestWebView.setVideoFullScreenHelper(videoFullScreenHelper);
                        }
                        videoFullScreenHelper.setComponentId(str2);
                        videoFullScreenHelper.setIsLivePlayer(H5RequestFullScreenHandler.this.isLivePlayer);
                        videoFullScreenHelper.setDirection(videoFullScreenHelper.getScreenDirection(i));
                    }
                    WebView webView3 = webView;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("javascript:");
                    sb.append(str);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView3, StringBuilderCache.release(sb));
                    H5RequestFullScreenHandler.this.callbackOk();
                }
            });
        } else {
            callbackFailInternalError("WebView is null");
        }
    }
}
