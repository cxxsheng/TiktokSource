package com.ss.android.ugc.aweme.bottomsheet.dialogfragment;

import X.AbstractC2281471EBq;
import X.AbstractC823250WBc;
import X.C08MJ;
import X.C0HHR;
import X.C0T9N;
import X.C0W82;
import X.C1567120qm3;
import X.C1567350qmQ;
import X.C1ED0;
import X.C1EF3;
import X.C1EF4;
import X.C1EF5;
import X.C1EFB;
import X.C1EFK;
import X.C1EFM;
import X.C1EFP;
import X.C1EFQ;
import X.C2220431Boc;
import X.C2282291EEu;
import X.C823240WBb;
import X.InterfaceC2282331EEy;
import Y.ACListenerS42S0100000_4;
import Y.ATListenerS653S0100000_49;
import Y.ATListenerS68S0110000_49;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStubStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILynxInnerViewTouchListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.IOverScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.business.IWebScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.BuiltPackageBundleType;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.web.IRenderProcessGoneDetail;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.WebBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.bottomsheet.titlebar.NormalWebTitleBar;
import com.ss.android.ugc.aweme.bottomsheet.titlebar.SimpleWebTitleBar;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class WebBottomSheetDialogFragment extends AbsBottomSheetDialogFragment {
    public static final C1EFQ Companion = new Object() { // from class: X.1EFQ
    };
    public IBridgeMethodProvider bridgeMethodProvider;
    public IRifleContainerViewHandler containerHandler;
    public ContextProviderFactory contextProviderFactory;
    public IResourceLoadDepend geckoDepend;
    public BaseLynxClientDelegate lynxClientDelegate;
    public C08MJ titleBarListener;
    public BaseUriLoadDelegate uriLoadDelegate;
    public BulletWebChromeClient webChromeClientDelegate;
    public BulletWebViewClient webViewClientDelegate;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean canChangeCollapsible = true;
    public List<AbstractC823250WBc> simpleWebLoadListenerList = new ArrayList();
    public Map<String, Object> lynxGlobalPropsMap = new LinkedHashMap();
    public final Lazy webLoadListener$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS347S0000000_49.get$arr$(75));

    @Override // com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/bottomsheet/dialogfragment/WebBottomSheetDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WebBottomSheetDialogFragment";
    }

    public final IBridgeMethodProvider getBridgeMethodProvider() {
        return this.bridgeMethodProvider;
    }

    public final IRifleContainerViewHandler getContainerHandler() {
        return this.containerHandler;
    }

    public final ContextProviderFactory getContextProviderFactory() {
        return this.contextProviderFactory;
    }

    public final IResourceLoadDepend getGeckoDepend() {
        return this.geckoDepend;
    }

    public final BaseLynxClientDelegate getLynxClientDelegate() {
        return this.lynxClientDelegate;
    }

    public final Map<String, Object> getLynxGlobalPropsMap() {
        return this.lynxGlobalPropsMap;
    }

    public final List<AbstractC823250WBc> getSimpleWebLoadListenerList() {
        return this.simpleWebLoadListenerList;
    }

    public final C08MJ getTitleBarListener() {
        return this.titleBarListener;
    }

    public final BaseUriLoadDelegate getUriLoadDelegate() {
        return this.uriLoadDelegate;
    }

    public final BulletWebChromeClient getWebChromeClientDelegate() {
        return this.webChromeClientDelegate;
    }

    public final BulletWebViewClient getWebViewClientDelegate() {
        return this.webViewClientDelegate;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EFB] */
    private final C1EFB createBaseLynxInnerViewScrollListener() {
        return new BaseLynxInnerViewScrollListener() { // from class: X.1EFB
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener
            public final String getInnerViewName() {
                return "lynx-landing-page-scroll-view-container";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener
            public final void onScrollChanged(int i, int i2, int i3, int i4, float f, float f2) {
                boolean z;
                C1ED0 behavior = this.LIZ.getBehavior();
                if (f2 <= 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                behavior.LLJLLIL(z);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EF5] */
    private final C1EF5 createIDownloadStatusBarProvider() {
        return new AbsDownloadStatusBarProvider() { // from class: X.1EF5
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
            public final String getClickTag() {
                return "";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
            public final ViewGroup getStatusBarContainer() {
                return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.getRootView(), R.id._18_res_0x7f0a04bb);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
            public final TextView getStatusBarTextView() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.getRootView(), R.id._17_res_0x7f0a04ba);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EFM] */
    private final C1EFM createILynxInnerViewTouchListener() {
        return new ILynxInnerViewTouchListener() { // from class: X.1EFM
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILynxInnerViewTouchListener
            public final String getInnerViewName() {
                return "lynx-landing-page-scroll-view-container";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILynxInnerViewTouchListener
            public final View.OnTouchListener getTouchListener() {
                return new View.OnTouchListener() { // from class: X.1EFR
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return false;
                    }
                };
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EF4] */
    private final C1EF4 createIOverScrollListener() {
        return new IOverScrollListener() { // from class: X.1EF4
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IOverScrollListener
            public final void overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
                boolean z2;
                boolean z3 = true;
                if (i6 > 0) {
                    C1ED0 behavior = this.a.getBehavior();
                    if (i2 > 0 || i4 > 0) {
                        z3 = false;
                    }
                    behavior.LLJLLIL(z3);
                    return;
                }
                if (i6 != 0 || i4 != 0) {
                    return;
                }
                WebBottomSheetDialogFragment webBottomSheetDialogFragment = this.a;
                if (!webBottomSheetDialogFragment.canChangeCollapsible) {
                    return;
                }
                if (i2 < 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                webBottomSheetDialogFragment.canChangeCollapsible = z2;
                if (!z2) {
                    return;
                }
                C1ED0 behavior2 = webBottomSheetDialogFragment.getBehavior();
                if (i2 >= 0) {
                    z3 = false;
                }
                behavior2.LLJLLIL(z3);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EF3] */
    private final C1EF3 createIWebScrollListener() {
        return new IWebScrollListener() { // from class: X.1EF3
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IWebScrollListener
            public final void onScrollChanged(int i, int i2, int i3, int i4, int i5, int i6) {
                boolean z;
                C1ED0 behavior = this.a.getBehavior();
                if (i6 <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                behavior.LLJLLIL(z);
            }
        };
    }

    private final View.OnTouchListener createOnTouchListener() {
        return new ATListenerS653S0100000_49(this, 7);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0W82] */
    private final C0W82 createWebViewClientDelegate() {
        return new BulletWebViewClient() { // from class: X.0W82
            @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient
            public final void LIZIZ(IWebKitViewService iWebKitViewService) {
                this.a = iWebKitViewService;
                this.b.getWebLoadListener().a = iWebKitViewService;
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    webViewClientDelegate.LIZIZ(iWebKitViewService);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView webView, String str) {
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    webViewClientDelegate.onLoadResource(webView, str);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final boolean onRenderProcessGone(WebView webView, IRenderProcessGoneDetail iRenderProcessGoneDetail) {
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    return webViewClientDelegate.onRenderProcessGone(webView, iRenderProcessGoneDetail);
                }
                return false;
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) {
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    return webViewClientDelegate.shouldInterceptRequest(webView, iWebResourceRequest);
                }
                return null;
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final boolean shouldOverrideUrlLoading(WebView webView, IWebResourceRequest iWebResourceRequest) {
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    return webViewClientDelegate.shouldOverrideUrlLoading(webView, iWebResourceRequest);
                }
                return false;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(this.b.getWebLoadListener(), webView, str);
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(webViewClientDelegate, webView, str);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                    return LIZJ(this, webView, str);
                }
                if (LIZJ(this, webView, str)) {
                    return true;
                }
                try {
                    return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bot2.dialogfragment.WebBottomSheetDialogFragment$createWebViewClientDelegate$1", "com_ss_android_ugc_aweme_bottomsheet_dialogfragment_WebBottomSheetDialogFragment$createWebViewClientDelegate$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                    if (webViewClientDelegate == null) {
                        return null;
                    }
                    return webViewClientDelegate.shouldInterceptRequest(webView, str);
                }
                InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                    return interceptContextOnShouldInterceptRequestUrl.getResponse();
                }
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                    throw interceptContextOnShouldInterceptRequestUrl.getException();
                }
                WebView webView2 = interceptContextOnShouldInterceptRequestUrl.getWebView();
                String request = interceptContextOnShouldInterceptRequestUrl.getRequest();
                BulletWebViewClient webViewClientDelegate2 = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate2 == null) {
                    return null;
                }
                return webViewClientDelegate2.shouldInterceptRequest(webView2, request);
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    webViewClientDelegate.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(this.b.getWebLoadListener(), webView, str, bitmap);
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(webViewClientDelegate, webView, str, bitmap);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                this.b.getWebLoadListener().getClass();
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    webViewClientDelegate.onReceivedSslError(webView, sslErrorHandler, sslError);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
                this.b.getWebLoadListener().onReceivedError(webView, iWebResourceRequest, iWebResourceError);
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    webViewClientDelegate.onReceivedError(webView, iWebResourceRequest, iWebResourceError);
                }
            }

            public static boolean LIZJ(C0W82 c0w82, WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                    BulletWebViewClient webViewClientDelegate = c0w82.b.getWebViewClientDelegate();
                    if (webViewClientDelegate == null) {
                        return false;
                    }
                    return webViewClientDelegate.shouldOverrideUrlLoading(webView, str);
                }
                boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c0w82.getClass().getCanonicalName());
                sb.append("@");
                sb.append(c0w82.hashCode());
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                sb2.append(!zShouldOverrideUrlLoading);
                sb2.append(" url: ");
                sb2.append(str);
                StringBuilderCache.release(sb2);
                if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
                    return true;
                }
                BulletWebViewClient webViewClientDelegate2 = c0w82.b.getWebViewClientDelegate();
                if (webViewClientDelegate2 == null) {
                    return false;
                }
                return webViewClientDelegate2.shouldOverrideUrlLoading(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    webViewClientDelegate.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                this.b.getWebLoadListener().onReceivedError(webView, i, str, str2);
                BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                if (webViewClientDelegate != null) {
                    webViewClientDelegate.onReceivedError(webView, i, str, str2);
                }
            }
        };
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void initView() {
        getParent().setBackgroundColor(0);
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment
    public void doBusiness() {
        initView();
        load(getParams());
    }

    public final C823240WBb getWebLoadListener() {
        return (C823240WBb) this.webLoadListener$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment
    public void initListener() {
        super.initListener();
        initStateChangeCallback();
        initWebLoadCallback();
        initTitleBarListener();
        initRetryListener();
    }

    public final void initStateChangeCallback() {
        getStateChangeCallbackList().add(new AbstractC2281471EBq() { // from class: X.1ECa
            @Override // X.AbstractC2281471EBq
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.AbstractC2281471EBq
            public final void LIZIZ(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment
    public void updateView() {
        super.updateView();
        updateTitleBar();
        updateWebView();
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment
    public AdBottomSheetDialog createDialog() {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        AdBackDialog adBackDialog = new AdBackDialog(context, R.style.__res_0x7f120596);
        Window window = adBackDialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 134217728, 134217728);
        }
        return adBackDialog;
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment
    public View createRootView() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d44ef, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public final void initWebLoadCallback() {
        List<InterfaceC2282331EEy> behaviorListenerList = getBehaviorListenerList();
        C823240WBb webLoadListener = getWebLoadListener();
        webLoadListener.getClass();
        behaviorListenerList.add(new C1EFP(webLoadListener));
        getWebLoadListener().e = new AbstractC823250WBc() { // from class: X.0WBf
            @Override // X.AbstractC823250WBc
            public final void LIZIZ(int i, IWebKitViewService iWebKitViewService) {
                if (i != 1) {
                    if (i == 3) {
                        this.LIZ._$_findCachedViewById(R.id.orl).setVisibility(0);
                    }
                } else {
                    this.LIZ._$_findCachedViewById(R.id.orl).setVisibility(8);
                    this.LIZ._$_findCachedViewById(R.id.jnr).setVisibility(8);
                }
                Iterator<T> it = this.LIZ.getSimpleWebLoadListenerList().iterator();
                while (it.hasNext()) {
                    ((AbstractC823250WBc) it.next()).LIZIZ(i, iWebKitViewService);
                }
            }
        };
    }

    public final void initRetryListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ork), new ACListenerS42S0100000_4(this, 154));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r37), new ACListenerS42S0100000_4(this, 155));
    }

    public final void updateWebView() {
        int i = getParams().LIZ.LJ;
        if (i != 1) {
            if (i != 3) {
                TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.e5l), new Runnable() { // from class: X.0WH8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams = this.a._$_findCachedViewById(R.id._4_o_res_0x7f0aca75).getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.a._$_findCachedViewById(R.id.sak).getHeight();
                        this.a._$_findCachedViewById(R.id._4_o_res_0x7f0aca75).requestLayout();
                    }
                });
            } else {
                TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.e5l), new Runnable() { // from class: X.0WH7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams = this.a._$_findCachedViewById(R.id._4_o_res_0x7f0aca75).getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.a._$_findCachedViewById(R.id.ycw).getHeight();
                        this.a._$_findCachedViewById(R.id._4_o_res_0x7f0aca75).requestLayout();
                    }
                });
            }
        }
    }

    public final void initTitleBarListener() {
        ATListenerS68S0110000_49 aTListenerS68S0110000_49 = new ATListenerS68S0110000_49(this, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.sak), aTListenerS68S0110000_49);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.ycw), aTListenerS68S0110000_49);
        List<AbstractC823250WBc> list = this.simpleWebLoadListenerList;
        NormalWebTitleBar normalWebTitleBar = (NormalWebTitleBar) _$_findCachedViewById(R.id.sak);
        normalWebTitleBar.getClass();
        list.add(new C2220431Boc(normalWebTitleBar));
        List<InterfaceC2282331EEy> behaviorListenerList = getBehaviorListenerList();
        NormalWebTitleBar normalWebTitleBar2 = (NormalWebTitleBar) _$_findCachedViewById(R.id.sak);
        normalWebTitleBar2.getClass();
        behaviorListenerList.add(new C1EFK(normalWebTitleBar2));
        ((SimpleWebTitleBar) _$_findCachedViewById(R.id.ycw)).setTitleBarListener(this.titleBarListener);
        ((NormalWebTitleBar) _$_findCachedViewById(R.id.sak)).setTitleBarListener(new C08MJ() { // from class: X.1EFL
            @Override // X.C08MJ
            public final void onClick(int i) {
                C08MJ titleBarListener = this.LIZ.getTitleBarListener();
                if (titleBarListener != null) {
                    titleBarListener.onClick(i);
                }
            }
        });
    }

    public final void updateTitleBar() {
        String string;
        _$_findCachedViewById(R.id.sak).setVisibility(8);
        _$_findCachedViewById(R.id.ycw).setVisibility(8);
        int i = getParams().LIZ.LJ;
        if (i != 1) {
            if (i != 3) {
                _$_findCachedViewById(R.id.sak).setVisibility(0);
                NormalWebTitleBar normalWebTitleBar = (NormalWebTitleBar) _$_findCachedViewById(R.id.sak);
                Bundle arguments = getArguments();
                if (arguments != null) {
                    string = arguments.getString("bundle_web_title");
                } else {
                    string = null;
                }
                normalWebTitleBar.setTitle(string);
                return;
            }
            _$_findCachedViewById(R.id.ycw).setVisibility(0);
            String str = getParams().LIZ.LJFF;
            if (str != null) {
                _$_findCachedViewById(R.id.ycw).setContentDescription(str);
            }
            C0HHR.LJ(_$_findCachedViewById(R.id.ycw), new C0T9N() { // from class: X.0X5y
                @Override // X.C0T9N
                public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    info.setClassName(Button.class.getName());
                }
            });
        }
    }

    public final void setBridgeMethodProvider(IBridgeMethodProvider iBridgeMethodProvider) {
        this.bridgeMethodProvider = iBridgeMethodProvider;
    }

    public final void setContainerHandler(IRifleContainerViewHandler iRifleContainerViewHandler) {
        this.containerHandler = iRifleContainerViewHandler;
    }

    public final void setContextProviderFactory(ContextProviderFactory contextProviderFactory) {
        this.contextProviderFactory = contextProviderFactory;
    }

    public final void setGeckoDepend(IResourceLoadDepend iResourceLoadDepend) {
        this.geckoDepend = iResourceLoadDepend;
    }

    public final void setLynxClientDelegate(BaseLynxClientDelegate baseLynxClientDelegate) {
        this.lynxClientDelegate = baseLynxClientDelegate;
    }

    public final void setTitleBarListener(C08MJ c08mj) {
        this.titleBarListener = c08mj;
    }

    public final void setUriLoadDelegate(BaseUriLoadDelegate baseUriLoadDelegate) {
        this.uriLoadDelegate = baseUriLoadDelegate;
    }

    public final void setWebChromeClientDelegate(BulletWebChromeClient bulletWebChromeClient) {
        this.webChromeClientDelegate = bulletWebChromeClient;
    }

    public final void setWebViewClientDelegate(BulletWebViewClient bulletWebViewClient) {
        this.webViewClientDelegate = bulletWebViewClient;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qm3] */
    private final C1567120qm3 createILoadContainerStrategy(final Context context) {
        return new ContainerViewStubStrategy() { // from class: X.0qm3
            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStubStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Context getContext() {
                return context;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStubStrategy
            public final ViewStub getViewStub() {
                return (ViewStub) this._$_findCachedViewById(R.id._4_t_res_0x7f0aca7a);
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStubStrategy
            public final ViewGroup.LayoutParams adjustLayoutParams(ViewGroup.LayoutParams layoutParams) {
                return new FrameLayout.LayoutParams(-1, -1);
            }
        };
    }

    public final void setLynxGlobalPropsMap(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.lynxGlobalPropsMap = map;
    }

    public final void setSimpleWebLoadListenerList(List<AbstractC823250WBc> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.simpleWebLoadListenerList = list;
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment
    public C2282291EEu createBehaviorHelper(final C1ED0 behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        return new C2282291EEu(behavior) { // from class: X.1EEz
            @Override // X.C2282291EEu
            public final void LIZ(int i) {
                super.LIZ(i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(behavior);
                Intrinsics.checkNotNullParameter(behavior, "behavior");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        IRifleContainerViewHandler iRifleContainerViewHandler = this.containerHandler;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.onViewDismiss();
        }
        IRifleContainerViewHandler iRifleContainerViewHandler2 = this.containerHandler;
        if (iRifleContainerViewHandler2 != null) {
            iRifleContainerViewHandler2.release();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void load(C1567350qmQ params) {
        RifleLoaderBuilder rifleLoaderBuilderInitRifle;
        IRifleContainerHandler iRifleContainerHandlerLoad;
        IRifleContainerViewHandler iRifleContainerViewHandler;
        Intrinsics.checkNotNullParameter(params, "params");
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        String str = params.LIZIZ.LIZIZ;
        if (str != null && (rifleLoaderBuilderInitRifle = initRifle(str, arguments)) != null && (iRifleContainerHandlerLoad = rifleLoaderBuilderInitRifle.load()) != null) {
            if (iRifleContainerHandlerLoad instanceof IRifleContainerViewHandler) {
                iRifleContainerViewHandler = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
            } else {
                iRifleContainerViewHandler = null;
            }
            this.containerHandler = iRifleContainerViewHandler;
            Iterator<T> it = getBehaviorListenerList().iterator();
            while (it.hasNext()) {
                ((InterfaceC2282331EEy) it.next()).LIZ(5);
            }
        }
    }

    private final RifleLoaderBuilder initRifle(String str, Bundle bundle) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(str, createILoadContainerStrategy(context));
        rifleLoaderBuilderWith.LJJ = createIDownloadStatusBarProvider();
        rifleLoaderBuilderWith.bridgeMethodProvider(this.bridgeMethodProvider);
        rifleLoaderBuilderWith.uriLoadDelegate(this.uriLoadDelegate);
        ContextProviderFactory contextProviderFactory = this.contextProviderFactory;
        if (contextProviderFactory == null) {
            rifleLoaderBuilderWith.getClass();
        } else {
            rifleLoaderBuilderWith.LJ = contextProviderFactory;
        }
        rifleLoaderBuilderWith.lynxGlobalPropsMap(this.lynxGlobalPropsMap);
        rifleLoaderBuilderWith.LJIIZILJ = createIOverScrollListener();
        rifleLoaderBuilderWith.LJFF = createWebViewClientDelegate();
        rifleLoaderBuilderWith.LJI = this.webChromeClientDelegate;
        rifleLoaderBuilderWith.LJIJI = createOnTouchListener();
        rifleLoaderBuilderWith.resourceLoaderDepend(this.geckoDepend);
        rifleLoaderBuilderWith.LJJIFFI = createBaseLynxInnerViewScrollListener();
        rifleLoaderBuilderWith.LJJI = createILynxInnerViewTouchListener();
        rifleLoaderBuilderWith.lynxClientDelegate(this.lynxClientDelegate);
        rifleLoaderBuilderWith.dependBuiltPackageBundle(BuiltPackageBundleType.AD);
        rifleLoaderBuilderWith.LJJIJIL = true;
        rifleLoaderBuilderWith.params(bundle);
        return rifleLoaderBuilderWith;
    }
}
