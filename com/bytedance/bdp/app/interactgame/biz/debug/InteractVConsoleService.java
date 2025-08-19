package com.bytedance.bdp.app.interactgame.biz.debug;

import X.C0J5Q;
import X.C0J5R;
import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.webview.WebViewManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.extraweb.control.LongPressHandler;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.webbridge.ComponentIDCreator;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractVConsoleService extends ContextService<BdpAppContext> {
    public C0J5R a;
    public ImageView mVConsoleBtn;

    public final boolean isDebugWebViewShowing() {
        WebView webView;
        C0J5R c0j5r = this.a;
        if (c0j5r != null) {
            webView = c0j5r.LIZ;
        } else {
            webView = null;
        }
        if (webView == null || webView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final void switchDebugWebViewShowState() {
        WebView webView;
        C0J5R c0j5r = this.a;
        if (c0j5r != null && (webView = c0j5r.LIZ) != null) {
            if (webView.getVisibility() == 0) {
                webView.setVisibility(8);
            } else {
                webView.setVisibility(0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractVConsoleService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final void initVConsole(ViewGroup rootLayout) {
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        BdpPool.runOnMain(new ALambdaS536S0200000_11(this, rootLayout, 3));
    }

    public final void initVConsoleBtn(final ViewGroup viewGroup) {
        ImageView imageView = new ImageView(getAppContext().getApplicationContext());
        imageView.setImageResource(R.drawable.__res_0x7f084718);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1018));
        this.mVConsoleBtn = imageView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388693;
        Resources resources = getAppContext().getApplicationContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "appContext.applicationContext.getResources()");
        layoutParams.rightMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707c9);
        layoutParams.bottomMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707c8);
        viewGroup.addView(this.mVConsoleBtn, layoutParams);
        new LongPressHandler(this.mVConsoleBtn).setOnPressListener(new LongPressHandler.OnPressListener() { // from class: X.0J5O
            public float LIZ;
            public float LIZIZ;

            @Override // com.tt.miniapp.extraweb.control.LongPressHandler.OnPressListener
            public final boolean onSingleTapUp(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                ImageView imageView2 = this.LIZJ.mVConsoleBtn;
                if (imageView2 != null) {
                    imageView2.performClick();
                    return true;
                }
                return true;
            }

            @Override // com.tt.miniapp.extraweb.control.LongPressHandler.OnPressListener
            public final boolean onDown(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ = event.getRawX();
                this.LIZIZ = event.getRawY();
                return true;
            }

            @Override // com.tt.miniapp.extraweb.control.LongPressHandler.OnPressListener
            public final boolean onMove(MotionEvent event) {
                ViewParent parent;
                Intrinsics.checkNotNullParameter(event, "event");
                ImageView imageView2 = this.LIZJ.mVConsoleBtn;
                if (imageView2 != null) {
                    ViewGroup viewGroup2 = viewGroup;
                    if (imageView2.getParent() != null && (parent = imageView2.getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    float rawX = event.getRawX();
                    float rawY = event.getRawY();
                    int i = (int) (rawX - this.LIZ);
                    int i2 = (int) (rawY - this.LIZIZ);
                    this.LIZ = rawX;
                    this.LIZIZ = rawY;
                    float x = imageView2.getX();
                    float y = imageView2.getY();
                    int width = imageView2.getWidth();
                    int height = imageView2.getHeight();
                    float f = i;
                    if (width + x + f <= viewGroup2.getWidth() && x + f >= 0.0f) {
                        imageView2.setTranslationX(imageView2.getTranslationX() + f);
                    }
                    float f2 = i2;
                    if (height + y + f2 <= viewGroup2.getHeight() && y + f2 >= 0.0f) {
                        imageView2.setTranslationY(imageView2.getTranslationY() + f2);
                    }
                }
                return true;
            }
        });
    }

    public final WebView initDebugWebView(ViewGroup viewGroup) {
        if (DebugUtil.DEBUG) {
            BdpLogger.d("InteractVConsoleService", "initDebugWebView");
        }
        WebView.setWebContentsDebuggingEnabled(true);
        int iCreate = ComponentIDCreator.create();
        this.a = new C0J5R(new WebView(getAppContext().getApplicationContext()), iCreate);
        C0J5Q c0j5q = new C0J5Q(iCreate);
        BdpAppContext appContext = getAppContext();
        C0J5R debugWebView = this.a;
        Intrinsics.checkNotNull(debugWebView);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(debugWebView, "debugWebView");
        if (c0j5q.LIZ == null) {
            c0j5q.LIZ = appContext;
            c0j5q.LIZIZ = debugWebView;
            c0j5q.LIZJ = ((CpApiService) appContext.getService(CpApiService.class)).getApiRuntime();
            C0J5R c0j5r = this.a;
            Intrinsics.checkNotNull(c0j5r);
            WebView webView = c0j5r.LIZ;
            webView.addJavascriptInterface(c0j5q, "ttJSCore");
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setAllowFileAccess(true);
            webView.setVisibility(8);
            BaseBundleModel baseBundle = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getBaseBundle();
            if (baseBundle == null) {
                BdpLogger.e("InteractVConsoleService", "can not get baseBundleModel from Jsc, init vConsole fail");
                return null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, Uri.fromFile(baseBundle.getBaseBundleModel().getFile("vconsole.html")).toString());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = (int) (viewGroup.getHeight() * 0.15d);
            viewGroup.addView(webView, layoutParams);
            WebViewManager webViewManager = (WebViewManager) getAppContext().getService(WebViewManager.class);
            C0J5R c0j5r2 = this.a;
            Intrinsics.checkNotNull(c0j5r2);
            webViewManager.addWebView(c0j5r2);
            return webView;
        }
        throw new Exception("has bound appContext");
    }
}
