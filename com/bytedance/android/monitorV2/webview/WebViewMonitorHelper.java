package com.bytedance.android.monitorV2.webview;

import O.O;
import X.C1519810pXk;
import X.C1519820pXl;
import X.C1546900qFR;
import X.C1563850qgm;
import X.C1GWA;
import X.C1GXD;
import X.C1GXP;
import X.C2337961GWx;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.DataReporter;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.dataprocessor.TypedDataDispatcher;
import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.entity.ContainerNativeInfo;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.entity.FetchError;
import com.bytedance.android.monitorV2.entity.JSBError;
import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.standard.ContainerError;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class WebViewMonitorHelper implements IWebViewMonitorHelper {
    public static final WebViewMonitorHelper LJFF = new WebViewMonitorHelper();
    public boolean LIZ;
    public final boolean LIZIZ = true;
    public final boolean LIZJ = true;
    public final C1GXD LIZLLL = new C1GXD();
    public boolean LJ = false;

    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    public final void handleCollectEvent(View view, String str, Object obj) {
    }

    @Override // com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper
    public final void onClientOffline(WebView webView, String str, boolean z) {
    }

    @Override // com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper
    public final void onOffline(WebView webView, String str, boolean z) {
    }

    @Override // com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper
    public final void report() {
    }

    public static IWebViewMonitorHelper getInstance() {
        return LJFF;
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IMonitorConfig
    public final IWebViewMonitorHelper.Config buildConfig() {
        return new IWebViewMonitorHelper.Config();
    }

    public final SwitchConfig LIZLLL() {
        return HybridMultiMonitor.getInstance().getHybridSettingManager().getSwitch();
    }

    public final boolean LJIILIIL() {
        if (this.LIZ && this.LIZJ && LIZLLL().isWebEnableTTWebDelegate()) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJJI() {
        boolean z;
        if (this.LIZIZ && LIZLLL().isEnableMonitor() && LIZLLL().isWebEnableMonitor()) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJ != z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitor enabled: ");
            sb.append(z);
            MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
            this.LJ = z;
        }
        return z;
    }

    public WebViewMonitorHelper() {
        ContainerStandardApi.INSTANCE.registerAction("web", this);
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.TTWebSdk");
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("registerGlobalWebViewHandler", InvocationHandler.class).invoke(null, new InvocationHandler() { // from class: X.1GW4
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    String str;
                    Integer num;
                    HashMap map;
                    Object[] objArr2;
                    try {
                        str = (String) objArr[0];
                        num = (Integer) objArr[1];
                        map = (HashMap) objArr[2];
                        objArr2 = (Object[]) map.get("args");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.ttw3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        ExceptionUtil.handleException(th);
                    }
                    if (!((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJIILIIL()) {
                        return null;
                    }
                    if (!"ttwebviewdelegate".equals(str) && 1 != num.intValue()) {
                        return null;
                    }
                    if ("init".equals(map.get("name"))) {
                        MonitorLog.i("TTWebViewDelegateHandler", "handleViewCreate: " + MonitorLog.getSafeWebViewString((WebView) objArr2[0]));
                        ((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJIIJ((WebView) objArr2[0]);
                        return null;
                    }
                    if ("loadUrl".equals(map.get("name"))) {
                        MonitorLog.i("TTWebViewDelegateHandler", "onLoadUrl: " + objArr2[1]);
                        ((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJIILJJIL((WebView) objArr2[0], (String) objArr2[1]);
                        return null;
                    }
                    if ("goBack".equals(map.get("name"))) {
                        MonitorLog.i("TTWebViewDelegateHandler", "goBack: " + MonitorLog.getSafeWebViewString((WebView) objArr2[0]));
                        ((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJ((WebView) objArr2[0]);
                        return null;
                    }
                    if ("reload".equals(map.get("name"))) {
                        MonitorLog.i("TTWebViewDelegateHandler", "reload: " + MonitorLog.getSafeWebViewString((WebView) objArr2[0]));
                        WebViewMonitorHelper webViewMonitorHelper = (WebViewMonitorHelper) WebViewMonitorHelper.getInstance();
                        webViewMonitorHelper.getClass();
                        return null;
                    }
                    if ("destroy".equals(map.get("name"))) {
                        MonitorLog.i("TTWebViewDelegateHandler", "destroy: " + MonitorLog.getSafeWebViewString((WebView) objArr2[0]));
                        ((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LIZJ((WebView) objArr2[0]);
                        return null;
                    }
                    return null;
                }
            });
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("registerGlobalWebViewHandler", InvocationHandler.class).invoke(null, new InvocationHandler() { // from class: X.1GW5
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    String str;
                    Integer num;
                    HashMap map;
                    Object[] objArr2;
                    try {
                        str = (String) objArr[0];
                        num = (Integer) objArr[1];
                        map = (HashMap) objArr[2];
                        objArr2 = (Object[]) map.get("args");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.ttw1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        ExceptionUtil.handleException(th);
                    }
                    if (!((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJIILIIL()) {
                        return null;
                    }
                    if (!"ttwebviewdelegate".equals(str) && 1 != num.intValue()) {
                        return null;
                    }
                    if ("onPageStarted".equals(map.get("name"))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onPageStarted:");
                        sb.append(objArr2[1]);
                        MonitorLog.i("TTWebViewClientDelegateHandler", StringBuilderCache.release(sb));
                        ((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJIILLIIL((WebView) objArr2[0], (String) objArr2[1]);
                        return null;
                    }
                    if ("onPageFinished".equals(map.get("name"))) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onPageFinished: ");
                        sb2.append(objArr2[1]);
                        MonitorLog.i("TTWebViewClientDelegateHandler", StringBuilderCache.release(sb2));
                        ((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJIILL((WebView) objArr2[0], (String) objArr2[1]);
                        return null;
                    }
                    if ("onReceivedError".equals(map.get("name")) && objArr2.length == 3) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("handleRequestError: ");
                        sb3.append(MonitorLog.getSafeWebViewString((WebView) objArr2[0]));
                        sb3.append(", error: ");
                        sb3.append(objArr2[2]);
                        MonitorLog.i("TTWebViewClientDelegateHandler", StringBuilderCache.release(sb3));
                        ((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJII((WebView) objArr2[0], (WebResourceRequest) objArr2[1], (WebResourceError) objArr2[2]);
                        return null;
                    }
                    if ("onReceivedError".equals(map.get("name")) && objArr2.length == 4) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("handleRequestError: ");
                        sb4.append(MonitorLog.getSafeWebViewString((WebView) objArr2[0]));
                        sb4.append(", errorCode: ");
                        sb4.append(objArr2[1]);
                        MonitorLog.i("TTWebViewClientDelegateHandler", StringBuilderCache.release(sb4));
                        WebViewMonitorHelper webViewMonitorHelper = (WebViewMonitorHelper) WebViewMonitorHelper.getInstance();
                        WebView webView = (WebView) objArr2[0];
                        ((Integer) objArr2[1]).intValue();
                        webViewMonitorHelper.LJIIIIZZ(webView, (String) objArr2[2], (String) objArr2[3]);
                        return null;
                    }
                    if ("onReceivedHttpError".equals(map.get("name")) && objArr2.length == 3) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("handleRequestHttpError: ");
                        sb5.append(MonitorLog.getSafeWebViewString((WebView) objArr2[0]));
                        sb5.append(", request: ");
                        sb5.append(objArr2[1]);
                        MonitorLog.i("TTWebViewClientDelegateHandler", StringBuilderCache.release(sb5));
                        ((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJIIIZ((WebView) objArr2[0], (WebResourceRequest) objArr2[1], (WebResourceResponse) objArr2[2]);
                        return null;
                    }
                    if ("onRenderProcessGone".equals(map.get("name")) && objArr2.length == 2) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("handleRenderProcessGone: ");
                        sb6.append(MonitorLog.getSafeWebViewString((WebView) objArr2[0]));
                        sb6.append(", detail: ");
                        sb6.append(objArr2[1]);
                        MonitorLog.i("TTWebViewClientDelegateHandler", StringBuilderCache.release(sb6));
                        ((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJI((WebView) objArr2[0], (RenderProcessGoneDetail) objArr2[1]);
                        return null;
                    }
                    return null;
                }
            });
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("registerGlobalWebViewHandler", InvocationHandler.class).invoke(null, new InvocationHandler() { // from class: X.1GW3
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    String str;
                    Integer num;
                    HashMap map;
                    Object[] objArr2;
                    try {
                        str = (String) objArr[0];
                        num = (Integer) objArr[1];
                        map = (HashMap) objArr[2];
                        objArr2 = (Object[]) map.get("args");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.ttw6", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        ExceptionUtil.handleException(th);
                    }
                    if (!((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJIILIIL()) {
                        return null;
                    }
                    if (("ttwebviewdelegate".equals(str) || 1 == num.intValue()) && "onProgressChanged".equals(map.get("name")) && objArr2.length == 2) {
                        MonitorLog.i("TTWebChromeClientDelegateHandler", "onProgressChanged: " + MonitorLog.getSafeWebViewString((WebView) objArr2[0]) + ", newProgress: " + objArr2[1]);
                        ((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJIIZILJ((WebView) objArr2[0], ((Integer) objArr2[1]).intValue());
                        return null;
                    }
                    return null;
                }
            });
            this.LIZ = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "regttwevdel2", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZ = false;
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper
    public final void handleFetchSuccess(WebView webView) {
        LJIIJJI();
    }

    public static boolean LJIIL(WebResourceRequest webResourceRequest) {
        Uri url;
        String path;
        if (webResourceRequest != null && !webResourceRequest.isForMainFrame() && (url = webResourceRequest.getUrl()) != null && (path = url.getPath()) != null) {
            return path.endsWith("favicon.ico");
        }
        return false;
    }

    public final void LIZJ(WebView webView) {
        try {
            if (!LJIIJJI()) {
                return;
            }
            this.LIZLLL.LJIILJJIL(webView);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "desinn", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    public final void LJIIJ(WebView webView) {
        try {
            if (!LJIIJJI() || webView == null) {
                return;
            }
            this.LIZLLL.LJIILIIL(webView);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hvcinn", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper
    public final void initConfig(IWebViewMonitorHelper.Config config) {
        try {
            addConfig(config);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "incon", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IMonitorConfig
    public final void removeConfig(String... webViewClassesNames) {
        C1GXD c1gxd = this.LIZLLL;
        c1gxd.getClass();
        Intrinsics.checkNotNullParameter(webViewClassesNames, "webViewClassesNames");
        for (String str : webViewClassesNames) {
            TypeIntrinsics.asMutableMap(c1gxd.LIZ).remove(str);
        }
    }

    public final void LJ(WebView webView) {
        try {
            if (!LJIIJJI() || !this.LIZLLL.LJI(webView)) {
                return;
            }
            C1GXD c1gxd = this.LIZLLL;
            c1gxd.getClass();
            Intrinsics.checkNotNullParameter(webView, "webView");
            WebViewDataManager webViewDataManagerLJ = c1gxd.LJ(webView);
            webViewDataManagerLJ.LJ();
            webViewDataManagerLJ.LJII(false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "gobacinn", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void destroy(WebView webView) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy: ");
        sb.append(MonitorLog.getSafeWebViewString(webView));
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL() && this.LIZLLL.LJII(webView)) {
            return;
        }
        LIZJ(webView);
    }

    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    public final C1546900qFR getUnifyInfo(View view) {
        C1546900qFR c1546900qFR;
        if (view != null) {
            if (view instanceof WebView) {
                C1GXD c1gxd = this.LIZLLL;
                WebView webView = (WebView) view;
                c1gxd.getClass();
                Intrinsics.checkNotNullParameter(webView, "webView");
                NavigationDataManager navigationDataManager = c1gxd.LJ(webView).LJI;
                if (navigationDataManager == null || (c1546900qFR = navigationDataManager.LJIIIZ) == null) {
                    return new C1546900qFR(new NativeCommon());
                }
                return c1546900qFR;
            }
            return new C1546900qFR(new NativeCommon());
        }
        return new C1546900qFR(new NativeCommon());
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void goBack(WebView webView) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("goBack: ");
        sb.append(MonitorLog.getSafeWebViewString(webView));
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL() && this.LIZLLL.LJII(webView)) {
            return;
        }
        LJ(webView);
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void handleViewCreate(WebView webView) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleViewCreate: ");
        sb.append(MonitorLog.getSafeWebViewString(webView));
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL() && this.LIZLLL.LJII(webView)) {
            return;
        }
        LJIIJ(webView);
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void reload(WebView webView) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reload: ");
        sb.append(MonitorLog.getSafeWebViewString(webView));
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL()) {
            this.LIZLLL.LJII(webView);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IMonitorConfig
    public final void addConfig(IWebViewMonitorHelper.Config config) {
        C1GXD c1gxd = this.LIZLLL;
        c1gxd.getClass();
        if (config != null) {
            try {
                IWebViewMonitorHelper.Config configLIZ = C1GXD.LIZ(config);
                String[] strArr = configLIZ.LIZIZ;
                if (strArr != null && strArr.length != 0) {
                    for (String objKey : strArr) {
                        HashMap<String, IWebViewMonitorHelper.Config> map = c1gxd.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(objKey, "objKey");
                        map.put(objKey, configLIZ);
                    }
                }
                String[] strArr2 = configLIZ.LIZ;
                if (strArr2 != null && strArr2.length != 0) {
                    for (String str : strArr2) {
                        c1gxd.LIZ.put(str, configLIZ);
                    }
                }
                c1gxd.LIZJ.clear();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon1.we.web19", "acon", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionUtil.handleException(e);
            }
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void onAttachedToWindow(WebView webView) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(webView.getClass().getSimpleName());
        sb.append(" attachToWindow, container: ");
        sb.append(webView.getContext().getClass().getName());
        sb.append(", isTTWebEnable: ");
        sb.append(LJIILIIL());
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL() && this.LIZLLL.LJII(webView)) {
            return;
        }
        try {
            if (LJIIJJI() && this.LIZLLL.LJI(webView)) {
                this.LIZLLL.LJIIIIZZ(webView);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "oatt1twiinn", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    public final void LJIILL(WebView webView, String str) {
        try {
            if (!this.LIZLLL.LJI(webView)) {
                return;
            }
            this.LIZLLL.LJIIJ(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "opagfin2inn", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    public final void customReport(View view, CustomInfo customInfo) {
        if (view instanceof WebView) {
            customReport((WebView) view, customInfo);
        } else {
            MonitorLog.e("WebViewMonitorHelper", "customReport: view not match WebView");
        }
    }

    public final void LJIILJJIL(WebView webView, String str) {
        try {
            if (!LJIIJJI() || !this.LIZLLL.LJI(webView) || str.contains("javascript:")) {
                return;
            }
            this.LIZLLL.LJIIIZ(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "olourinn", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    public final void LJIILLIIL(WebView webView, String str) {
        CommonEvent commonEvent = new CommonEvent("navigationStart");
        try {
            commonEvent.LIZIZ();
            if (webView == null) {
                return;
            }
            if (!this.LIZLLL.LJI(webView)) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
            } else {
                commonEvent.getNativeBase().url = str;
                this.LIZLLL.LJIIJJI(webView, commonEvent);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "opagsta7inn", "java/lang/Throwable", ProfileManager.VERSION);
            commonEvent.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
            ExceptionUtil.handleException(th);
        }
    }

    public final void LJIIZILJ(WebView webView, int i) {
        try {
            if (LJIIJJI() && webView != null) {
                try {
                    if (this.LIZLLL.LJI(webView)) {
                        this.LIZLLL.LJIIL(webView, i);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hpro2cha1", "java/lang/Throwable", ProfileManager.VERSION);
                    ExceptionUtil.handleException(th);
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.mon1.we.web2", "opro2cha1inn", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th2);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebCustom
    public final void customReport(WebView webView, CustomInfo customInfo) {
        CustomEvent customEvent = new CustomEvent(customInfo);
        if (!LJIIJJI()) {
            customEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
            return;
        }
        if (webView == null) {
            TypedDataDispatcher typedDataDispatcher = DataReporter.LIZ;
            DataReporter.LJI(customEvent, Boolean.TRUE);
        } else if (!this.LIZLLL.LJI(webView)) {
            customEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
        } else {
            this.LIZLLL.LIZJ(webView, customEvent);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void onLoadUrl(WebView webView, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUrl: ");
        sb.append(str);
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL() && this.LIZLLL.LJII(webView)) {
            return;
        }
        LJIILJJIL(webView, str);
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void onPageFinished(WebView webView, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageFinished: ");
        sb.append(str);
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL() && this.LIZLLL.LJII(webView)) {
            return;
        }
        LJIILL(webView, str);
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void onPageStarted(WebView webView, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageStarted:");
        sb.append(str);
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL() && this.LIZLLL.LJII(webView)) {
            return;
        }
        LJIILLIIL(webView, str);
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void onProgressChanged(WebView webView, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgressChanged: ");
        sb.append(MonitorLog.getSafeWebViewString(webView));
        sb.append(", newProgress: ");
        sb.append(i);
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL() && this.LIZLLL.LJII(webView)) {
            return;
        }
        LJIIZILJ(webView, i);
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebExtension
    public final void forceReport(WebView webView, String reportEvent) {
        MonitorLog.i("WebViewMonitorHelper", O.C("forceReport: ", MonitorLog.getSafeWebViewString(webView), ", reportType: ", reportEvent));
        try {
            if (!LJIIJJI() || webView == null || !this.LIZLLL.LJI(webView)) {
                return;
            }
            C1GXD c1gxd = this.LIZLLL;
            Intrinsics.checkNotNullParameter(reportEvent, "reportEvent");
            WebViewDataManager webViewDataManagerLJ = c1gxd.LJ(webView);
            if (Intrinsics.areEqual("report_blank_detect", reportEvent)) {
                webViewDataManagerLJ.LJ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "for2r", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void handleFetchError(WebView webView, FetchError fetchError) {
        CommonEvent commonEvent = new CommonEvent("fetchError");
        commonEvent.LIZIZ();
        try {
            if (!LJIIJJI()) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                return;
            }
            if (webView == null) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.PARAM_EXCEPTION);
                return;
            }
            if (!this.LIZLLL.LJI(webView)) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                return;
            }
            if (!LIZLLL().isWebEnableFetch()) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            fetchError.LIZ(jSONObject);
            LJFF(webView, commonEvent, jSONObject);
            LJIJ(webView, commonEvent, fetchError.requestErrorCode, fetchError.requestErrorMsg);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hfeter", "java/lang/Throwable", ProfileManager.VERSION);
            commonEvent.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebExtension
    public final void handleJSBError(WebView webView, JSBError jSBError) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleJSBError: ");
        sb.append(MonitorLog.getSafeWebViewString(webView));
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        CommonEvent commonEvent = new CommonEvent("jsbError");
        commonEvent.LIZIZ();
        try {
            if (!LJIIJJI()) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                return;
            }
            if (webView == null) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.PARAM_EXCEPTION);
                return;
            }
            if (!this.LIZLLL.LJI(webView)) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
            } else if (!LIZLLL().isWebEnableJSB()) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
            } else {
                LJFF(webView, commonEvent, C1519820pXl.LIZIZ(jSBError));
                LJIJ(webView, commonEvent, jSBError.errorCode, jSBError.errorMessage);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hjsber", "java/lang/Throwable", ProfileManager.VERSION);
            commonEvent.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper
    public final void handleJSBInfo(WebView webView, C1519810pXk c1519810pXk) {
        MonitorLog.i("WebViewMonitorHelper", O.C("handleJSBInfo: ", MonitorLog.getSafeWebViewString(webView)));
        CommonEvent commonEvent = new CommonEvent("jsbPerf");
        commonEvent.LIZIZ();
        try {
            if (!LJIIJJI()) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                return;
            }
            if (webView == null) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.PARAM_EXCEPTION);
                return;
            }
            if (!this.LIZLLL.LJI(webView)) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
            } else if (!LIZLLL().isWebEnableJSB()) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
            } else {
                LJFF(webView, commonEvent, C1519820pXl.LIZ(c1519810pXk));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hjsbi", "java/lang/Throwable", ProfileManager.VERSION);
            commonEvent.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
            ExceptionUtil.handleException(th);
        }
    }

    public final void LJI(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        CommonEvent commonEvent = new CommonEvent("nativeError");
        commonEvent.LIZIZ();
        try {
            if (!LJIIJJI()) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                return;
            }
            if (webView != null && renderProcessGoneDetail != null && !TextUtils.isEmpty(webView.getUrl())) {
                if (!this.LIZLLL.LJI(webView)) {
                    commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                    return;
                }
                this.LIZLLL.LJFF(webView, renderProcessGoneDetail);
                String strRelease = "";
                if (Build.VERSION.SDK_INT >= 26) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append("cause by ");
                    String strRelease2 = StringBuilderCache.release(sb);
                    if (renderProcessGoneDetail.didCrash()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease2);
                        sb2.append("crash");
                        strRelease = StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease2);
                        sb3.append("system");
                        strRelease = StringBuilderCache.release(sb3);
                    }
                }
                LJFF(webView, commonEvent, C1519820pXl.LIZJ(webView.getUrl(), -10000, null, strRelease, null));
                LJIJ(webView, commonEvent, -10000, strRelease);
                return;
            }
            commonEvent.onEventTerminated(HybridEvent.TerminateType.PARAM_EXCEPTION);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hrenprgoninn", "java/lang/Throwable", ProfileManager.VERSION);
            commonEvent.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        onPageStarted(webView, str);
    }

    @Override // com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper
    public final void addContext(WebView webView, String str, Object obj) throws JSONException {
        addContext(webView, str, String.valueOf(obj));
    }

    public final void LJFF(WebView webView, CommonEvent event, JSONObject jSONObject) {
        C1GXD c1gxd = this.LIZLLL;
        c1gxd.getClass();
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(event, "event");
        NavigationDataManager navigationDataManager = c1gxd.LJ(webView).LJI;
        if (navigationDataManager != null) {
            navigationDataManager.LJII(event, jSONObject);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        event.onEventTerminated(HybridEvent.TerminateType.INVALID_CASE);
    }

    public final void LJIIIIZZ(WebView webView, String str, String str2) {
        CommonEvent commonEvent = new CommonEvent("nativeError");
        commonEvent.LIZIZ();
        try {
            if (!LJIIJJI()) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
            } else {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.PARAM_EXCEPTION);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hreerinn", "java/lang/Throwable", ProfileManager.VERSION);
            commonEvent.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IBusinessCustom
    public final void addContext(WebView webView, String key, String value) throws JSONException {
        if (!LJIIJJI() || !this.LIZLLL.LJI(webView)) {
            return;
        }
        C1GXD c1gxd = this.LIZLLL;
        c1gxd.getClass();
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        NavigationDataManager navigationDataManager = c1gxd.LJ(webView).LJI;
        if (navigationDataManager != null) {
            navigationDataManager.LJI.addContext(key, value);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void handleRequestHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRequestHttpError: ");
        sb.append(MonitorLog.getSafeWebViewString(webView));
        sb.append(", request: ");
        sb.append(webResourceRequest);
        sb.append(", statusCode: ");
        sb.append(webResourceResponse.getStatusCode());
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL() && this.LIZLLL.LJII(webView)) {
            return;
        }
        LJIIIZ(webView, webResourceRequest, webResourceResponse);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if (r5.LJJIFFI.LIZJ.get() != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getPerformance(android.view.View r7, int r8, kotlin.jvm.functions.Function1<? super org.json.JSONObject, kotlin.Unit> r9) {
        /*
            r6 = this;
            if (r7 == 0) goto L61
            boolean r0 = r7 instanceof android.webkit.WebView
            if (r0 == 0) goto L58
            X.1GXD r1 = r6.LIZLLL
            android.webkit.WebView r7 = (android.webkit.WebView) r7
            r1.getClass()
            java.lang.String r0 = "webView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "performanceCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.android.monitorV2.webview.WebViewDataManager r0 = r1.LJ(r7)
            com.bytedance.android.monitorV2.webview.NavigationDataManager r5 = r0.LJI
            if (r5 == 0) goto L34
            if (r8 == 0) goto L50
            r0 = 1
            r3 = 0
            if (r8 != r0) goto L3d
            long r1 = r5.LJJIII
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto L46
        L2c:
            r5.LJJIIJ = r8
            r5.LJJIIJZLJL = r9
        L30:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L3c
        L34:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r9.invoke(r0)
        L3c:
            return
        L3d:
            r0 = 2
            if (r8 != r0) goto L2c
            long r1 = r5.LJJII
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L2c
        L46:
            X.0qOC r0 = r5.LJJIFFI
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.LIZJ
            boolean r0 = r0.get()
            if (r0 != 0) goto L2c
        L50:
            org.json.JSONObject r0 = r5.LIZIZ()
            r9.invoke(r0)
            goto L30
        L58:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r9.invoke(r0)
            return
        L61:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r9.invoke(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.webview.WebViewMonitorHelper.getPerformance(android.view.View, int, kotlin.jvm.functions.Function1):void");
    }

    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    public final void handleNativeInfo(View view, String str, JSONObject jSONObject) {
        if (view instanceof WebView) {
            WebView webView = (WebView) view;
            MonitorLog.i("WebViewMonitorHelper", O.C("handleNativeInfo: eventTYpe: ", str));
            CommonEvent commonEvent = new CommonEvent(str);
            commonEvent.LIZIZ();
            try {
                if (!LJIIJJI()) {
                    commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                    return;
                }
                if (webView == null) {
                    commonEvent.onEventTerminated(HybridEvent.TerminateType.PARAM_EXCEPTION);
                    return;
                } else if (!this.LIZLLL.LJI(webView)) {
                    commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                    return;
                } else {
                    LJFF(webView, commonEvent, jSONObject);
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hnati", "java/lang/Throwable", ProfileManager.VERSION);
                commonEvent.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
                ExceptionUtil.handleException(th);
                return;
            }
        }
        MonitorLog.e("WebViewMonitorHelper", "handleNativeInfo: view not match WebView");
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void handleRequestError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRequestError: ");
        sb.append(MonitorLog.getSafeWebViewString(webView));
        sb.append(", errorCode: ");
        sb.append(webResourceError.getErrorCode());
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL() && this.LIZLLL.LJII(webView)) {
            return;
        }
        LJII(webView, webResourceRequest, webResourceError);
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebExtension
    public final void reportEvent(WebView webView, String str, int i) {
        MonitorLog.i("WebViewMonitorHelper", O.C("reportEvent: ", MonitorLog.getSafeWebViewString(webView), ", type: ", str));
        try {
            if (!LJIIJJI() || webView == null || !this.LIZLLL.LJI(webView)) {
                return;
            }
            WebViewDataManager webViewDataManagerLJ = this.LIZLLL.LJ(webView);
            if (str != null) {
                webViewDataManagerLJ.LJIILJJIL.put(str, Integer.valueOf(i));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "re", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    public final void LJII(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        CommonEvent commonEvent = new CommonEvent("nativeError");
        commonEvent.LIZIZ();
        try {
            if (!LJIIJJI()) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                return;
            }
            if (webView != null && webResourceRequest != null && webResourceError != null) {
                if (LJIIL(webResourceRequest)) {
                    commonEvent.onEventTerminated(HybridEvent.TerminateType.INVALID_CASE);
                    return;
                }
                if (!this.LIZLLL.LJI(webView)) {
                    commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                    return;
                }
                LJFF(webView, commonEvent, C1519820pXl.LIZJ(webResourceRequest.getUrl().toString(), Integer.valueOf(webResourceError.getErrorCode()), 0, webResourceError.getDescription().toString(), Boolean.valueOf(webResourceRequest.isForMainFrame())));
                LJIJ(webView, commonEvent, webResourceError.getErrorCode(), webResourceError.getDescription().toString());
                return;
            }
            commonEvent.onEventTerminated(HybridEvent.TerminateType.PARAM_EXCEPTION);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hreerinn", "java/lang/Throwable", ProfileManager.VERSION);
            commonEvent.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
            ExceptionUtil.handleException(th);
        }
    }

    public final void LJIIIZ(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        CommonEvent commonEvent = new CommonEvent("nativeError");
        commonEvent.LIZIZ();
        try {
            if (!LJIIJJI()) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                return;
            }
            if (webView != null && webResourceRequest != null && webResourceResponse != null) {
                if (LJIIL(webResourceRequest)) {
                    commonEvent.onEventTerminated(HybridEvent.TerminateType.INVALID_CASE);
                    return;
                }
                if (!this.LIZLLL.LJI(webView)) {
                    commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                    return;
                }
                String string = webResourceRequest.getUrl().toString();
                Boolean boolValueOf = Boolean.valueOf(webResourceRequest.isForMainFrame());
                LJFF(webView, commonEvent, C1519820pXl.LIZJ(string, 0, Integer.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getReasonPhrase(), boolValueOf));
                LJIJ(webView, commonEvent, webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase());
                return;
            }
            commonEvent.onEventTerminated(HybridEvent.TerminateType.PARAM_EXCEPTION);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hrehterinn", "java/lang/Throwable", ProfileManager.VERSION);
            commonEvent.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
            ExceptionUtil.handleException(th);
        }
    }

    public final void LJIJ(WebView webView, CommonEvent event, int i, String str) {
        C1GXD c1gxd = this.LIZLLL;
        c1gxd.getClass();
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(event, "event");
        NavigationDataManager navigationDataManager = c1gxd.LJ(webView).LJI;
        if (navigationDataManager != null) {
            C1546900qFR c1546900qFR = navigationDataManager.LJIIIZ;
            if (str == null) {
                str = "";
            }
            c1546900qFR.LIZJ(event, i, str);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebviewLifeCycle
    public final void handleRequestError(WebView webView, int i, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRequestError: ");
        sb.append(MonitorLog.getSafeWebViewString(webView));
        sb.append(", errorCode: ");
        sb.append(i);
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (LJIILIIL() && this.LIZLLL.LJII(webView)) {
            return;
        }
        LJIIIIZZ(webView, str, str2);
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebExtension
    public final void LIZIZ(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        boolean z;
        try {
            CustomInfo.Builder builder = new CustomInfo.Builder(O.C("pia_", str));
            builder.setCategory(jSONObject);
            builder.setMetric(jSONObject2);
            builder.setExtra(null);
            builder.setCommon(null);
            builder.setSample(3);
            final CustomInfo customInfoBuild = builder.build();
            CustomEvent customEvent = new CustomEvent(customInfoBuild) { // from class: X.1GYd
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(customInfoBuild);
                    Intrinsics.checkNotNullParameter(customInfoBuild, "customInfo");
                }
            };
            if (LJIIJJI() && this.LIZLLL.LJI(webView)) {
                z = false;
            } else {
                z = true;
            }
            customEvent.LJIIIIZZ(z, HybridEvent.TerminateType.SWITCH_OFF);
            if (z) {
                return;
            }
            if (webView == null) {
                TypedDataDispatcher typedDataDispatcher = DataReporter.LIZ;
                DataReporter.LJI(customEvent, Boolean.TRUE);
            } else {
                this.LIZLLL.LIZJ(webView, customEvent);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hpiai", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    public final void handleContainerError(View view, String str, ContainerBase containerBase, ContainerError containerError) {
        CommonEvent commonEvent = new CommonEvent("containerError");
        commonEvent.LIZIZ();
        try {
            if (!LJIIJJI()) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                return;
            }
            if (view != null) {
                if (view instanceof WebView) {
                    commonEvent.LJIILLIIL = containerError.toContainerInfo();
                    LJFF((WebView) view, commonEvent, null);
                    return;
                }
                return;
            }
            commonEvent.LJII = containerBase;
            commonEvent.LJIILLIIL = containerError.toContainerInfo();
            C1GWA c1gwa = new C1GWA();
            c1gwa.virtualAid = containerError.getVirtualAid();
            c1gwa.containerType = "web";
            C1563850qgm.LIZ(str, null, c1gwa);
            commonEvent.LJFF = c1gwa;
            commonEvent.LJIILL = new ContainerNativeInfo();
            TypedDataDispatcher typedDataDispatcher = DataReporter.LIZ;
            DataReporter.LJ(commonEvent, null, Boolean.TRUE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web2", "hcon4er", "java/lang/Throwable", ProfileManager.VERSION);
            commonEvent.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebExtension
    public final void LIZ(String eventType, String engineHash, String url, Map<String, Object> map) {
        C1GXD c1gxd = this.LIZLLL;
        c1gxd.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(engineHash, "engineHash");
        Intrinsics.checkNotNullParameter(url, "url");
        WebViewDataManager webViewDataManager = c1gxd.LIZLLL.get(engineHash);
        if (webViewDataManager != null) {
            WebViewRootManager webViewRootManager = (WebViewRootManager) webViewDataManager.LJIJJ.getValue();
            NavigationDataManager navigationDataManager = webViewDataManager.LJI;
            webViewRootManager.getClass();
            if (Intrinsics.areEqual(webViewRootManager.LIZ, webViewRootManager.LIZJ)) {
                if (Intrinsics.areEqual(eventType, "anniex_ssp_pv")) {
                    webViewRootManager.LIZIZ().add(url);
                    try {
                        C1GXP c1gxp = new C1GXP();
                        webViewRootManager.LIZ(c1gxp, url, navigationDataManager);
                        c1gxp.LIZ = webViewRootManager.LIZLLL;
                        Method method = C2337961GWx.LIZ;
                        JSONObject jsonObject = c1gxp.toJsonObject();
                        Intrinsics.checkNotNullExpressionValue(jsonObject, "nativeCommon.toJsonObject()");
                        C2337961GWx.LJ("anniex_ssp_pv", jsonObject);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.mon1.we.web44", "rssppv", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
                if (Intrinsics.areEqual(eventType, "anniex_ssp_res_loader_info")) {
                    try {
                        C1GXP c1gxp2 = new C1GXP();
                        webViewRootManager.LIZ(c1gxp2, url, navigationDataManager);
                        if (map != null) {
                            Object obj = map.get("res_format_src");
                            if (obj != null) {
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                c1gxp2.LJII = (String) obj;
                            }
                            Object obj2 = map.get("res_full_src");
                            if (obj2 != null) {
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                c1gxp2.LJIIIIZZ = (String) obj2;
                            }
                            Object obj3 = map.get("res_from");
                            if (obj3 != null) {
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                c1gxp2.LJIIIZ = (String) obj3;
                            }
                            Object obj4 = map.get("res_size");
                            if (obj4 != null) {
                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                                c1gxp2.LJIIJ = (Integer) obj4;
                            }
                            Object obj5 = map.get("res_type");
                            if (obj5 != null) {
                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                                c1gxp2.LJIIJJI = (String) obj5;
                            }
                            Object obj6 = map.get("request_method");
                            if (obj6 != null) {
                                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
                                c1gxp2.LJIIL = (String) obj6;
                            }
                        }
                        c1gxp2.LIZ = webViewRootManager.LJ;
                        Method method2 = C2337961GWx.LIZ;
                        JSONObject jsonObject2 = c1gxp2.toJsonObject();
                        Intrinsics.checkNotNullExpressionValue(jsonObject2, "nativeCommon.toJsonObject()");
                        C2337961GWx.LJ("anniex_ssp_res_loader_info", jsonObject2);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.mon1.we.web44", "rsspres4loi", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebCustom
    public final void customReport(WebView webView, String str, String str2, String str3, String str4, String str5, String str6) {
        customReport(webView, str, str2, JsonUtils.safeToJsonOb(str3), JsonUtils.safeToJsonOb(str4), JsonUtils.safeToJsonOb(str5), null, 0);
    }

    @Override // com.bytedance.android.monitorV2.webview.base.IWebCustom
    public final void customReport(WebView webView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("custom final: bid: ");
        sb.append("");
        sb.append(", url: ");
        sb.append(str);
        sb.append(", eventName: ");
        sb.append(str2);
        MonitorLog.i("WebViewMonitorHelper", StringBuilderCache.release(sb));
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        if (i < 0 || i > 8) {
            i = 8;
        }
        CustomInfo.Builder builder = new CustomInfo.Builder(str2);
        builder.setBid("");
        builder.setUrl(str);
        builder.setCategory(jSONObject);
        builder.setMetric(jSONObject2);
        builder.setExtra(jSONObject3);
        builder.setCommon(jSONObject4);
        builder.setSample(i);
        customReport(webView, builder.build());
    }
}
