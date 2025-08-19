package com.bytedance.ies.outertest.web;

import X.C0WN4;
import X.C0XNL;
import X.C19769412Gj;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.web.jsbridge2.ISafeWebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.lancet.H5UrlCheckLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import defpackage.v2;

/* loaded from: classes4.dex */
public final class OuterTestWebView extends WebView implements ISafeWebView {
    public String a;
    public ISecLinkStrategy b;

    @Override // com.bytedance.ies.web.jsbridge2.ISafeWebView
    public String getSafeUrl() {
        return this.a;
    }

    public final ISecLinkStrategy getSecLinkStrategy$outertest_cn_release() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    public final void setPageStartUrl(String str) {
        this.a = str;
    }

    public final void setSecLinkStrategy$outertest_cn_release(ISecLinkStrategy iSecLinkStrategy) {
        this.b = iSecLinkStrategy;
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.out.web.OuterTestWebView", "com_bytedance_ies_outertest_web_OuterTestWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str) {
        String strHandleLoadUrl;
        String strRelease;
        ISecLinkStrategy iSecLinkStrategy = this.b;
        if (iSecLinkStrategy == null || (strHandleLoadUrl = iSecLinkStrategy.handleLoadUrl(str)) == null) {
            strHandleLoadUrl = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle seclink url :");
        if (TextUtils.equals(str, strHandleLoadUrl)) {
            strRelease = " handle fail ";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handle success , url is ");
            sb2.append(strHandleLoadUrl);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        C19769412Gj.LIZJ(StringBuilderCache.release(sb), null);
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            LIZJ(this, strHandleLoadUrl);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(this, strHandleLoadUrl);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            strHandleLoadUrl = strOnLoadUrl;
        }
        LIZJ(this, strHandleLoadUrl);
        if (!EnableUIActionAddFeMsgSetting.enable) {
            return;
        }
        UIActionUtil.INSTANCE.callLoadWebViewUrl(strHandleLoadUrl, this);
    }

    public OuterTestWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static void LIZ(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            LIZLLL(webView, str);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(webView, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LIZLLL(webView, str);
    }

    public static void LIZIZ(WebView webView, String str) {
        H5UrlCheckLancet.safeCheckUrl(str);
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            LIZ(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LIZ(webView, str);
    }

    public static void LIZJ(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            LIZIZ(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        LIZIZ(webView, str);
    }

    public static void LIZLLL(WebView webView, String str) {
        if (!HeliosOptimize.shouldSkip(8400104, webView)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(-1518159067);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }
}
