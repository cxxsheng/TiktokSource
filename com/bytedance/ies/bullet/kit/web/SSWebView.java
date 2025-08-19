package com.bytedance.ies.bullet.kit.web;

import X.C0WN4;
import X.C0XNL;
import X.C1517380pTp;
import X.C1523320pdP;
import X.C1533150ptG;
import X.C822830W9m;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.argus.api.ArgusWebDelegate;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.base.ArgusReportPlatform;
import com.bytedance.ies.argus.bean.ArgusGlobalAspect;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.container.IActionModeProvider;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.web.scc.SccDelegate;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge2.ISafeWebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthUrlSourceType;
import com.bytedance.sdk.xbridge.cn.protocol.auth.ISafeAuthWebView;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.webx.core.webview.WebViewContainer;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public class SSWebView extends WebViewContainer implements ISafeWebView, ISafeAuthWebView {
    public AuthUrlSourceType A;
    public int e;
    public long f;
    public long g;
    public boolean h;
    public boolean i;
    public String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public IActionModeProvider f7570m;
    public final C1533150ptG n;
    public WebScrollListener o;
    public WebOverScrollByListener p;
    public WebViewEventDelegate q;
    public WebViewScrollDelegate r;
    public IWebSecureDelegate s;

    /* renamed from: t, reason: collision with root package name */
    public String f7571t;
    public C822830W9m u;
    public SccDelegate v;
    public ArgusWebDelegateAdapter w;
    public boolean x;
    public String y;
    public String z;

    public interface WebOverScrollByListener {
        void overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z);
    }

    public interface WebScrollListener {
        void onScrollChanged(int i, int i2, int i3, int i4);
    }

    /* loaded from: classes20.dex */
    public interface WebViewScrollDelegate {

        public static final class DefaultImpls {
            public static void onOverScrolled(WebViewScrollDelegate webViewScrollDelegate, int i, int i2, boolean z, boolean z2) {
            }
        }

        void onOverScrolled(int i, int i2, boolean z, boolean z2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SSWebView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SSWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Deprecated(message = "废弃，内部收敛统一到internal argusAdapter避免外部随意修改，请不要主动调用")
    public static /* synthetic */ void getSecureDelegate$annotations() {
    }

    public final ArgusWebDelegateAdapter getArgusAdapter$anniex_release() {
        return this.w;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.auth.ISafeAuthWebView
    public AuthUrlSourceType getAuthUrlSourceType() {
        return this.A;
    }

    public final long getLastClickTime() {
        return this.g;
    }

    public final IActionModeProvider getSearchMode() {
        return this.f7570m;
    }

    public final String getSecLinkScene() {
        return this.f7571t;
    }

    public final IWebSecureDelegate getSecureDelegate() {
        return this.s;
    }

    public final String getSecureLinkScene() {
        return this.f7571t;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.auth.ISafeAuthWebView
    public final boolean isEnableSafeAuth() {
        return this.x;
    }

    public final int getTimeInterval() {
        int i = this.e;
        if (i <= 0) {
            return LivePhotoEditExperiments.DEFAULT;
        }
        return i;
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean canGoForward() {
        try {
            return super.canGoForward();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "canGoForward", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.webkit.WebView
    public final void clearFormData() {
        try {
            super.clearFormData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "clearFormData", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void clearHistory() {
        try {
            super.clearHistory();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "clearHistory", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
        try {
            super.computeScroll();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "com8scr1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public int getContentHeight() {
        try {
            return super.getContentHeight();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "getContentHeight", "java/lang/Exception", ProfileManager.VERSION);
            return 1;
        }
    }

    @Override // android.webkit.WebView
    public String getOriginalUrl() {
        try {
            return super.getOriginalUrl();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "getOriginalUrl", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // android.webkit.WebView
    public int getProgress() {
        try {
            return super.getProgress();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "getProgress", "java/lang/Exception", ProfileManager.VERSION);
            return 100;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.ISafeWebView
    public String getSafeUrl() {
        if (isEnableSafeAuth()) {
            return getXSafeUrl();
        }
        this.A = AuthUrlSourceType.DisableSafeAuthInXBridge2;
        return this.y;
    }

    @Override // android.webkit.WebView
    public String getUrl() {
        try {
            return super.getUrl();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "gur", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void goForward() {
        try {
            super.goForward();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "goForward", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, X.C822450W8a, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void onPause() {
        try {
            super.onPause();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "opau", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void onResume() {
        try {
            super.onResume();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "ores3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void stopLoading() {
        try {
            super.stopLoading();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "stopLoading", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final boolean LLIIIJ() {
        WebViewEventDelegate webViewEventDelegate = this.q;
        if (webViewEventDelegate != null) {
            try {
                return webViewEventDelegate.hasClickInTimeInterval();
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "hasClickInTimeInterval", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        if (System.currentTimeMillis() - this.g < getTimeInterval()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean canGoBack() {
        try {
            ArgusWebDelegateAdapter argusWebDelegateAdapter = this.w;
            if (argusWebDelegateAdapter != null) {
                if (!argusWebDelegateAdapter.LIZIZ(this) || !LLFZ(this)) {
                    return false;
                }
                return true;
            }
            return LLFZ(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "cangobac", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void destroy() {
        try {
            WebViewMonitorHelper.getInstance().destroy(this);
            this.f7570m = null;
            C1533150ptG c1533150ptG = this.n;
            c1533150ptG.LIZ = "";
            QmiHandler.removeCallbacksAndMessages2(c1533150ptG.LIZIZ, null);
            C822830W9m c822830W9m = this.u;
            if (c822830W9m != null) {
                c822830W9m.LIZ.onDestroy();
            }
            this.v = null;
            this.s = null;
            this.w = null;
            super.destroy();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.ssw1", "des", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void goBack() {
        try {
            WebViewMonitorHelper.getInstance().goBack(this);
            ArgusWebDelegateAdapter argusWebDelegateAdapter = this.w;
            if (argusWebDelegateAdapter != null && argusWebDelegateAdapter.LIZJ(this)) {
                return;
            }
            LLI(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "gobac", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        try {
            WebViewMonitorHelper.getInstance().onAttachedToWindow(this);
            MonitorManager monitorManager = MonitorManager.LIZ;
            String str = this.j;
            String url = getUrl();
            monitorManager.getClass();
            MonitorManager.LJI(str, url);
            super.onAttachedToWindow();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.ssw1", "oatt1twi", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void reload() {
        String url;
        try {
            WebViewMonitorHelper.getInstance().reload(this);
            SccDelegate sccDelegate = this.v;
            if (sccDelegate != null && (url = getUrl()) != null) {
                sccDelegate.LIZ(url);
            }
            super.reload();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "rel2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.auth.ISafeAuthWebView
    public String getXSafeUrl() {
        String url;
        if (!TextUtils.isEmpty(this.z)) {
            this.A = AuthUrlSourceType.PageCommitVisibleUrl;
            url = this.z;
        } else if (!TextUtils.isEmpty(this.y)) {
            this.A = AuthUrlSourceType.PageStartedUrl;
            url = this.y;
        } else if (!TextUtils.isEmpty(getUrl())) {
            this.A = AuthUrlSourceType.WebViewUrl;
            url = getUrl();
        } else {
            this.A = AuthUrlSourceType.AbnormalUrl;
            url = null;
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetXSafeUrl: return ");
        sb.append(url);
        sb.append(", type is ");
        sb.append(this.A);
        hybridLogger.i("SSWebView", StringBuilderCache.release(sb), null, null);
        return url;
    }

    public final void setArgusAdapter$anniex_release(ArgusWebDelegateAdapter argusWebDelegateAdapter) {
        this.w = argusWebDelegateAdapter;
    }

    public final void setCanTouch(boolean z) {
        this.h = z;
    }

    public final void setPageCommitVisibleUrl(String str) {
        this.z = str;
    }

    public final void setPageStartUrl(String str) {
        this.y = str;
    }

    public final void setSecureDelegate(IWebSecureDelegate iWebSecureDelegate) {
        this.s = iWebSecureDelegate;
    }

    public final void setSecureLinkScene(String str) {
        this.f7571t = str;
    }

    public final void setTimeInterval(int i) {
        this.e = i;
    }

    public final void setWebOverScrollByListener(WebOverScrollByListener webOverScrollByListener) {
        this.p = webOverScrollByListener;
    }

    public final void setWebScrollListener(WebScrollListener webScrollListener) {
        this.o = webScrollListener;
    }

    public interface WebViewEventDelegate {
        boolean canScrollVertically(int i, boolean z);

        boolean hasClickInTimeInterval();

        boolean onTouchEvent(MotionEvent motionEvent);

        public static final class DefaultImpls {
            public static boolean hasClickInTimeInterval(WebViewEventDelegate webViewEventDelegate) {
                throw new YieldError("An operation is not implemented");
            }

            public static boolean onTouchEvent(WebViewEventDelegate webViewEventDelegate, MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                throw new YieldError("An operation is not implemented");
            }

            public static boolean canScrollVertically(WebViewEventDelegate webViewEventDelegate, int i, boolean z) {
                throw new YieldError("An operation is not implemented");
            }
        }
    }

    public final void setPiaLifeCycle$anniex_release(C822830W9m piaLifeCycle) {
        Intrinsics.checkNotNullParameter(piaLifeCycle, "piaLifeCycle");
        this.u = piaLifeCycle;
    }

    public final void setSccDelegate$anniex_release(SccDelegate sccDelegate) {
        Intrinsics.checkNotNullParameter(sccDelegate, "sccDelegate");
        this.v = sccDelegate;
    }

    public final void setWebViewEventDelegate(WebViewEventDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.q = delegate;
    }

    public final void setWebViewScrollDelegate(WebViewScrollDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.r = delegate;
    }

    public final void setEnableSafeWebJSBAuth(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.x = zBooleanValue;
    }

    public static boolean LLFZ(WebViewContainer webViewContainer) {
        if (C0WN4.LIZIZ(webViewContainer, HostLancetType.MultiPlatformLancet)) {
            return LLD(webViewContainer);
        }
        boolean zLLD = LLD(webViewContainer);
        if (zLLD) {
            return SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().canGoBack(webViewContainer);
        }
        return zLLD;
    }

    public final String LLIIIL(String url) {
        ArgusWebDelegateAdapter argusWebDelegateAdapter = this.w;
        if (argusWebDelegateAdapter != null) {
            Intrinsics.checkNotNullParameter(url, "url");
            String first = argusWebDelegateAdapter.LJI(this, url, MapsKt__MapsKt.emptyMap()).getFirst();
            if (first != null) {
                return first;
            }
        }
        return url;
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean canGoBackOrForward(int i) {
        try {
            return super.canGoBackOrForward(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "canGoBackOrForward", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        WebViewEventDelegate webViewEventDelegate = this.q;
        if (webViewEventDelegate != null) {
            try {
                return webViewEventDelegate.canScrollVertically(i, super.canScrollVertically(i));
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "canscr1ver1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.canScrollVertically(i);
    }

    @Override // android.webkit.WebView
    public final void clearCache(boolean z) {
        try {
            super.clearCache(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "cleca", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void goBackOrForward(int i) {
        try {
            super.goBackOrForward(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "goBackOrForward", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void setBackgroundColor(int i) {
        try {
            super.setBackgroundColor(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "setBackgroundColor", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            super.setDownloadListener(downloadListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "setDownloadListener", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setNetworkAvailable(boolean z) {
        try {
            super.setNetworkAvailable(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "setNetworkAvailable", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void setOverScrollMode(int i) {
        try {
            super.setOverScrollMode(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.ssw1", "setOverScrollMode", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            super.setWebChromeClient(webChromeClient);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "setWebChromeClient", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setWebViewClient(WebViewClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        try {
            LLFII(this, client);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "sewevcli", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean LLD(WebViewContainer webViewContainer) {
        if (C0WN4.LIZIZ(webViewContainer, HostLancetType.SecLinkLancet)) {
            return super.canGoBack();
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zCanGoBack = SecLinkProcessorStub.INSTANCE.canGoBack(webViewContainer);
            System.nanoTime();
            if (super.canGoBack() && zCanGoBack) {
                return true;
            }
            return false;
        }
        return super.canGoBack();
    }

    public static void LLF(WebViewContainer webViewContainer) {
        if (C0WN4.LIZIZ(webViewContainer, HostLancetType.SecLinkLancet)) {
            super.goBack();
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zGoBack = SecLinkProcessorStub.INSTANCE.goBack(webViewContainer);
            System.nanoTime();
            if (zGoBack) {
                return;
            }
        }
        super.goBack();
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback) {
        this.n.LIZIZ(this.l);
        ActionMode actionMode = super.startActionMode(this.n.LIZ(callback, this, this.f7570m, this.k, this.l));
        if (this.i && !this.k && !this.l) {
            Intrinsics.checkNotNullExpressionValue(actionMode, "actionMode");
            LLIIIILZ(actionMode);
        }
        Intrinsics.checkNotNullExpressionValue(actionMode, "actionMode");
        return actionMode;
    }

    public static void LLI(WebViewContainer webViewContainer) {
        if (C0WN4.LIZIZ(webViewContainer, HostLancetType.MultiPlatformLancet)) {
            LLF(webViewContainer);
            return;
        }
        boolean zGoBack = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().goBack(webViewContainer);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(webViewContainer.getClass().getCanonicalName());
        sb.append("@");
        sb.append(webViewContainer.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.goBack: permit=");
        sb2.append(!zGoBack);
        StringBuilderCache.release(sb2);
        if (zGoBack) {
            return;
        }
        LLF(webViewContainer);
    }

    public final void LLIIIILZ(final ActionMode actionMode) {
        try {
            for (int size = actionMode.getMenu().size() - 1; -1 < size; size--) {
                CharSequence title = actionMode.getMenu().getItem(size).getTitle();
                if (title != null && StringsKt__StringsKt.contains$default(title, (CharSequence) "搜索", false, 2, (Object) null)) {
                    actionMode.getMenu().removeItem(actionMode.getMenu().getItem(size).getItemId());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.ssw1", "addActionModeOld", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        actionMode.getMenu().add("搜索").setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: X.0pt9
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem it) {
                Intrinsics.checkNotNullParameter(it, "it");
                SSWebView sSWebView = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("javascript:");
                sb.append("(function getSelectedText() {return window.getSelection().toString();})()");
                String strRelease = StringBuilderCache.release(sb);
                final SSWebView sSWebView2 = this.LIZ;
                final ActionMode actionMode2 = actionMode;
                sSWebView.evaluateJavascript(strRelease, new ValueCallback() { // from class: X.0ptB
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        final String str = (String) obj;
                        final SSWebView sSWebView3 = sSWebView2;
                        final ActionMode actionMode3 = actionMode2;
                        TimonTransmit.android_view_View_post(sSWebView3, new Runnable() { // from class: X.0ptC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                actionMode3.finish();
                                IActionModeProvider iActionModeProvider = sSWebView3.f7570m;
                                if (iActionModeProvider != null) {
                                    String it2 = str;
                                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                                    iActionModeProvider.callAction(1, StringsKt__StringsJVMKt.replace$default(it2, "\"", "", false, 4, (Object) null));
                                }
                            }
                        });
                    }
                });
                return true;
            }
        });
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            WebViewMonitorHelper.getInstance().onLoadUrl(this, url);
            C822830W9m c822830W9m = this.u;
            if (c822830W9m != null) {
                c822830W9m.LIZIZ(url);
            }
            SccDelegate sccDelegate = this.v;
            if (sccDelegate != null) {
                sccDelegate.LIZ(url);
            }
            String strLLIIIL = LLIIIL(url);
            if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
                LLFF(this, strLLIIIL);
                return;
            }
            String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(this, strLLIIIL);
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                strLLIIIL = strOnLoadUrl;
            }
            String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(this, strLLIIIL);
            if (!TextUtils.isEmpty(strOnLoadUrl2)) {
                strLLIIIL = strOnLoadUrl2;
            }
            LLFF(this, strLLIIIL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "lour", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, X.C822450W8a, android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public boolean onTouchEvent(MotionEvent event) {
        ArgusWebDelegate argusWebDelegate;
        Intrinsics.checkNotNullParameter(event, "event");
        ArgusWebDelegateAdapter argusWebDelegateAdapter = this.w;
        boolean zOnTouchEvent = false;
        if (argusWebDelegateAdapter != null && (argusWebDelegate = argusWebDelegateAdapter.LIZ) != null) {
            C1523320pdP c1523320pdP = new C1523320pdP(event, getUrl(), 2);
            c1523320pdP.LIZJ = argusWebDelegate.LIZIZ.LJIIIIZZ;
            BaseEventCenter.VerifyHandler verifyHandlerLJ = argusWebDelegate.LJ(ArgusGlobalAspect.MOTION_ON_TOUCH, c1523320pdP);
            verifyHandlerLJ.LIZJ(ArgusReportPlatform.NONE);
            AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = verifyHandlerLJ.LIZIZ;
            aspectContext.LJ = false;
            AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.ASPECT_VERIFY;
            aspectContext.LIZJ(traceType, AspectContext.Companion.TraceStage.START, null);
            AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext2 = verifyHandlerLJ.LIZIZ;
            verifyHandlerLJ.LIZIZ();
            argusWebDelegate.LIZIZ(aspectContext2);
            verifyHandlerLJ.LIZIZ.LIZJ(traceType, AspectContext.Companion.TraceStage.END, null);
            verifyHandlerLJ.LIZ(null);
            verifyHandlerLJ.LIZIZ();
        }
        WebViewEventDelegate webViewEventDelegate = this.q;
        if (webViewEventDelegate != null) {
            try {
                zOnTouchEvent = webViewEventDelegate.onTouchEvent(event);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "com_bytedance_ies_bullet_kit_web_SSWebView__onTouchEvent$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        } else if (this.h) {
            int action = event.getAction();
            if (action != 0) {
                if (action == 1 && System.currentTimeMillis() - this.f < 100) {
                    this.g = System.currentTimeMillis();
                }
            } else {
                this.f = System.currentTimeMillis();
            }
            try {
                zOnTouchEvent = super.onTouchEvent(event);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.ssw1", "com_bytedance_ies_bullet_kit_web_SSWebView__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ki.web.ssw1", "com_bytedance_ies_bullet_kit_web_SSWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void evaluateJavascript(String script, ValueCallback<String> valueCallback) {
        Intrinsics.checkNotNullParameter(script, "script");
        super.evaluateJavascript(script, valueCallback);
        C822830W9m c822830W9m = this.u;
        if (c822830W9m != null) {
            C1517380pTp c1517380pTp = c822830W9m.LIZIZ;
            c1517380pTp.getClass();
            c1517380pTp.LIZ(script);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void postUrl(String url, byte[] postData) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(postData, "postData");
        try {
            super.postUrl(LLIIIL(url), postData);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "postUrl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LLFF(WebViewContainer webViewContainer, String str) {
        if (C0WN4.LIZIZ(webViewContainer, HostLancetType.SecLinkLancet)) {
            LLII(webViewContainer, str);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(webViewContainer, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LLII(webViewContainer, str);
    }

    public static void LLII(WebViewContainer webViewContainer, String str) {
        if (!HeliosOptimize.shouldSkip(8400104, webViewContainer)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(8400104, webViewContainer, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(-1965773332);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "com/bytedance/webx/core/webview/WebViewContainer", "loadUrl", webViewContainer, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }

    public static void LLIIII(WebViewContainer webViewContainer, WebViewClient webViewClient) {
        if (!HeliosOptimize.shouldSkip(8400105, webViewContainer)) {
            Object[] objArr = {webViewClient};
            if (!HeliosOptimize.shouldSkip(8400105, webViewContainer, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/WebViewClient;)V");
                extraInfo.setHashTokenValue(297925181);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400105, "com/bytedance/webx/core/webview/WebViewContainer", "setWebViewClient", webViewContainer, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.setWebViewClient(webViewClient);
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void loadUrl(String url, Map<String, String> additionalHttpHeaders) {
        Pair<String, Map<String, String>> pair;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(additionalHttpHeaders, "additionalHttpHeaders");
        try {
            WebViewMonitorHelper.getInstance().onLoadUrl(this, url);
            C822830W9m c822830W9m = this.u;
            if (c822830W9m != null) {
                c822830W9m.LIZIZ(url);
            }
            SccDelegate sccDelegate = this.v;
            if (sccDelegate != null) {
                sccDelegate.LIZ(url);
            }
            ArgusWebDelegateAdapter argusWebDelegateAdapter = this.w;
            if (argusWebDelegateAdapter != null) {
                pair = argusWebDelegateAdapter.LJI(this, url, additionalHttpHeaders);
            } else {
                pair = new Pair<>(url, additionalHttpHeaders);
            }
            String first = pair.getFirst();
            Map<String, String> second = pair.getSecond();
            if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
                LLFFF(this, first, second);
                return;
            }
            String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(this, first);
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                first = strOnLoadUrl;
            }
            String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(this, first);
            if (!TextUtils.isEmpty(strOnLoadUrl2)) {
                first = strOnLoadUrl2;
            }
            LLFFF(this, first, second);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "lour", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback, int i) {
        this.n.LIZIZ(this.l);
        ActionMode actionMode = super.startActionMode(this.n.LIZ(callback, this, this.f7570m, this.k, this.l), i);
        if (this.i && !this.k && !this.l) {
            Intrinsics.checkNotNullExpressionValue(actionMode, "actionMode");
            LLIIIILZ(actionMode);
        }
        return actionMode;
    }

    public static void LLFII(WebViewContainer webViewContainer, WebViewClient webViewClient) throws JSONException {
        if ((webViewContainer instanceof SSWebView) && webViewClient == null) {
            IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.instance().get(IMonitorReportService.class);
            if (iMonitorReportService != null) {
                JSONObject jSONObject = new JSONObject();
                String stackTraceString = Log.getStackTraceString(new Throwable());
                if (!TextUtils.isEmpty(stackTraceString)) {
                    try {
                        jSONObject.put("stackTrace", stackTraceString);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "INVOKESPECIAL_com_bytedance_ies_bullet_kit_web_SSWebView_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                iMonitorReportService.report(new ReportInfo("bdx_web_null_webviewclient", null, "web", jSONObject, new JSONObject(), Boolean.FALSE, null, null));
                return;
            }
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLIIII(webViewContainer, webViewClient);
            return;
        }
        if (WebViewCSRFSettings.INSTANCE.get() && webViewClient != null) {
            WebSettings settings = webViewContainer.getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                settings.setUserAgentString(sb.toString());
            }
        }
        LLIIII(webViewContainer, webViewClient);
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void loadData(String data, String str, String str2) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            super.loadData(data, str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "lod", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LLFFF(WebViewContainer webViewContainer, String str, Map map) {
        if (C0WN4.LIZIZ(webViewContainer, HostLancetType.SecLinkLancet)) {
            LLIFFJFJJ(webViewContainer, str, map);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(webViewContainer, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LLIFFJFJJ(webViewContainer, str, map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LivePhotoEditExperiments.DEFAULT;
        this.h = true;
        this.j = "";
        this.n = new C1533150ptG();
        this.A = AuthUrlSourceType.Unset;
    }

    public static void LLIFFJFJJ(WebViewContainer webViewContainer, String str, Map map) {
        if (!HeliosOptimize.shouldSkip(8400104, webViewContainer)) {
            Object[] objArr = {str, map};
            if (!HeliosOptimize.shouldSkip(8400104, webViewContainer, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
                extraInfo.setHashTokenValue(-1579760162);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "com/bytedance/webx/core/webview/WebViewContainer", "loadUrl", webViewContainer, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str, (Map<String, String>) map);
    }

    public /* synthetic */ SSWebView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        WebScrollListener webScrollListener = this.o;
        if (webScrollListener != null) {
            webScrollListener.onScrollChanged(i, i2, i3, i4);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        WebViewScrollDelegate webViewScrollDelegate = this.r;
        if (webViewScrollDelegate != null) {
            try {
                webViewScrollDelegate.onOverScrolled(i, i2, z, z2);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "onOverScrolled", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void loadDataWithBaseURL(String str, String data, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            super.loadDataWithBaseURL(str, data, str2, str3, str4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.ssw1", "loadDataWithBaseURL", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        WebOverScrollByListener webOverScrollByListener = this.p;
        if (webOverScrollByListener != null) {
            webOverScrollByListener.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }
}
