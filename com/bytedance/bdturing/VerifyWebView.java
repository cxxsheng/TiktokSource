package com.bytedance.bdturing;

import X.C0WBA;
import X.C0WBE;
import X.C0WBL;
import X.C0WBP;
import X.C0WBQ;
import X.C0WBR;
import X.C0WCB;
import X.C0WN4;
import X.C0XNL;
import X.C1531590pqk;
import X.C823640WCp;
import X.C826140WMf;
import X.HandlerC826170WMi;
import Y.AUListenerS192S0100000_4;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.VerifyWebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.lancet.H5UrlCheckLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class VerifyWebView extends WebView {
    public C0WBE a;
    public boolean b;
    public boolean c;
    public int d;
    public boolean e;
    public C826140WMf f;
    public long g;
    public C1531590pqk h;
    public int i;
    public final C823640WCp j;
    public final C0WBA k;
    public final C0WBL l;

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws JSONException {
        super.onAttachedToWindow();
        EventReport.LJJJLL(null);
        this.g = System.currentTimeMillis();
    }

    @Override // android.webkit.WebView
    public final void reload() {
        this.c = false;
        this.b = false;
        super.reload();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() throws JSONException {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            LJ();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            LJ();
        }
    }

    public final void LJ() throws JSONException {
        super.onDetachedFromWindow();
        EventReport.LJJJLIIL(this.c, this.b, System.currentTimeMillis() - this.g, null);
        this.e = true;
        C0WCB c0wcb = C0WBR.LIZ;
        C0WBL c0wbl = this.l;
        HandlerC826170WMi handlerC826170WMi = c0wcb.LIZIZ;
        if (handlerC826170WMi != null && c0wbl != null) {
            QmiHandler.removeCallbacks2(handlerC826170WMi, c0wbl);
        }
    }

    public void setOnTouchListener(C826140WMf c826140WMf) {
        this.f = c826140WMf;
    }

    public void setUrlInterceptor(C1531590pqk c1531590pqk) {
        this.h = c1531590pqk;
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str) {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            LIZJ(this, str);
        } else {
            String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(this, str);
            if (TextUtils.isEmpty(strOnLoadUrl)) {
                strOnLoadUrl = str;
            }
            LIZJ(this, strOnLoadUrl);
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callLoadWebViewUrl(strOnLoadUrl, this);
            }
        }
        C1531590pqk c1531590pqk = this.h;
        if (c1531590pqk != null) {
            c1531590pqk.LJ(str);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) throws Throwable {
        C826140WMf c826140WMf = this.f;
        if (c826140WMf != null) {
            c826140WMf.LIZ(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.VerifyWebView", "com_bytedance_bdturing_VerifyWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(C0WBE c0wbe) {
        this.a = c0wbe;
        WebSettings settings = getSettings();
        settings.setLoadWithOverviewMode(true);
        settings.setDomStorageEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setSupportZoom(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowFileAccess(false);
        settings.setLoadsImagesAutomatically(true);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setCacheMode(2);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setTextZoom(100);
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null && bdTuringConfig.getRegionType() == BdTuringConfig.RegionType.REGION_BOE) {
            settings.setMixedContentMode(0);
        }
        try {
            setOverScrollMode(2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdt.VerifyWebView", "in", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        setScrollContainer(false);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        if (C0WBP.LIZ()) {
            setWebChromeClient(this.j);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this, this.k);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0WCp] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0WBA] */
    public VerifyWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = false;
        this.c = false;
        this.d = 0;
        this.e = false;
        this.h = null;
        this.i = 0;
        this.j = new WebChromeClient() { // from class: X.0WCp
            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                String strMessage;
                if (consoleMessage != null) {
                    strMessage = consoleMessage.message();
                } else {
                    strMessage = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConsoleMessage:");
                sb.append(strMessage);
                StringBuilderCache.release(sb);
                return super.onConsoleMessage(consoleMessage);
            }
        };
        this.k = new WebViewClient() { // from class: X.0WBA
            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            }

            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView webView, String str) {
                super.onLoadResource(webView, str);
            }

            public final WebResourceResponse LIZ(WebView webView, String str) {
                WebResourceResponse webResourceResponseLIZJ;
                if (str.toLowerCase().contains("/favicon.ico")) {
                    try {
                        return new WebResourceResponse("image/png", null, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdt.VerifyWebView$4", "com_bytedance_bdturing_VerifyWebView$4__shouldInterceptRequest$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                C1531590pqk c1531590pqk = this.LIZ.h;
                if (c1531590pqk != null && (webResourceResponseLIZJ = c1531590pqk.LIZJ(str)) != null) {
                    this.LIZ.i = 1;
                    return webResourceResponseLIZJ;
                }
                return super.shouldInterceptRequest(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageFinished:mIsLoadFail=");
                sb.append(this.LIZ.b);
                sb.append(":mIsPageFinished=");
                sb.append(this.LIZ.c);
                StringBuilderCache.release(sb);
                final VerifyWebView verifyWebView = this.LIZ;
                if (!verifyWebView.b && !verifyWebView.c) {
                    verifyWebView.getClass();
                    EventReport.LJJIJLIJ(0, "success", verifyWebView.i, null);
                    verifyWebView.c = true;
                    if (verifyWebView.a != null) {
                        TimonTransmit.android_view_View_post(verifyWebView, new Runnable() { // from class: X.0WBB
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C0WBE c0wbe = verifyWebView.a;
                                if (c0wbe != null) {
                                    c0wbe.LJJLL();
                                }
                            }
                        });
                    }
                }
                super.onPageFinished(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    return LIZ(webView, str);
                }
                InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                    return interceptContextOnShouldInterceptRequestUrl.getResponse();
                }
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                    throw interceptContextOnShouldInterceptRequestUrl.getException();
                }
                return LIZ(interceptContextOnShouldInterceptRequestUrl.getWebView(), interceptContextOnShouldInterceptRequestUrl.getRequest());
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
                int statusCode;
                String reasonPhrase;
                String string;
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                try {
                    if (webResourceRequest.getUrl().toString().toLowerCase().contains("/favicon.ico")) {
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.VerifyWebView$4", "orec3hter", "java/lang/Exception", ProfileManager.VERSION);
                    C0WBP.LIZIZ(e);
                }
                if (webResourceResponse != null) {
                    statusCode = webResourceResponse.getStatusCode();
                    reasonPhrase = webResourceResponse.getReasonPhrase();
                } else {
                    statusCode = -1;
                    reasonPhrase = "onReceivedHttpError";
                }
                if (webResourceRequest != null) {
                    string = webResourceRequest.getUrl().toString();
                } else {
                    string = "";
                }
                webResourceRequest.isForMainFrame();
                this.LIZ.LJI(statusCode, string, reasonPhrase);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) throws JSONException {
                int primaryError;
                String string;
                String url;
                if (sslError != null) {
                    primaryError = sslError.getPrimaryError();
                    if (sslError.getCertificate() != null) {
                        string = sslError.getCertificate().toString();
                    }
                    url = sslError.getUrl();
                    this.LIZ.LJI(primaryError, url, string);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReceivedSslError:");
                    sb.append(sslError);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    StringBuilderCache.release(sb);
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }
                primaryError = -1;
                string = "onReceivedSslError";
                if (sslError != null) {
                    url = sslError.getUrl();
                } else {
                    url = "";
                }
                this.LIZ.LJI(primaryError, url, string);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onReceivedSslError:");
                sb2.append(sslError);
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(ThreadMethodProxy.currentThread().getName());
                StringBuilderCache.release(sb2);
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) throws JSONException {
                String str3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append(" onReceivedError ");
                sb.append(str);
                StringBuilderCache.release(sb);
                if (!TextUtils.isEmpty(str)) {
                    str3 = str;
                } else {
                    str3 = "onReceivedError";
                }
                this.LIZ.LJI(i, str2, str3);
                super.onReceivedError(webView, i, str, str2);
            }
        };
        this.l = new C0WBL(this);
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
                extraInfo.setHashTokenValue(-1987356503);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }

    public final void LJI(final int i, final String str, final String str2) throws JSONException {
        this.b = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("|");
        sb.append(str);
        EventReport.LJJIJLIJ(i, StringBuilderCache.release(sb), this.i, null);
        if (this.a != null) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0WBI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0WBE c0wbe = this.d.a;
                    if (c0wbe != null) {
                        c0wbe.LIZ(i, str, str2);
                    }
                }
            });
        }
        int i2 = this.d;
        if (i2 < 3) {
            this.d = i2 + 1;
            C0WBR.LIZ.LIZ(500L, this.l);
        } else {
            if (this.a == null) {
                return;
            }
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0WBF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0WBE c0wbe = this.c.a;
                    if (c0wbe != null) {
                        c0wbe.LJJLIIIJLLLLLLLZ(i, str2);
                    }
                }
            });
        }
    }

    public final void LJII(int i, int i2, int i3, int i4) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<int[]>() { // from class: X.0WBO
            @Override // android.animation.TypeEvaluator
            public final int[] evaluate(float f, int[] iArr, int[] iArr2) {
                int[] iArr3 = iArr;
                int[] iArr4 = iArr2;
                int length = iArr3.length;
                int[] iArr5 = new int[length];
                for (int i5 = 0; i5 < length; i5++) {
                    iArr5[i5] = (int) (iArr3[i5] + ((iArr4[i5] - r2) * f));
                }
                return iArr5;
            }
        }, new int[]{i3, i4}, new int[]{i, i2});
        valueAnimatorOfObject.addUpdateListener(new AUListenerS192S0100000_4(this, 16));
        valueAnimatorOfObject.setDuration(300L).start();
    }
}
