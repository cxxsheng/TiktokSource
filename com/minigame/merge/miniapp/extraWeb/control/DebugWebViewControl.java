package com.minigame.merge.miniapp.extraWeb.control;

import X.C0J5H;
import X.C0JPH;
import X.C0JSZ;
import X.C484670Iso;
import X.C489960J3f;
import X.C489970J3g;
import X.C496360JRv;
import Y.ACListenerS24S0200000_11;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.minigame.merge.miniapp.WebViewManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes4.dex */
public class DebugWebViewControl extends ContextService<C484670Iso> {
    public C489960J3f a;
    public int b;
    public Context mContext;
    public WebView mDebugWebView;
    public ImageView mVConsoleBtn;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public int getVConsoleWebViewId() {
        return this.b;
    }

    public WebView getWebView() {
        C489960J3f c489960J3f = this.a;
        if (c489960J3f == null) {
            return null;
        }
        return c489960J3f.LIZ;
    }

    public boolean isDebugWebViewShowing() {
        WebView webView = getWebView();
        if (webView == null || webView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public boolean isVConsoleSwitchOn() {
        return ((SwitchManager) getAppContext().getService(SwitchManager.class)).isVConsoleSwitchOn();
    }

    public void switchDebugWebViewShowState() {
        WebView webView = getWebView();
        if (webView == null) {
            return;
        }
        if (webView.getVisibility() == 0) {
            webView.setVisibility(8);
        } else {
            webView.setVisibility(0);
        }
    }

    public DebugWebViewControl(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.mContext = getAppContext().a;
    }

    public void initVConsoleViews(ViewGroup viewGroup) {
        LIZ(viewGroup, null);
        initVConsoleBtn(viewGroup);
    }

    public void onScreenOrientationChanged(String str) {
        BdpPool.runOnMain(new Runnable() { // from class: X.0J3e
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.mVConsoleBtn != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 8388693;
                    Resources resources = this.a.mContext.getResources();
                    layoutParams.rightMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707c9);
                    layoutParams.bottomMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707c8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.mVConsoleBtn, layoutParams);
                    this.a.mVConsoleBtn.requestLayout();
                }
                if (this.a.mDebugWebView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.mDebugWebView, new FrameLayout.LayoutParams(-1, -1));
                    this.a.mDebugWebView.requestLayout();
                }
            }
        });
    }

    public boolean changeVConsoleBtnVisibility(boolean z) {
        int i = 0;
        if (!isDebugWebViewShowing()) {
            return false;
        }
        ImageView imageView = this.mVConsoleBtn;
        if (z) {
            i = 8;
        }
        imageView.setVisibility(i);
        return true;
    }

    public void handleKeyBoardHeightChanged(final ViewGroup viewGroup) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mVConsoleBtn, new ACListenerS24S0200000_11(this, new C0JSZ() { // from class: X.0J3d
            public int a;

            @Override // X.C0JSZ
            public final void onKeyboardHeightChanged(int i, int i2) {
                int i3;
                boolean zLJIILIIL = C496360JRv.LJIILIIL(i);
                ImageView imageView = this.c.mVConsoleBtn;
                if (zLJIILIIL) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                imageView.setVisibility(i3);
                int height = viewGroup.getHeight();
                if (height > 0) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    if (zLJIILIIL) {
                        this.a = height;
                        layoutParams.height = height - i;
                    } else {
                        int i4 = this.a;
                        if (i4 > 0) {
                            layoutParams.height = i4;
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                }
            }
        }, 4));
    }

    public final void initVConsoleBtn(ViewGroup viewGroup) {
        ImageView imageView = new ImageView(this.mContext);
        this.mVConsoleBtn = imageView;
        imageView.setImageResource(R.drawable.__res_0x7f084879);
        this.mVConsoleBtn.setScaleType(ImageView.ScaleType.FIT_CENTER);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mVConsoleBtn, new ACListenerS40S0100000_2(this, 1216));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388693;
        Resources resources = this.mContext.getResources();
        layoutParams.rightMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707c9);
        layoutParams.bottomMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707c8);
        viewGroup.addView(this.mVConsoleBtn, layoutParams);
        new C0J5H(this.mVConsoleBtn).g = new C489970J3g(this, viewGroup);
    }

    public void initVConsoleViews(ViewGroup viewGroup, FrameLayout.LayoutParams layoutParams) {
        LIZ(viewGroup, layoutParams);
        initVConsoleBtn(viewGroup);
    }

    public final void LIZ(ViewGroup viewGroup, FrameLayout.LayoutParams layoutParams) {
        AppBrandLogger.d("DebugWebViewControl", "initDebugWebView");
        WebView.setWebContentsDebuggingEnabled(isVConsoleSwitchOn());
        WebView webView = getWebView();
        this.mDebugWebView = webView;
        if (webView != null) {
            C496360JRv.LJIIZILJ(webView);
        }
        this.mDebugWebView = new WebView(this.mContext);
        this.b = View.generateViewId();
        this.a = new C489960J3f(getAppContext(), this.mDebugWebView, this.b);
        this.mDebugWebView.addJavascriptInterface(new C0JPH(getAppContext(), this.a), "ttJSCore");
        this.mDebugWebView.getSettings().setJavaScriptEnabled(true);
        this.mDebugWebView.getSettings().setAllowFileAccess(true);
        this.mDebugWebView.setVisibility(8);
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).notifyWebViewReady(this.b);
        BaseBundleModel baseBundle = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getBaseBundle();
        if (baseBundle == null) {
            BdpLogger.e("DebugWebViewControl", "initDebugWebView fail: can not get baseBundleModel from Jsc");
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mDebugWebView, Uri.fromFile(baseBundle.getBaseBundleModel().getFile("vconsole.html")).toString());
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = (int) (viewGroup.getHeight() * 0.15d);
        }
        viewGroup.addView(this.mDebugWebView, layoutParams);
        WebViewManager webViewManager = (WebViewManager) getAppContext().getService(WebViewManager.class);
        if (webViewManager != null) {
            webViewManager.addRender(this.a);
        }
    }
}
