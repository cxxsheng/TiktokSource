package com.tt.miniapp.view.webcore;

import X.C0WN4;
import X.C0XNL;
import X.C1782700wNl;
import X.C483300Iqb;
import X.InterfaceC478180IiL;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebMessagePort;
import android.webkit.WebView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPlatformViewLayersScrollListener;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.unisus.unicorn.UniApp;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.debug.console.ConsoleService;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.monitor.TTWebviewPerformanceTiming;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.suffixmeta.SuffixMetaService;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.view.webcore.BaseWebView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BaseWebView extends WebView implements IBdpTTWebPlatformViewLayersScrollListener {
    public final String TAG;
    public BdpAppContext mAppContext;
    public String mAppId;
    public Boolean mDigEmbedModeEnabled;
    public InterfaceC478180IiL mDigPluginManager;
    public final boolean mEmbedModeEnabled;
    public boolean mIsRenderInBrowser;
    public final boolean mIsTTWebView;
    public Boolean mIsUseWebVideo;
    public final Object mLock;
    public IBdpTTWebComponentPluginManager mPluginManager;
    public OnScrollListener mScrollerListener;
    public final Object mTTLock;
    public TTWebviewPerformanceTiming mTTWebviewPerformanceTiming;
    public Boolean mUseWebLivePlayer;
    public IBdpTTWebViewExtension mWebViewExtension;
    public final String mWebViewIdStr;
    public boolean requestedNotInterceptTouch;
    public final int webviewId;

    public interface HitSurfaceCallback {
        void callback(String str, int i, String str2);
    }

    public interface OnScrollListener {
        void onNativeViewBoundsChanged(int i, int i2, int i3, int i4, int i5);

        void onNativeViewScrollChanged(int i, int i2, int i3);

        void onWebScrollChanged(int i, int i2, int i3, int i4);
    }

    public void com_tt_miniapp_view_webcore_BaseWebView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public PageRouteParams getRouteParams() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com_tt_miniapp_view_webcore_BaseWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(this);
    }

    public void onLCP() {
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_webcore_BaseWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final String getAppId() {
        return this.mAppId;
    }

    public final InterfaceC478180IiL getDigPluginManager() {
        return this.mDigPluginManager;
    }

    public final BdpAppContext getMAppContext() {
        return this.mAppContext;
    }

    public final Object getMLock() {
        return this.mLock;
    }

    public final IBdpTTWebComponentPluginManager getMPluginManager() {
        return this.mPluginManager;
    }

    public final Object getMTTLock() {
        return this.mTTLock;
    }

    public final IBdpTTWebViewExtension getMWebViewExtension() {
        return this.mWebViewExtension;
    }

    public final IBdpTTWebComponentPluginManager getPluginManager() {
        return this.mPluginManager;
    }

    public final boolean getRequestedNotInterceptTouch() {
        return this.requestedNotInterceptTouch;
    }

    public final boolean isEmbedModeEnabled() {
        return this.mEmbedModeEnabled;
    }

    public final boolean isRenderInBrowserEnabled() {
        return this.mIsRenderInBrowser;
    }

    public final boolean isTTWebView() {
        return this.mIsTTWebView;
    }

    public final boolean isUseWebLivePlayer() {
        return initIsUseWebLivePlayer();
    }

    public final boolean isUseWebVideo() {
        return initUseWebVideo();
    }

    public final long getLoadingStatusCode() {
        IBdpTTWebViewExtension iBdpTTWebViewExtension = this.mWebViewExtension;
        if (iBdpTTWebViewExtension != null) {
            return iBdpTTWebViewExtension.getLoadingStatusCode();
        }
        return -3L;
    }

    public final boolean isSupportInjectJSCodeCache() {
        IBdpTTWebViewExtension iBdpTTWebViewExtension = this.mWebViewExtension;
        if (iBdpTTWebViewExtension != null) {
            return iBdpTTWebViewExtension.isFeatureSupport(5);
        }
        return false;
    }

    public final void preCreatePlugin() {
        IBdpTTWebComponentPluginManager pluginManager = getPluginManager();
        if (pluginManager != null) {
            pluginManager.LIZJ(UGCMonitor.TYPE_VIDEO);
        }
    }

    public final void setLayerType() {
        if (isRenderInBrowserEnabled()) {
            setLayerType(2, null);
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        JsRuntimeService jsRuntimeService;
        super.destroy();
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && (jsRuntimeService = (JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)) != null) {
            jsRuntimeService.webviewEvent(this.webviewId, UniApp.WebViewEvent.DESTROY);
        }
    }

    public final WebMessagePort[] initNativeMessagePort() {
        IBdpTTWebViewExtension iBdpTTWebViewExtension;
        if (!this.mIsTTWebView || (iBdpTTWebViewExtension = this.mWebViewExtension) == null || !iBdpTTWebViewExtension.isFeatureSupport(6)) {
            return null;
        }
        return iBdpTTWebViewExtension.LIZJ();
    }

    public final boolean isSandboxMode() {
        IAppInfo appInfo;
        SchemaInfo schemeInfo;
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && (schemeInfo = appInfo.getSchemeInfo()) != null) {
            return schemeInfo.getSandboxMode();
        }
        return false;
    }

    public final boolean showDebugWaterMark() {
        ConsoleService consoleService;
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && (consoleService = (ConsoleService) bdpAppContext.getService(ConsoleService.class)) != null) {
            return consoleService.getEnable();
        }
        return false;
    }

    public final boolean initSandWich() {
        C1782700wNl c1782700wNlLIZ;
        if (this.mDigPluginManager != null) {
            return true;
        }
        Boolean bool = this.mDigEmbedModeEnabled;
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return false;
        }
        synchronized (this.mTTLock) {
            if (this.mDigPluginManager != null) {
                return true;
            }
            if (Intrinsics.areEqual(this.mDigEmbedModeEnabled, bool2)) {
                return false;
            }
            IBdpTTWebViewExtension iBdpTTWebViewExtension = this.mWebViewExtension;
            if (iBdpTTWebViewExtension != null) {
                iBdpTTWebViewExtension.enableFeature(7);
            }
            IBdpTTWebViewExtension iBdpTTWebViewExtension2 = this.mWebViewExtension;
            if (iBdpTTWebViewExtension2 != null && iBdpTTWebViewExtension2.enableFeature(8)) {
                IBdpTTWebViewExtension iBdpTTWebViewExtension3 = this.mWebViewExtension;
                if (iBdpTTWebViewExtension3 != null) {
                    c1782700wNlLIZ = iBdpTTWebViewExtension3.LIZ();
                } else {
                    c1782700wNlLIZ = null;
                }
                this.mDigPluginManager = c1782700wNlLIZ;
            }
            if (this.mDigPluginManager != null) {
                return true;
            }
            this.mDigEmbedModeEnabled = bool2;
            return false;
        }
    }

    private final boolean initIsUseWebLivePlayer() {
        SuffixMetaEntity localCacheMetaEntity;
        SuffixMetaServiceInterface suffixMetaServiceInterface;
        Boolean bool = this.mUseWebLivePlayer;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (ChannelUtil.isLocalTest() && (KVUtil.getSharedPreferences(getContext(), "appbrand_sp_common").getBoolean("useLivePlayer_local", false) || ((BdpDevToolService) BdpManager.getInst().getService(BdpDevToolService.class)).isUseWebLivePlayer())) {
            this.mUseWebLivePlayer = Boolean.TRUE;
            return true;
        }
        if (SettingsDAO.getInt(getContext(), 1, Settings.TT_TMA_SWITCH, Settings.TmaSwitch.USE_NATIVE_LIVE_PLAYER) != 1) {
            this.mUseWebLivePlayer = Boolean.TRUE;
            return true;
        }
        if (!((BdpLivePlayerService) BdpManager.getInst().getService(BdpLivePlayerService.class)).isSupportNativeLivePlayer()) {
            this.mUseWebLivePlayer = Boolean.TRUE;
            return true;
        }
        boolean hostBoolean = BdpAppInfoUtil.getInstance().getHostBoolean(3001, false);
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "localConfigUseLivePlayer:", Boolean.valueOf(hostBoolean));
        }
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null || (suffixMetaServiceInterface = (SuffixMetaServiceInterface) bdpAppContext.getService(SuffixMetaServiceInterface.class)) == null || (localCacheMetaEntity = suffixMetaServiceInterface.get(true)) == null) {
            localCacheMetaEntity = SuffixMetaService.getLocalCacheMetaEntity(this.mAppId);
        }
        boolean zIsUseWebLivePlayer = localCacheMetaEntity.isUseWebLivePlayer(hostBoolean);
        if (this.mAppContext != null) {
            this.mUseWebLivePlayer = Boolean.valueOf(zIsUseWebLivePlayer);
        }
        return zIsUseWebLivePlayer;
    }

    private final boolean initUseWebVideo() {
        SuffixMetaEntity localCacheMetaEntity;
        boolean zIsUseWebVideo;
        SuffixMetaServiceInterface suffixMetaServiceInterface;
        BdpManager inst;
        BdpDevToolService bdpDevToolService;
        Boolean bool = this.mIsUseWebVideo;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (ChannelUtil.isLocalTest() && (KVUtil.getSharedPreferences(getContext(), "appbrand_sp_common").getBoolean("useWebVideo_local", false) || ((inst = BdpManager.getInst()) != null && (bdpDevToolService = (BdpDevToolService) inst.getService(BdpDevToolService.class)) != null && bdpDevToolService.isUseWebVideo()))) {
            this.mIsUseWebVideo = Boolean.TRUE;
            return true;
        }
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null || (suffixMetaServiceInterface = (SuffixMetaServiceInterface) bdpAppContext.getService(SuffixMetaServiceInterface.class)) == null || (localCacheMetaEntity = suffixMetaServiceInterface.get(true)) == null) {
            localCacheMetaEntity = SuffixMetaService.getLocalCacheMetaEntity(this.mAppId);
        }
        if (this.mIsRenderInBrowser) {
            zIsUseWebVideo = localCacheMetaEntity.isUseWebVideoWhenRenderInBrowser(false);
        } else {
            boolean hostBoolean = BdpAppInfoUtil.getInstance().getHostBoolean(3000, false);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(this.TAG, "localConfigUseWebVideo:", Boolean.valueOf(hostBoolean));
            }
            zIsUseWebVideo = localCacheMetaEntity.isUseWebVideo(hostBoolean);
            BdpLogger.i(this.TAG, "Non-same-layer rendering useWebVideo:", Boolean.valueOf(zIsUseWebVideo));
        }
        if (this.mAppContext != null) {
            this.mIsUseWebVideo = Boolean.valueOf(zIsUseWebVideo);
        }
        return zIsUseWebVideo;
    }

    public final void setMAppContext(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
    }

    public final void setMPluginManager(IBdpTTWebComponentPluginManager iBdpTTWebComponentPluginManager) {
        this.mPluginManager = iBdpTTWebComponentPluginManager;
    }

    public final void setMWebViewExtension(IBdpTTWebViewExtension iBdpTTWebViewExtension) {
        this.mWebViewExtension = iBdpTTWebViewExtension;
    }

    public final void setRequestedNotInterceptTouch(boolean z) {
        this.requestedNotInterceptTouch = z;
    }

    public final void setScrollListener(OnScrollListener onScrollListener) {
        this.mScrollerListener = onScrollListener;
    }

    public final void setAppId(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.mAppId = appId;
    }

    public boolean com_tt_miniapp_view_webcore_BaseWebView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (this.requestedNotInterceptTouch) {
            requestDisallowInterceptTouchEvent(true);
            return true;
        }
        return zOnTouchEvent;
    }

    public static void com_tt_miniapp_view_webcore_BaseWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(BaseWebView baseWebView) {
        if (C0WN4.LIZIZ(baseWebView, HostLancetType.WebViewLancet)) {
            baseWebView.com_tt_miniapp_view_webcore_BaseWebView__onDetachedFromWindow$___twin___();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(baseWebView);
            baseWebView.com_tt_miniapp_view_webcore_BaseWebView__onDetachedFromWindow$___twin___();
        }
    }

    public final void registerPlatformView(View view) {
        int id;
        IBdpTTWebViewExtension iBdpTTWebViewExtension;
        if (this.mIsRenderInBrowser && view != null && (id = view.getId()) != -1 && (iBdpTTWebViewExtension = this.mWebViewExtension) != null) {
            iBdpTTWebViewExtension.registerPlatformView(view, id);
        }
    }

    public final void setWebHitSurfaceCallback(final HitSurfaceCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final IBdpTTWebViewExtension iBdpTTWebViewExtension = this.mWebViewExtension;
        if (iBdpTTWebViewExtension != null) {
            final String[] strArr = {"embed-id", "tt-render-in-browser"};
            iBdpTTWebViewExtension.setWebTouchHitCallback(strArr, new ValueCallback() { // from class: com.tt.miniapp.view.webcore.BaseWebView$setWebHitSurfaceCallback$1$1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(JSONObject jSONObject) {
                    if (DebugUtil.DEBUGLOG) {
                        String str = this.this$0.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("WebTouchHitCallback: ");
                        sb.append(jSONObject);
                        BdpLogger.d(str, StringBuilderCache.release(sb));
                    }
                    BaseWebView.HitSurfaceCallback hitSurfaceCallback = callback;
                    String strOptString = jSONObject.optString("embed-id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "value.optString(\"embed-id\")");
                    int iOptInt = jSONObject.optInt("tt-render-in-browser", -1);
                    String strOptString2 = jSONObject.optString("tag");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "value.optString(\"tag\")");
                    hitSurfaceCallback.callback(strOptString, iOptInt, strOptString2);
                    iBdpTTWebViewExtension.setWebTouchHitCallback(strArr, null);
                }
            });
        }
    }

    public final long toNativeMessagePort(WebMessagePort port) {
        Intrinsics.checkNotNullParameter(port, "port");
        IBdpTTWebViewExtension iBdpTTWebViewExtension = this.mWebViewExtension;
        if (iBdpTTWebViewExtension != null) {
            return iBdpTTWebViewExtension.LIZIZ(port);
        }
        return 0L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseWebView(Context context) throws Exception {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "NestWebView";
        C483300Iqb c483300Iqb = C483300Iqb.b;
        boolean zIsTTWebView = c483300Iqb.isTTWebView(this);
        this.mIsTTWebView = zIsTTWebView;
        int iIncrementAndGet = BaseRenderView.CREATE_ORDER.incrementAndGet();
        this.webviewId = iIncrementAndGet;
        this.mLock = new Object();
        this.mTTLock = new Object();
        if (zIsTTWebView) {
            IBdpTTWebViewExtension iBdpTTWebViewExtensionCreateTTWebViewExtension = c483300Iqb.createTTWebViewExtension(this);
            if (iBdpTTWebViewExtensionCreateTTWebViewExtension != null) {
                this.mWebViewExtension = iBdpTTWebViewExtensionCreateTTWebViewExtension;
                TTWebviewPerformanceTiming tTWebviewPerformanceTiming = new TTWebviewPerformanceTiming(iBdpTTWebViewExtensionCreateTTWebViewExtension);
                iBdpTTWebViewExtensionCreateTTWebViewExtension.setPerformanceTimingListener(tTWebviewPerformanceTiming);
                this.mTTWebviewPerformanceTiming = tTWebviewPerformanceTiming;
                iBdpTTWebViewExtensionCreateTTWebViewExtension.enableFeature(4);
                enableDispatchSanitizeScriptErrors(this.mWebViewExtension);
            } else {
                throw new Exception("ttWebview extension is null");
            }
        } else {
            this.mWebViewExtension = null;
        }
        boolean zInitRenderInBrowser = initRenderInBrowser(context, this.mWebViewExtension);
        this.mIsRenderInBrowser = zInitRenderInBrowser;
        this.mEmbedModeEnabled = initEmbedMode(zInitRenderInBrowser, this.mWebViewExtension);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webId:");
        sb.append(iIncrementAndGet);
        this.mWebViewIdStr = StringBuilderCache.release(sb);
    }

    private final void enableDispatchSanitizeScriptErrors(IBdpTTWebViewExtension iBdpTTWebViewExtension) {
        if (iBdpTTWebViewExtension == null || SettingsDAO.getInt(getContext(), 1, Settings.BDP_TTWEBVIEW_CONFIG, Settings.BdpTtwebviewConfig.ENABLE_DISPATCH_SANITIZE_SCRIPT_ERRORS) == 0) {
            return;
        }
        try {
            boolean zEnableFeature = iBdpTTWebViewExtension.enableFeature(3);
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable dispatch sanitize script error:");
            sb.append(zEnableFeature);
            BdpLogger.i(str, StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.v.web8.bas136", "enadis2san1scr2err3", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, th);
        }
    }

    public void bindAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        synchronized (this.mLock) {
            if (this.mAppContext == null) {
                this.mAppContext = appContext;
            } else {
                throw new Exception("has bind app context");
            }
        }
        this.mAppId = appContext.getAppInfo().getAppId();
        TTWebviewPerformanceTiming tTWebviewPerformanceTiming = this.mTTWebviewPerformanceTiming;
        if (tTWebviewPerformanceTiming != null) {
            tTWebviewPerformanceTiming.bindAppContext(appContext);
        }
        IBdpTTWebComponentPluginManager iBdpTTWebComponentPluginManager = this.mPluginManager;
        if (iBdpTTWebComponentPluginManager != null) {
            iBdpTTWebComponentPluginManager.bindAppContext(appContext);
        }
        LoadStateManager loadStateManager = (LoadStateManager) appContext.getService(LoadStateManager.class);
        if (this.mIsTTWebView) {
            if (TextUtils.isEmpty(loadStateManager.ttwebViewLoadResult)) {
                loadStateManager.ttwebViewLoadResult = "success";
            }
        } else {
            if (!TextUtils.isEmpty(loadStateManager.ttwebViewLoadResult)) {
                return;
            }
            loadStateManager.ttwebViewLoadResult = C483300Iqb.b.getFailInfo();
            BdpAppContextLogger log = appContext.getLog();
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#bindAppContext (ttwebview load failed) result=");
            sb.append(loadStateManager.ttwebViewLoadResult);
            log.i(str, StringBuilderCache.release(sb));
        }
    }

    public static boolean com_tt_miniapp_view_webcore_BaseWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BaseWebView baseWebView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(baseWebView.com_tt_miniapp_view_webcore_BaseWebView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, baseWebView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.bas136", "com_tt_miniapp_view_webcore_BaseWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void logInfo(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            BdpLogger.i(tag, this.mWebViewIdStr, msg);
        } else {
            bdpAppContext.getLog().i(tag, msg, this.mWebViewIdStr);
        }
    }

    private final boolean initEmbedMode(boolean z, IBdpTTWebViewExtension iBdpTTWebViewExtension) {
        if (z && iBdpTTWebViewExtension != null) {
            if (!C483300Iqb.b.isFeatureSupport(3)) {
                BdpLogger.i(this.TAG, "ttwebview not support embed mode");
                return false;
            }
            boolean zEnableFeature = iBdpTTWebViewExtension.enableFeature(2);
            if (zEnableFeature) {
                this.mPluginManager = iBdpTTWebViewExtension.setupComponentPluginManager();
            }
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("embedModeEnabled：");
            sb.append(zEnableFeature);
            BdpLogger.i(str, StringBuilderCache.release(sb));
            return zEnableFeature;
        }
        BdpLogger.i(this.TAG, "not support render in browser");
        return false;
    }

    private final boolean initRenderInBrowser(Context context, IBdpTTWebViewExtension iBdpTTWebViewExtension) {
        boolean z;
        if (iBdpTTWebViewExtension != null && iBdpTTWebViewExtension.isFeatureSupport(1)) {
            if (SettingsDAO.getInt(context, 0, Settings.TT_TMA_SWITCH, Settings.TmaSwitch.TT_RENDER_IN_BROWSER) == 1) {
                z = true;
            } else {
                z = false;
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(this.TAG, "isSdkTTRenderInBrowserEnabled: ", Boolean.valueOf(z));
            }
            if (z) {
                iBdpTTWebViewExtension.setPlatformViewLayersScrollListener(this);
            }
            return z;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "isTTWebViewRenderInBrowserEnable: false");
        }
        return false;
    }

    public final void logError(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            BdpLogger.e(tag, this.mWebViewIdStr, msg);
        } else {
            bdpAppContext.getLog().e(tag, msg, this.mWebViewIdStr);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPlatformViewLayersScrollListener
    public void onScrollChanged(int i, int i2, int i3) {
        OnScrollListener onScrollListener = this.mScrollerListener;
        if (onScrollListener != null) {
            onScrollListener.onNativeViewScrollChanged(i, i2, i3);
        }
    }

    public final void logError(String tag, String msg, Throwable err) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(err, "err");
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            BdpLogger.e(tag, this.mWebViewIdStr, msg, err);
        } else {
            bdpAppContext.getLog().e(tag, msg, err, this.mWebViewIdStr);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        OnScrollListener onScrollListener = this.mScrollerListener;
        if (onScrollListener != null) {
            onScrollListener.onWebScrollChanged(i, i2, i3, i4);
        }
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPlatformViewLayersScrollListener
    public void onBoundsChanged(int i, int i2, int i3, int i4, int i5) {
        OnScrollListener onScrollListener = this.mScrollerListener;
        if (onScrollListener != null) {
            onScrollListener.onNativeViewBoundsChanged(i, i2, i3, i4, i5);
        }
    }
}
