package com.bytedance.lynx.webview.glue;

import X.C0WN4;
import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;

/* loaded from: classes4.dex */
public class DedicatedWebView extends WebView {
    public void com_bytedance_lynx_webview_glue_DedicatedWebView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_lynx_webview_glue_DedicatedWebView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        com_bytedance_lynx_webview_glue_DedicatedWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(this);
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_lynx_webview_glue_DedicatedWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static void com_bytedance_lynx_webview_glue_DedicatedWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(DedicatedWebView dedicatedWebView) {
        if (C0WN4.LIZIZ(dedicatedWebView, HostLancetType.WebViewLancet)) {
            dedicatedWebView.com_bytedance_lynx_webview_glue_DedicatedWebView__onDetachedFromWindow$___twin___();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(dedicatedWebView);
            dedicatedWebView.com_bytedance_lynx_webview_glue_DedicatedWebView__onDetachedFromWindow$___twin___();
        }
    }

    public DedicatedWebView(Context context) {
        super(context);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && WebViewCSRFSettings.INSTANCE.get()) {
            WebSettings settings = getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, sb.toString());
            }
        }
    }

    public static boolean com_bytedance_lynx_webview_glue_DedicatedWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DedicatedWebView dedicatedWebView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dedicatedWebView.com_bytedance_lynx_webview_glue_DedicatedWebView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dedicatedWebView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glue.DedicatedWebView", "com_bytedance_lynx_webview_glue_DedicatedWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
