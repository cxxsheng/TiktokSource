package com.ss.android.ugc.aweme.crossplatform.platform.webview;

import X.AbstractC1546500qEn;
import X.C01Z8;
import X.C02DA;
import X.C0WHR;
import X.C0WN4;
import X.C0WV1;
import X.C0XNL;
import X.C1512960pMh;
import X.C1520180pYL;
import X.C1545000qCN;
import X.C1546420qEf;
import X.C1551570qMy;
import X.C1555040qSZ;
import X.C1GZE;
import X.C235300om;
import X.C471320ITn;
import X.C817950Vw6;
import X.C817960Vw7;
import X.C895903Vi;
import X.InterfaceC1546400qEd;
import X.InterfaceC1546430qEg;
import X.InterfaceC1546520qEp;
import X.InterfaceC1546530qEq;
import X.InterfaceC1546540qEr;
import X.InterfaceC892980Ytp;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.web.jsbridge2.ISafeWebView;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.webx.monitor.jsb2.MonitorJSBListener;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ad.model.AdLandingPageConfig;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.crossplatform.HybridRegistryProvider;
import com.ss.android.ugc.aweme.crossplatform.monitor.MonitorSessionManager;
import com.ss.android.ugc.aweme.crossplatform.platform.webview.SingleWebView;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.global.config.settings.pojo.HybridMonitorConfig;
import com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession;
import com.ss.android.ugc.aweme.lancet.H5UrlCheckLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.web.jsbridge.IHybridRegistryProvider;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS1016S0100000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class SingleWebView extends WebView implements ISafeWebView, ByteXGenericLifecycleObserver {
    public Map<String, String> additionReportParams;
    public AbstractC1546500qEn baseJsMessageHandler;
    public boolean canScrollVertically;
    public final Lazy chromeVersion$delegate;
    public C1546420qEf contextProviderFactory;
    public boolean disableIntercept;
    public C471320ITn[] disableInterceptRegionList;
    public boolean enableScrollControl;
    public final Lazy gson$delegate;
    public DMTJsBridge iesJsBridge;
    public final Lazy lastClickDetector$delegate;
    public long lastClickTime;
    public long mInitTime;
    public C1555040qSZ monitorSession;
    public boolean monitorSessionCreatedBySelf;
    public InterfaceC1546520qEp overScrollByChangeListener;
    public String pageStartUrl;
    public List<String> pauseList;
    public InterfaceC1546530qEq scrollListener;
    public final Lazy shouldResetPageStartUrlWhenReceivedError$delegate;
    public WebChromeClient singleWebChromeClient;
    public C817960Vw7 singleWebViewClient;
    public Set<String> visitedUrls;
    public View.OnTouchListener webviewTouchListener;

    /* renamed from: com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_-542232650_android_webkit_WebView_loadUrl_super, reason: not valid java name */
    public static void m819x72cedace(WebView webView, String str, Map map) {
        if (HeliosOptimize.shouldSkip(8400104, webView)) {
            super.loadUrl(str, map);
            return;
        }
        Object[] objArr = {str, map};
        if (HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
            super.loadUrl(str, map);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
        extraInfo.setHashTokenValue(-542232650);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.loadUrl(str, map);
    }

    public static void com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_671184436_android_webkit_WebView_loadUrl_super(WebView webView, String str) {
        if (HeliosOptimize.shouldSkip(8400104, webView)) {
            super.loadUrl(str);
            return;
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
            super.loadUrl(str);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(671184436);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.loadUrl(str);
    }

    public final InterfaceC1546520qEp getOverScrollByChangeListener() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void setOverScrollByChangeListener(InterfaceC1546520qEp interfaceC1546520qEp) {
    }

    public final void setWebScrollListener(InterfaceC1546530qEq interfaceC1546530qEq) {
    }

    public final Map<String, String> getAdditionReportParams() {
        return this.additionReportParams;
    }

    public final AbstractC1546500qEn getBaseJsMessageHandler() {
        return this.baseJsMessageHandler;
    }

    public final boolean getCanScrollVertically() {
        return this.canScrollVertically;
    }

    public final boolean getEnableScrollControl() {
        return this.enableScrollControl;
    }

    public final DMTJsBridge getIesJsBridge() {
        return this.iesJsBridge;
    }

    public final long getLastClickTime() {
        return this.lastClickTime;
    }

    public final C1555040qSZ getMonitorSession() {
        return this.monitorSession;
    }

    public final boolean getMonitorSessionCreatedBySelf() {
        return this.monitorSessionCreatedBySelf;
    }

    @Override // com.bytedance.ies.web.jsbridge2.ISafeWebView
    public String getSafeUrl() {
        return this.pageStartUrl;
    }

    public final WebChromeClient getSingleWebChromeClient() {
        return this.singleWebChromeClient;
    }

    public final View.OnTouchListener getWebviewTouchListener() {
        return this.webviewTouchListener;
    }

    @Override // android.webkit.WebView
    public boolean canGoBack() {
        return INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack(this);
    }

    public final InterfaceC1546540qEr getJavaMethodFactory$crossplatform_release() {
        return new InterfaceC1546540qEr() { // from class: X.0qEo
        };
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    public final void transparentBackground() {
        setBackgroundColor(0);
    }

    private final Gson getGson() {
        return (Gson) this.gson$delegate.getValue();
    }

    private final GestureDetector getLastClickDetector() {
        return (GestureDetector) this.lastClickDetector$delegate.getValue();
    }

    private final boolean getShouldResetPageStartUrlWhenReceivedError() {
        return ((Boolean) this.shouldResetPageStartUrlWhenReceivedError$delegate.getValue()).booleanValue();
    }

    public final void contextResume() {
        this.baseJsMessageHandler.onResume();
        onResume();
        resumeTimers();
    }

    public final String getChromeVersion() {
        return (String) this.chromeVersion$delegate.getValue();
    }

    public final JsBridge2 getJsBridge2() {
        DMTJsBridge dMTJsBridge = this.iesJsBridge;
        if (dMTJsBridge != null) {
            return dMTJsBridge.getJsBridge2();
        }
        return null;
    }

    public final void setLoadNoCache() {
        getSettings().setCacheMode(2);
    }

    private final Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private final H5MonitorSession getH5MonitorSession() {
        InterfaceC1546400qEd interfaceC1546400qEd;
        C1555040qSZ c1555040qSZ = this.monitorSession;
        if (c1555040qSZ == null || (interfaceC1546400qEd = (InterfaceC1546400qEd) c1555040qSZ.LJIL(InterfaceC1546400qEd.class)) == null || !(interfaceC1546400qEd instanceof H5MonitorSession)) {
            return null;
        }
        return (H5MonitorSession) interfaceC1546400qEd;
    }

    public final void contextDestroy() {
        if (C235300om.LIZ()) {
            this.baseJsMessageHandler.LIZ();
        }
        this.baseJsMessageHandler.onDestroy();
        C0WV1.LIZ(this);
    }

    public final void contextPause() {
        this.baseJsMessageHandler.onPause();
        onPause();
        C0WV1.LIZIZ(getContext(), this);
        if (getInPauseList()) {
            pauseTimers();
        }
    }

    @Override // android.webkit.WebView
    public void goBack() {
        InterfaceC1546400qEd interfaceC1546400qEd;
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack(this);
        C1555040qSZ c1555040qSZ = this.monitorSession;
        if (c1555040qSZ != null && (interfaceC1546400qEd = (InterfaceC1546400qEd) c1555040qSZ.LJIL(InterfaceC1546400qEd.class)) != null) {
            interfaceC1546400qEd.LIZ();
        }
    }

    @Override // android.webkit.WebView
    public void reload() {
        InterfaceC1546400qEd interfaceC1546400qEd;
        super.reload();
        C1555040qSZ c1555040qSZ = this.monitorSession;
        if (c1555040qSZ != null && (interfaceC1546400qEd = (InterfaceC1546400qEd) c1555040qSZ.LJIL(InterfaceC1546400qEd.class)) != null) {
            interfaceC1546400qEd.LJIJI();
        }
    }

    private final boolean getInPauseList() {
        Sequence sequenceAsSequence;
        Sequence<String> sequenceFilterNotNull;
        List<String> list = this.pauseList;
        if (list == null || (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(list)) == null || (sequenceFilterNotNull = SequencesKt___SequencesKt.filterNotNull(sequenceAsSequence)) == null) {
            return false;
        }
        for (String str : sequenceFilterNotNull) {
            String url = getUrl();
            if (url != null && StringsKt__StringsJVMKt.startsWith$default(url, str, false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    private final void initConfig() {
        C0WHR c0whr = new C0WHR(getContext());
        c0whr.LIZIZ = true;
        c0whr.LIZ(this);
        setFocusableInTouchMode(true);
        setScrollBarStyle(0);
        CookieManager.getInstance().setAcceptCookie(true);
        getSettings().setCacheMode(getCacheMode());
        ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(this, 165);
        AdLandingPageConfig adLandingPageConfigLIZJ = C1545000qCN.LIZJ();
        if (adLandingPageConfigLIZJ != null) {
            aLambdaS915S0100000_31.invoke(adLandingPageConfigLIZJ);
        }
    }

    private final int getCacheMode() {
        Uri data;
        Intent intent;
        Activity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            data = intent.getData();
        } else {
            data = null;
        }
        String strDecode = Uri.decode(String.valueOf(data));
        try {
            List<String> webviewCacheUrls = C01Z8.LIZIZ.LIZ.getWebviewCacheUrls();
            if (webviewCacheUrls != null && strDecode != null) {
                Iterator<String> it = webviewCacheUrls.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) strDecode, (CharSequence) it.next(), false, 2, (Object) null)) {
                        return 2;
                    }
                }
                return -1;
            }
            return -1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cro1.pla.we.sin6", "gcamod1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }

    public void com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView__onDetachedFromWindow$___twin___() {
        C1555040qSZ c1555040qSZ;
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
        if (this.monitorSessionCreatedBySelf && (c1555040qSZ = this.monitorSession) != null && c1555040qSZ.LIZJ) {
            Lazy<MonitorSessionManager> lazy = MonitorSessionManager.LJII;
            MonitorSessionManager monitorSessionManagerLIZ = C1512960pMh.LIZ();
            String sessionId = c1555040qSZ.LJIJJLI();
            monitorSessionManagerLIZ.getClass();
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            if (monitorSessionManagerLIZ.LIZJ.containsKey(sessionId)) {
                C1555040qSZ c1555040qSZRemove = monitorSessionManagerLIZ.LIZJ.remove(sessionId);
                if (c1555040qSZRemove != null) {
                    c1555040qSZRemove.end();
                }
                ((ArrayList) monitorSessionManagerLIZ.LIZIZ).remove(sessionId);
            }
        }
    }

    public final void setAdditionReportParams(Map<String, String> map) {
        this.additionReportParams = map;
    }

    public final void setAdditionalReportParams(Map<String, String> map) {
        this.additionReportParams = map;
    }

    public final void setCanScrollVertically(boolean z) {
        this.canScrollVertically = z;
    }

    public final void setEnableScrollControl(boolean z) {
        this.enableScrollControl = z;
    }

    public final void setMonitorSession(C1555040qSZ c1555040qSZ) {
        this.monitorSession = c1555040qSZ;
    }

    public final void setMonitorSessionCreatedBySelf(boolean z) {
        this.monitorSessionCreatedBySelf = z;
    }

    public final void setSingleWebChromeClient(WebChromeClient webChromeClient) {
        this.singleWebChromeClient = webChromeClient;
    }

    public final void setWebviewTouchListener(View.OnTouchListener onTouchListener) {
        this.webviewTouchListener = onTouchListener;
    }

    public final void setBaseJsMessageHandler(AbstractC1546500qEn abstractC1546500qEn) {
        Intrinsics.checkNotNullParameter(abstractC1546500qEn, "<set-?>");
        this.baseJsMessageHandler = abstractC1546500qEn;
    }

    public final void setIesJsBridge(DMTJsBridge dMTJsBridge) {
        Intrinsics.checkNotNullParameter(dMTJsBridge, "<set-?>");
        this.iesJsBridge = dMTJsBridge;
    }

    private final void jsbPermissionSwitchCheck(String str) {
        if (permissionCheckSwitch(str)) {
            this.iesJsBridge.disablePermissionCheck();
        }
    }

    private final boolean permissionCheckSwitch(String str) {
        return BulletService.createIBulletServicebyMonsterPlugin(false).isCloseJsbAuth(str);
    }

    public final void controlGeolocationPermissions(boolean z) {
        this.baseJsMessageHandler.setAllowGeolocationPermissions(Boolean.valueOf(z));
    }

    public final boolean isVisited(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.visitedUrls.contains(url);
    }

    public final void visit(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.visitedUrls.add(url);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SingleWebView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView);
        }
        boolean zINVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack = INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView);
        if (zINVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack) {
            return SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().canGoBack(webView);
        }
        return zINVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack;
    }

    public static void com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(SingleWebView singleWebView) {
        if (C0WN4.LIZIZ(singleWebView, HostLancetType.WebViewLancet)) {
            singleWebView.com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView__onDetachedFromWindow$___twin___();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(singleWebView);
            singleWebView.com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView__onDetachedFromWindow$___twin___();
        }
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (this.enableScrollControl) {
            if (this.canScrollVertically && super.canScrollVertically(i)) {
                return true;
            }
            return false;
        }
        return super.canScrollVertically(i);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        beforeLoadUrl(url);
        C02DA c02da = C02DA.LIZ;
        C02DA.LIZ.getClass();
        jsbPermissionSwitchCheck(url);
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(this, url);
    }

    public static boolean INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return super.canGoBack();
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zCanGoBack = SecLinkProcessorStub.INSTANCE.canGoBack(webView);
            System.nanoTime();
            if (super.canGoBack() && zCanGoBack) {
                return true;
            }
            return false;
        }
        return super.canGoBack();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            super.goBack();
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zGoBack = SecLinkProcessorStub.INSTANCE.goBack(webView);
            System.nanoTime();
            if (zGoBack) {
                return;
            }
        }
        super.goBack();
    }

    public final void dynamicRegisterBridges$crossplatform_release(HashMap<String, BaseCommonJavaMethod> map) {
        Set<Map.Entry<String, BaseCommonJavaMethod>> setEntrySet;
        if (map != null && (setEntrySet = map.entrySet()) != null && (r4 = setEntrySet.iterator()) != null) {
            for (Map.Entry<String, BaseCommonJavaMethod> entry : setEntrySet) {
                Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                Map.Entry<String, BaseCommonJavaMethod> entry2 = entry;
                this.iesJsBridge.registerJavaMethod(entry2.getKey(), entry2.getValue());
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView);
            return;
        }
        boolean zGoBack = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().goBack(webView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(webView.getClass().getCanonicalName());
        sb.append("@");
        sb.append(webView.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.goBack: permit=");
        sb2.append(!zGoBack);
        StringBuilderCache.release(sb2);
        if (zGoBack) {
            return;
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView);
    }

    private final boolean isAllowJsbMonitor(Uri uri) {
        List<String> jsbHostWhitelist;
        if (uri != null) {
            try {
                String host = uri.getHost();
                if (host != null) {
                    Lazy<MonitorSessionManager> lazy = MonitorSessionManager.LJII;
                    C1512960pMh.LIZ().getClass();
                    HybridMonitorConfig hybridMonitorConfigLIZIZ = MonitorSessionManager.LIZIZ();
                    if (hybridMonitorConfigLIZIZ != null && (jsbHostWhitelist = hybridMonitorConfigLIZIZ.getJsbHostWhitelist()) != null) {
                        if (jsbHostWhitelist.isEmpty()) {
                            return true;
                        }
                        for (String str : jsbHostWhitelist) {
                            Intrinsics.checkNotNull(str);
                            if (StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) str, false, 2, (Object) null)) {
                                return true;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pla.we.sin6", "isalljsbmo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Subscribe
    public final void onJsBroadcast(C895903Vi event) {
        String asString;
        Intrinsics.checkNotNullParameter(event, "event");
        JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(event.LIZIZ)).getAsJsonObject();
        JsonElement jsonElement = asJsonObject.get("eventName");
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        if (Intrinsics.areEqual(asString, "disableIntercept")) {
            JsonElement jsonElement2 = asJsonObject.get("data");
            if (jsonElement2 != null) {
                try {
                    this.disableInterceptRegionList = (C471320ITn[]) GsonProtectorUtils.fromJson(getGson(), jsonElement2, C471320ITn[].class);
                    return;
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pla.we.sin6", "ojsbro1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    this.disableInterceptRegionList = null;
                    return;
                }
            }
            this.disableInterceptRegionList = null;
        }
    }

    public boolean com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView__onTouchEvent$___twin___(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getActionMasked() == 0) {
            boolean z = false;
            this.disableIntercept = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this, new int[2]);
            int iPx2dp = UnitUtils.px2dp(event.getRawX() - r2[0]);
            int iPx2dp2 = UnitUtils.px2dp(event.getRawY() - r2[1]);
            C471320ITn[] c471320ITnArr = this.disableInterceptRegionList;
            if (c471320ITnArr != null) {
                int length = c471320ITnArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    C471320ITn c471320ITn = c471320ITnArr[i];
                    double d = iPx2dp;
                    if (d >= c471320ITn.LIZLLL() && d <= c471320ITn.LIZLLL() + c471320ITn.LIZJ()) {
                        double d2 = iPx2dp2;
                        if (d2 >= c471320ITn.LJ() && d2 <= c471320ITn.LJ() + c471320ITn.LIZ()) {
                            z = true;
                            break;
                        }
                    }
                    i++;
                }
            }
            this.disableIntercept = z;
        }
        if (this.disableIntercept) {
            requestDisallowInterceptTouchEvent(true);
        }
        getLastClickDetector().onTouchEvent(event);
        View.OnTouchListener onTouchListener = this.webviewTouchListener;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, event);
        }
        if (this.enableScrollControl) {
            if (this.canScrollVertically) {
                requestDisallowInterceptTouchEvent(true);
            } else if (event.getAction() == 2) {
                return true;
            }
            return super.onTouchEvent(event);
        }
        return super.onTouchEvent(event);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String beforeLoadUrl(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.crossplatform.platform.webview.SingleWebView.beforeLoadUrl(java.lang.String):java.lang.String");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(WebView webView, String str) {
        H5UrlCheckLancet.safeCheckUrl(str);
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(webView, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SingleWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void sendEventToWebView(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.baseJsMessageHandler.sendEventMsg(event, jSONObject);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_671184436_android_webkit_WebView_loadUrl_super(webView, str);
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
        com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_671184436_android_webkit_WebView_loadUrl_super(webView, str);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(webView, str);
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
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(webView, str);
    }

    public static boolean com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SingleWebView singleWebView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(singleWebView.com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, singleWebView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pla.we.sin6", "com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url, Map<String, String> additionalHttpHeaders) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(additionalHttpHeaders, "additionalHttpHeaders");
        beforeLoadUrl(url);
        C02DA c02da = C02DA.LIZ;
        C02DA.LIZ.getClass();
        jsbPermissionSwitchCheck(url);
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(this, url, additionalHttpHeaders);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(webView, str);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, webView);
        }
    }

    public final void reportOnJsbInvoke(String str, DMTJsBridge.BridgeAccess bridgeAccess) {
        H5MonitorSession h5MonitorSession = getH5MonitorSession();
        if (h5MonitorSession != null && (isAllowJsbMonitor(h5MonitorSession.LJIL().b) || isAllowJsbMonitor(h5MonitorSession.LJIL().e))) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bridge_name", str);
            int i = C1520180pYL.LIZ[bridgeAccess.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    jSONObject.put("bridge_access", "private");
                }
            } else {
                jSONObject.put("bridge_access", "public");
            }
            h5MonitorSession.LJIILJJIL("hybrid_app_monitor_bridge_invoke_event", "bridge_invoke", jSONObject, null, null);
        }
        H5MonitorSession h5MonitorSession2 = getH5MonitorSession();
        if (h5MonitorSession2 != null) {
            String url = getUrl();
            MonitorJSBListener monitorJSBListener = h5MonitorSession2.LJIILJJIL;
            if (monitorJSBListener != null) {
                monitorJSBListener.onInvoked(url, str);
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(WebView webView, String str, Map map) {
        H5UrlCheckLancet.safeCheckUrl(str);
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(webView, str, map);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(webView, str, map);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, webView);
        }
    }

    public final void sendNotificationEventToFe(String event, JSONObject jSONObject, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("eventName", event);
        if (str != null && str.length() != 0) {
            jSONObject2.put("reactId", str);
        }
        jSONObject2.put("data", jSONObject);
        sendEventToWebView("notification", jSONObject2);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            m819x72cedace(webView, str, map);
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
        m819x72cedace(webView, str, map);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(webView, str, map);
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
        INVOKESPECIAL_com_ss_android_ugc_aweme_crossplatform_platform_webview_SingleWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(webView, str, map);
    }

    public final void reportOnJsbReject(String str, DMTJsBridge.BridgeAccess bridgeAccess, int i) throws JSONException {
        H5MonitorSession h5MonitorSession = getH5MonitorSession();
        if (h5MonitorSession != null && (isAllowJsbMonitor(h5MonitorSession.LJIL().b) || isAllowJsbMonitor(h5MonitorSession.LJIL().e))) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bridge_name", str);
            int i2 = C1520180pYL.LIZ[bridgeAccess.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    jSONObject.put("bridge_access", "private");
                }
            } else {
                jSONObject.put("bridge_access", "public");
            }
            jSONObject.put(MiPushCommandMessage.KEY_REASON, String.valueOf(i));
            h5MonitorSession.LJIILJJIL("hybrid_app_monitor_bridge_invoke_event", "bridge_reject", jSONObject, null, null);
        }
        H5MonitorSession h5MonitorSession2 = getH5MonitorSession();
        if (h5MonitorSession2 != null) {
            String url = getUrl();
            MonitorJSBListener monitorJSBListener = h5MonitorSession2.LJIILJJIL;
            if (monitorJSBListener != null) {
                monitorJSBListener.onRejected(url, str, i);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0Vw7, android.webkit.WebViewClient, java.lang.Object] */
    public SingleWebView(Context context, AttributeSet attributeSet, int i) throws JSONException {
        IHybridRegistryProvider hybridRegistryProvider;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.contextProviderFactory = new C1546420qEf();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHybridRegistryProvider.class, false);
        if (serviceFromMap != null) {
            hybridRegistryProvider = (IHybridRegistryProvider) serviceFromMap;
        } else {
            hybridRegistryProvider = new HybridRegistryProvider();
        }
        Intrinsics.checkNotNull(context);
        C1551570qMy c1551570qMyLIZ = hybridRegistryProvider.LIZ(context);
        Intrinsics.checkNotNullExpressionValue(c1551570qMyLIZ, "createJsMessageHandler(...)");
        this.baseJsMessageHandler = c1551570qMyLIZ;
        this.gson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(306));
        this.visitedUrls = new LinkedHashSet();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.shouldResetPageStartUrlWhenReceivedError$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS329S0000000_31.get$arr$(307));
        this.chromeVersion$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 373));
        this.lastClickDetector$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS556S0200000_31(context, this, 63));
        this.mInitTime = System.currentTimeMillis();
        C1GZE.LJIIL = SystemClock.uptimeMillis();
        C1546420qEf c1546420qEf = this.contextProviderFactory;
        c1546420qEf.LIZIZ(C1555040qSZ.class, new InterfaceC1546430qEg<C1555040qSZ>() { // from class: X.0qEe
            @Override // X.InterfaceC1546430qEg
            public final void release() {
            }

            @Override // X.InterfaceC1546430qEg
            public final C1555040qSZ provideInstance() {
                return this.LIZ.getMonitorSession();
            }
        });
        c1546420qEf.LIZIZ(InterfaceC892980Ytp.class, new InterfaceC1546430qEg<InterfaceC892980Ytp>() { // from class: X.0qEj
            @Override // X.InterfaceC1546430qEg
            public final void release() {
            }

            @Override // X.InterfaceC1546430qEg
            public final InterfaceC892980Ytp provideInstance() {
                final SingleWebView singleWebView = this.LIZ;
                return new InterfaceC892980Ytp() { // from class: X.0qEk
                    @Override // X.InterfaceC892980Ytp
                    public final void LIZ(JSONObject jSONObject, String str) throws JSONException {
                        singleWebView.sendNotificationEventToFe("backFromSearchVideoList", jSONObject, str);
                    }
                };
            }
        });
        ?? r0 = new C817950Vw6() { // from class: X.0Vw7
            @Override // X.C817950Vw6, android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                    return LJ(this, webView, str);
                }
                if (LJ(this, webView, str)) {
                    return true;
                }
                try {
                    return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cro1.pla.we.sim53", "com_ss_android_ugc_aweme_crossplatform_platform_webview_SimpleWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZJ(android.webkit.WebView r9, java.lang.String r10) {
                /*
                    r8 = this;
                    if (r10 == 0) goto Lab
                    android.net.Uri r0 = android.net.Uri.parse(r10)
                    java.lang.String r2 = r0.getScheme()
                    r7 = 0
                    if (r2 == 0) goto L76
                    java.util.Locale r1 = java.util.Locale.getDefault()
                    java.lang.String r0 = "getDefault(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    java.lang.String r1 = r2.toLowerCase(r1)
                    java.lang.String r0 = "toLowerCase(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                L1f:
                    java.lang.String r0 = "http"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 != 0) goto Lab
                    java.lang.String r0 = "https"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 != 0) goto Lab
                    java.lang.String r0 = "sslocal"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 != 0) goto L3f
                    java.lang.String r0 = "localsdk"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 == 0) goto L48
                L3f:
                    java.lang.String r10 = com.ss.android.newmedia.data.AppBaseUtils.LJ(r10)
                    java.lang.String r0 = "tryConvertScheme(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
                L48:
                    if (r9 == 0) goto L72
                    android.content.Context r6 = r9.getContext()
                    java.lang.String r5 = r9.getUrl()
                    android.content.Context r1 = r9.getContext()
                L56:
                    boolean r0 = r1 instanceof android.content.MutableContextWrapper
                    if (r0 == 0) goto L69
                    android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
                    android.content.Context r1 = r1.getBaseContext()
                    boolean r0 = r1 instanceof android.app.Activity
                    if (r0 == 0) goto L70
                    android.app.Activity r1 = (android.app.Activity) r1
                L66:
                    if (r1 == 0) goto L78
                    goto L7a
                L69:
                    boolean r0 = r1 instanceof android.app.Activity
                    if (r0 == 0) goto L70
                    android.app.Activity r1 = (android.app.Activity) r1
                    goto L66
                L70:
                    r1 = r7
                    goto L66
                L72:
                    r6 = r7
                    r5 = r7
                    r1 = r7
                    goto L56
                L76:
                    r1 = r7
                    goto L1f
                L78:
                    r1 = r7
                    goto L86
                L7a:
                    android.content.Intent r1 = r1.getIntent()     // Catch: java.lang.Throwable -> L8a
                    if (r1 == 0) goto L78
                    java.lang.String r0 = "sqr_id"
                    java.lang.String r1 = r1.getStringExtra(r0)     // Catch: java.lang.Throwable -> L8a
                L86:
                    kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L8a
                    goto L9d
                L8a:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.cro1.pla.we.sim53"
                    java.lang.String r0 = "gsec1bizmar"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r1)
                L9d:
                    boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                    if (r0 != 0) goto La4
                    r7 = r1
                La4:
                    java.lang.String r7 = (java.lang.String) r7
                    com.ss.android.newmedia.data.AppBaseUtils.LIZLLL(r6, r10, r5, r7)
                    r0 = 1
                    return r0
                Lab:
                    boolean r0 = super.shouldOverrideUrlLoading(r9, r10)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C817960Vw7.LIZJ(android.webkit.WebView, java.lang.String):boolean");
            }

            public static boolean LIZLLL(C817960Vw7 c817960Vw7, WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
                    return c817960Vw7.LIZJ(webView, str);
                }
                if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                    System.nanoTime();
                    boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
                    System.nanoTime();
                    if (zShouldOverrideUrlLoading) {
                        return true;
                    }
                }
                return c817960Vw7.LIZJ(webView, str);
            }

            public static boolean LJ(C817960Vw7 c817960Vw7, WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                    return LIZLLL(c817960Vw7, webView, str);
                }
                boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c817960Vw7.getClass().getCanonicalName());
                sb.append("@");
                sb.append(c817960Vw7.hashCode());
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
                return LIZLLL(c817960Vw7, webView, str);
            }
        };
        this.singleWebViewClient = r0;
        Intrinsics.checkNotNull(r0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this, r0);
        WebChromeClient webChromeClient = new WebChromeClient();
        this.singleWebChromeClient = webChromeClient;
        setWebChromeClient(webChromeClient);
        DMTJsBridge.Companion.getClass();
        DMTJsBridge dMTJsBridge = new DMTJsBridge(this);
        WebChromeClient webChromeClient2 = this.singleWebChromeClient;
        Intrinsics.checkNotNull(webChromeClient2);
        dMTJsBridge.bindWebChromeClient(webChromeClient2);
        C817960Vw7 c817960Vw7 = this.singleWebViewClient;
        Intrinsics.checkNotNull(c817960Vw7);
        dMTJsBridge.bindWebViewClient(c817960Vw7);
        dMTJsBridge.bindJsMessageHandler(this.baseJsMessageHandler);
        dMTJsBridge.bindContexProviderFactory(this.contextProviderFactory);
        dMTJsBridge.useInjection(true);
        dMTJsBridge.setup(CollectionsKt__CollectionsJVMKt.listOf("host"), true, new ALambdaS968S0100000_31(this, 17), new ALambdaS1016S0100000_31(this, 0));
        this.iesJsBridge = dMTJsBridge;
        this.baseJsMessageHandler.setIesJsBridge(dMTJsBridge, this.contextProviderFactory);
        initConfig();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0qEb
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                InterfaceC1546450qEi interfaceC1546450qEiLJIL;
                Intrinsics.checkNotNullParameter(v, "v");
                C1555040qSZ monitorSession = this.a.getMonitorSession();
                if (monitorSession != null && (interfaceC1546450qEiLJIL = monitorSession.LJIL(InterfaceC1546400qEd.class)) != null) {
                    interfaceC1546450qEiLJIL.onViewAttachedToWindow(v);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                InterfaceC1546450qEi interfaceC1546450qEiLJIL;
                Intrinsics.checkNotNullParameter(v, "v");
                C1555040qSZ monitorSession = this.a.getMonitorSession();
                if (monitorSession != null && (interfaceC1546450qEiLJIL = monitorSession.LJIL(InterfaceC1546400qEd.class)) != null) {
                    interfaceC1546450qEiLJIL.onViewDetachedFromWindow(v);
                }
                v.removeOnAttachStateChangeListener(this);
            }
        });
        this.canScrollVertically = true;
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }
}
