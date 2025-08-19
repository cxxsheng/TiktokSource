package com.bytedance.bdturing;

import X.AbstractC825440WJn;
import X.C0WBC;
import X.C0WBE;
import X.C0WBJ;
import X.C0WBP;
import X.C0WBR;
import X.C0WCB;
import X.C0WN4;
import X.C0XNL;
import X.C1531590pqk;
import X.C823630WCo;
import X.C825650WKi;
import X.C826140WMf;
import X.HandlerC826170WMi;
import Y.AUListenerS192S0100000_4;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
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
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.TuringVerifyWebView;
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
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class TuringVerifyWebView extends WebView {
    public C0WBE a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public boolean f;
    public C826140WMf g;
    public long h;
    public boolean i;
    public C1531590pqk j;
    public int k;
    public AbstractC825440WJn l;

    /* renamed from: m, reason: collision with root package name */
    public final C823630WCo f7450m;
    public final C0WBC n;
    public final C0WBJ o;

    @Override // android.webkit.WebView
    public final void reload() {
        super.reload();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws JSONException {
        super.onAttachedToWindow();
        EventReport.LJJJLL(this.l);
        this.h = System.currentTimeMillis();
    }

    private long getTimeOut() {
        C825650WKi c825650WKi = C825650WKi.LIZ;
        return Math.max(C825650WKi.LJ("common").optLong("h5_load_timeout", 0L), 8000L);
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
        EventReport.LJJJLIIL(this.d, this.c, System.currentTimeMillis() - this.h, this.l);
        this.f = true;
        C0WCB c0wcb = C0WBR.LIZ;
        C0WBJ c0wbj = this.o;
        HandlerC826170WMi handlerC826170WMi = c0wcb.LIZIZ;
        if (handlerC826170WMi != null && c0wbj != null) {
            QmiHandler.removeCallbacks2(handlerC826170WMi, c0wbj);
        }
    }

    public final void LJII() throws JSONException {
        this.f = true;
        this.c = false;
        this.e = 0;
        C0WCB c0wcb = C0WBR.LIZ;
        C0WBJ c0wbj = this.o;
        HandlerC826170WMi handlerC826170WMi = c0wcb.LIZIZ;
        if (handlerC826170WMi != null && c0wbj != null) {
            QmiHandler.removeCallbacks2(handlerC826170WMi, c0wbj);
        }
        EventReport.LJJIJLIJ(0, "success", this.k, this.l);
        this.d = true;
        if (this.a != null) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0WBG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0WBE c0wbe = this.a.a;
                    if (c0wbe != null) {
                        c0wbe.LJJLL();
                    }
                }
            });
        }
    }

    public final void LJFF() {
        if (this.f) {
            return;
        }
        int i = this.e + 1;
        this.e = i;
        if (i < 3) {
            this.d = false;
            this.c = false;
            this.i = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doRefresh retryTime = ");
            sb.append(this.e);
            StringBuilderCache.release(sb);
            reload();
            C0WBR.LIZ.LIZ(getTimeOut(), this.o);
            return;
        }
        this.d = false;
        this.c = true;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0WBD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                TuringVerifyWebView turingVerifyWebView = this.a;
                EventReport.LJJIJLIJ(-10001, "h5 load failed after retry", turingVerifyWebView.k, turingVerifyWebView.l);
                C0WBE c0wbe = this.a.a;
                if (c0wbe != null) {
                    c0wbe.LJJLIIIJLLLLLLLZ(-10001, "h5 load failed");
                }
            }
        });
    }

    public void setInterceptor(C1531590pqk c1531590pqk) {
        this.j = c1531590pqk;
    }

    public void setOnTouchListener(C826140WMf c826140WMf) {
        this.g = c826140WMf;
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) throws Throwable {
        C826140WMf c826140WMf = this.g;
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
                CatcherTrace.reportThrowable(e, "c.b.bdt.TuringVerifyWebView", "com_bytedance_bdturing_TuringVerifyWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
        if (!"about:blank".equals(str) && !TextUtils.isEmpty(str)) {
            C1531590pqk c1531590pqk = this.j;
            if (c1531590pqk != null) {
                c1531590pqk.LJ(str);
            }
            this.i = false;
            this.d = false;
            this.c = false;
            this.e = 0;
            if (this.b) {
                C0WBR.LIZ.LIZ(getTimeOut(), this.o);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0WCo] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0WBC] */
    public TuringVerifyWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = true;
        this.c = false;
        this.d = false;
        this.e = 0;
        this.f = false;
        this.i = false;
        this.j = null;
        this.k = 0;
        this.f7450m = new WebChromeClient() { // from class: X.0WCo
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
        this.n = new WebViewClient() { // from class: X.0WBC
            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            }

            public final WebResourceResponse LIZ(WebView webView, String str) {
                WebResourceResponse webResourceResponseLIZJ;
                if (str.toLowerCase().contains("/favicon.ico")) {
                    try {
                        return new WebResourceResponse("image/png", null, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdt.TuringVerifyWebView$4", "com_bytedance_bdturing_TuringVerifyWebView$4__shouldInterceptRequest$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1531590pqk c1531590pqk = this.LIZ.j;
                if (c1531590pqk != null && (webResourceResponseLIZJ = c1531590pqk.LIZJ(str)) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("=====>getResource from local: timeUse=");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append(":url=");
                    sb.append(str);
                    StringBuilderCache.release(sb);
                    this.LIZ.k = 1;
                    return webResourceResponseLIZJ;
                }
                return super.shouldInterceptRequest(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) throws JSONException {
                int i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageFinished:mIsLoadFail=");
                sb.append(this.LIZ.c);
                sb.append(":mIsPageLoadSuccess=");
                sb.append(this.LIZ.d);
                sb.append(":mReceiveError=");
                sb.append(this.LIZ.i);
                StringBuilderCache.release(sb);
                TuringVerifyWebView turingVerifyWebView = this.LIZ;
                if (!turingVerifyWebView.b) {
                    turingVerifyWebView.LJII();
                }
                TuringVerifyWebView turingVerifyWebView2 = this.LIZ;
                boolean z = turingVerifyWebView2.i;
                AbstractC825440WJn abstractC825440WJn = turingVerifyWebView2.l;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("key", "web_load_finish");
                    jSONObject.put("duration", System.currentTimeMillis() - EventReport.LIZ);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.put("result", i);
                    EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "webViewLoadFinish", "org/json/JSONException", ProfileManager.VERSION);
                    C0WBP.LIZIZ(e);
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
                    CatcherTrace.reportThrowable(e, "c.b.bdt.TuringVerifyWebView$4", "orec3hter", "java/lang/Exception", ProfileManager.VERSION);
                    C0WBP.LIZIZ(e);
                }
                this.LIZ.i = true;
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
                this.LIZ.LJIIIIZZ(statusCode, string, reasonPhrase);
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
                    this.LIZ.LJIIIIZZ(primaryError, url, string);
                    this.LIZ.i = true;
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
                this.LIZ.LJIIIIZZ(primaryError, url, string);
                this.LIZ.i = true;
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
                TuringVerifyWebView turingVerifyWebView = this.LIZ;
                turingVerifyWebView.i = true;
                turingVerifyWebView.LJIIIIZZ(i, str2, str3);
                super.onReceivedError(webView, i, str, str2);
            }
        };
        this.o = new C0WBJ(this);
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
                extraInfo.setHashTokenValue(-1191321736);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }

    public final void LJIIIIZZ(final int i, final String str, final String str2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("|");
        sb.append(str);
        EventReport.LJJIJLIJ(i, StringBuilderCache.release(sb), this.k, this.l);
        if (this.a != null) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0WBH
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
    }

    public final void LJI(C0WBE c0wbe, boolean z, AbstractC825440WJn abstractC825440WJn) {
        this.b = z;
        this.a = c0wbe;
        this.l = abstractC825440WJn;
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
        try {
            setOverScrollMode(2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdt.TuringVerifyWebView", "in", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        setScrollContainer(false);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        if (C0WBP.LIZ()) {
            setWebChromeClient(this.f7450m);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this, this.n);
    }

    public final void LJIIIZ(int i, int i2, int i3, int i4) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<int[]>() { // from class: X.0WBN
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
        valueAnimatorOfObject.addUpdateListener(new AUListenerS192S0100000_4(this, 15));
        valueAnimatorOfObject.setDuration(300L).start();
    }
}
