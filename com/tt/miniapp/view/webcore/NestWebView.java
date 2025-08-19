package com.tt.miniapp.view.webcore;

import O.O;
import X.C0IXY;
import X.C0JCQ;
import X.C0WN4;
import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySDKLazyLoadAB;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.app.PlayLetPluginAb;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewConfig;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension;
import com.bytedance.bdp.appbase.base.bdptask.BdpEnvVarUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.launchcache.meta.BizCustomXconfig;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.BdpLargeScreenConfigBase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.monitor.frame.FrameMetricsHelper;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.monitor.performance.web.TTWebPerfBridge;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.timeline.TLPoint;
import com.tt.miniapp.report.timeline.TLPointCache;
import com.tt.miniapp.report.usability.UsabilityReportService;
import com.tt.miniapp.settings.data.MiniAppSettingsCache;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper;
import com.tt.miniapp.util.AppbrandWebSettingsUtil;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.util.VideoFullScreenHelper;
import com.tt.miniapp.view.webcore.WebJsFileType;
import com.tt.miniapp.view.webcore.webclient.MiniAppWebClient;
import com.tt.miniapp.webbridge.WebBridge;
import com.tt.miniapp.webbridge.WebViewEnv;
import com.tt.miniapphost.util.JsonBuilder;
import defpackage.v2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS30S2300000_11;
import kotlin.jvm.internal.ALambdaS31S0300100_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS48S1400000_11;
import kotlin.jvm.internal.ALambdaS50S0310000_11;
import kotlin.jvm.internal.ALambdaS51S2200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS632S0200000_11;
import kotlin.jvm.internal.ALambdaS65S2100000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class NestWebView extends BaseWebView implements WebBridge.DocumentReadyCallback {
    public static final Companion Companion = new Companion();
    public final String TAG;
    public final Object appendPageFrameLock;
    public final BaseBundleModel baseBundle;
    public boolean canScroll;
    public PuppetValue<Object> destroySuspend;
    public boolean disableScroll;
    public final PreloadEntryType entryType;
    public boolean forceStay;
    public AtomicBoolean hasCallIndustrySDKReady;
    public final AtomicBoolean hasSendAppRoute;
    public boolean isDetectingBlankScreen;
    public boolean isInPreloadStatus;
    public boolean isLcpArrived;
    public boolean isPreloadFrame;
    public boolean isPreloadHtml;
    public boolean isPreloadIndustrySdk;
    public final JsLoaderBase jscLoader;
    public final ConcurrentHashMap<String, Long> loadScriptJsMap;
    public MiniAppFileDao mBindFileDao;
    public volatile boolean mBizCustomFinish;
    public ComponentConfig mComponentConfig;
    public boolean mConsumedDownEvent;
    public volatile boolean mDestroyed;
    public boolean mDispatchedUpOrCancelEvent;
    public MotionEvent mDownEvent;
    public final long mFrameTimeoutSec;
    public final LinkedHashSet<String> mHasLoadJsFile;
    public final long mHtmlTimeoutSec;
    public AbsentValue<Boolean> mIndustryEnvAbsent;
    public ErrorCodeEvent mKernelError;
    public final WebJsLoadedTimes mLoadJsTimes;
    public final ConcurrentHashMap<WebJsFileType, WebJsFileResult> mLoadWebJsResult;
    public final ArrayList<Flow> mPreloadFlow;
    public SimpleWebViewScrollStateChangedListener mSimpleScrollStateListener;
    public VideoFullScreenHelper mVideoHelper;
    public final WebBridge mWebBridge;
    public final MiniAppWebClient mWebClient;
    public AbsentValue<Boolean> mWebEnvAbsent;
    public final Object mWebEnvAbsentLock;
    public C0JCQ mWebViewProfiler;
    public final AtomicLong nativeMessagePort;
    public final String preloadId;
    public HashSet<String> preloadLoadPageFramePaths;
    public final HashSet<String> preloadXPluginSet;
    public PageRouteParams routeParams;
    public ValueAnimator scrollAnimator;
    public final ByteBuffer stat;
    public final TLPointCache tlPointCache;
    public final TTWebPerfBridge ttPerfWebBridge;
    public UsabilityReportService usabilityReportService;

    /* renamed from: com_tt_miniapp_view_webcore_NestWebView_-713686615_com_tt_miniapp_view_webcore_BaseWebView_loadUrl_super, reason: not valid java name */
    public static void m1072xacc0ecbf(BaseWebView baseWebView, String str, Map map) {
        if (HeliosOptimize.shouldSkip(8400104, baseWebView)) {
            super.loadUrl(str, map);
            return;
        }
        Object[] objArr = {str, map};
        if (HeliosOptimize.shouldSkip(8400104, baseWebView, objArr)) {
            super.loadUrl(str, map);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
        extraInfo.setHashTokenValue(-713686615);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(8400104, "com/tt/miniapp/view/webcore/BaseWebView", "loadUrl", baseWebView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.loadUrl(str, map);
    }

    public static void com_tt_miniapp_view_webcore_NestWebView_466823231_com_tt_miniapp_view_webcore_BaseWebView_loadUrl_super(BaseWebView baseWebView, String str) {
        if (HeliosOptimize.shouldSkip(8400104, baseWebView)) {
            super.loadUrl(str);
            return;
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(8400104, baseWebView, objArr)) {
            super.loadUrl(str);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(466823231);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(8400104, "com/tt/miniapp/view/webcore/BaseWebView", "loadUrl", baseWebView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.loadUrl(str);
    }

    @JvmStatic
    public static final NestWebView create(Context context, BaseBundleModel baseBundleModel, C0JCQ c0jcq, String str, boolean z, PreloadEntryType preloadEntryType) {
        return Companion.create(context, baseBundleModel, c0jcq, str, z, preloadEntryType);
    }

    public final void clearForceStay() {
        this.forceStay = false;
    }

    public void com_tt_miniapp_view_webcore_NestWebView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    @Override // com.tt.miniapp.view.webcore.BaseWebView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(this);
    }

    @Override // com.tt.miniapp.view.webcore.BaseWebView, android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_webcore_NestWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final MiniAppFileDao getBindFileDao() {
        return this.mBindFileDao;
    }

    public final boolean getCanScroll() {
        return this.canScroll;
    }

    public final ConcurrentHashMap<String, Long> getLoadScriptJsMap() {
        return this.loadScriptJsMap;
    }

    public final C0JCQ getMWebViewProfiler() {
        return this.mWebViewProfiler;
    }

    public final Set<String> getPageFramePathList() {
        return this.preloadLoadPageFramePaths;
    }

    public final HashSet<String> getPreloadXPluginSet() {
        return this.preloadXPluginSet;
    }

    @Override // com.tt.miniapp.view.webcore.BaseWebView
    public PageRouteParams getRouteParams() {
        return this.routeParams;
    }

    public final TTWebPerfBridge getTtPerfWebBridge() {
        return this.ttPerfWebBridge;
    }

    public final VideoFullScreenHelper getVideoFullScreenHelper() {
        return this.mVideoHelper;
    }

    public final boolean isDetectingBlankScreen() {
        return this.isDetectingBlankScreen;
    }

    public final boolean isPreloadFrame() {
        return this.isPreloadFrame;
    }

    public final boolean isPreloadHtml() {
        return this.isPreloadHtml;
    }

    public final boolean isPreloadIndustrySdk() {
        return this.isPreloadIndustrySdk;
    }

    private final void clearJsFile() {
        synchronized (this.mHasLoadJsFile) {
            this.mHasLoadJsFile.clear();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
        if (this.forceStay) {
            return;
        }
        super.computeScroll();
    }

    public final JSONObject getComponentsRenderType() {
        return getOrInitComponentConfig(null, null).getJsonConfig(this);
    }

    public final long getLastMetaUpdateTimeStamp() {
        MiniAppMetaInfo miniAppMetaInfo;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null) {
            return miniAppMetaInfo.latestUpdateTimeStamp;
        }
        return 0L;
    }

    public final String getMpName() {
        MiniAppMetaInfo miniAppMetaInfo;
        String str;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao == null || (miniAppMetaInfo = miniAppFileDao.metaInfo) == null || (str = miniAppMetaInfo.appName) == null) {
            return "";
        }
        return str;
    }

    public final String getMpVersion() {
        MiniAppMetaInfo miniAppMetaInfo;
        String str;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao == null || (miniAppMetaInfo = miniAppFileDao.metaInfo) == null || (str = miniAppMetaInfo.version) == null) {
            return "";
        }
        return str;
    }

    public final long getNativeMessagePort() {
        return this.nativeMessagePort.getAndSet(0L);
    }

    public final String getPageFrameUrl() {
        return this.mWebClient.getBundleInfo().getPageFrameUrl(this.webviewId);
    }

    public final long getRegisterTimeStamp() {
        MiniAppMetaInfo miniAppMetaInfo;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null) {
            return miniAppMetaInfo.registerTimeStamp;
        }
        return 0L;
    }

    public final long getVersionCode() {
        MiniAppMetaInfo miniAppMetaInfo;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null) {
            return miniAppMetaInfo.versionCode;
        }
        return 0L;
    }

    public final boolean hasError() {
        if (getError() != null) {
            return true;
        }
        return false;
    }

    public final boolean isTrial() {
        MiniAppMetaInfo miniAppMetaInfo;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null) {
            return miniAppMetaInfo.isTrial;
        }
        return false;
    }

    public final boolean isTrialAvailable() {
        MiniAppMetaInfo miniAppMetaInfo;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null) {
            return miniAppMetaInfo.isTrialAvailable;
        }
        return false;
    }

    public final JSONArray getApiWhiteList() {
        MiniAppMetaInfo miniAppMetaInfo;
        String strTtSafeCode;
        JSONArray jSONArraySafeToJsonArray;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao == null || (miniAppMetaInfo = miniAppFileDao.metaInfo) == null || (strTtSafeCode = miniAppMetaInfo.ttSafeCode()) == null || (jSONArraySafeToJsonArray = JsonUtils.Companion.safeToJsonArray(strTtSafeCode)) == null) {
            return new JSONArray();
        }
        return jSONArraySafeToJsonArray;
    }

    public final JSONObject getBizCustomXconfig() {
        MiniAppMetaInfo miniAppMetaInfo;
        BizCustomXconfig bizCustomXconfig;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null && (bizCustomXconfig = miniAppMetaInfo.bizCustomXconfig()) != null) {
            return bizCustomXconfig.getJsonValue();
        }
        return null;
    }

    public final String getRouteId() throws Exception {
        String str;
        PageRouteParams pageRouteParams = this.routeParams;
        if (pageRouteParams != null && (str = pageRouteParams.routeId) != null) {
            return str;
        }
        throw new Exception("has not set routeId");
    }

    public final int getTrace() {
        MpTimeLineReporterService mpTimeLineReporterService;
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(getAppId());
        return (appContextByAppId == null || (mpTimeLineReporterService = (MpTimeLineReporterService) appContextByAppId.getService(MpTimeLineReporterService.class)) == null) ? BdpTrace.ENABLE ? 1 : 0 : mpTimeLineReporterService.isJsEnableTrace() ? 1 : 0;
    }

    public final int getTrustLevel() {
        MiniAppMetaInfo miniAppMetaInfo;
        TrustExtra trustExtra;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null && (trustExtra = miniAppMetaInfo.trustExtra()) != null) {
            return trustExtra.getLevel();
        }
        return 0;
    }

    public final boolean isTemplateHtmlLoaded() {
        AbsentValue<ErrorCodeEvent> absentValue;
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value;
        WebJsFileResult webJsFileResult = this.mLoadWebJsResult.get(WebJsFileType.Html.INSTANCE);
        if (webJsFileResult == null || (absentValue = webJsFileResult.finishResult) == null || (value = absentValue.getValue()) == null || value.getV() != null) {
            return false;
        }
        return true;
    }

    public final boolean isTestServerTask() {
        SchemaInfo schemaInfo;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao != null && (schemaInfo = miniAppFileDao.schema) != null && schemaInfo.getJsonObjectCustomField("autotest_config") != null) {
            return true;
        }
        return false;
    }

    public final Chain<String> loadIndustryJs() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        return chainCreate.join(new ALambdaS948S0100000_11(this, 648)).map(new ALambdaS948S0100000_11(this, 649));
    }

    private final PublishDataCount getPublishData() {
        this.stat.rewind();
        this.stat.order(ByteOrder.LITTLE_ENDIAN);
        return new PublishDataCount(this.stat.getInt(), this.stat.getInt(), this.stat.getInt(), this.stat.getInt(), this.stat.getInt(), this.stat.getInt());
    }

    public final JSONArray getApiWhiteListFull() {
        if (BdpEnvVarUtils.isInjectOpt()) {
            JSONArray apiWhiteListFull = MiniAppSettingsCache.get().getApiWhiteListFull();
            Intrinsics.checkNotNullExpressionValue(apiWhiteListFull, "get().apiWhiteListFull");
            return apiWhiteListFull;
        }
        return new JSONArray((Collection) SettingsDAO.getListString(getContext(), Settings.BDP_WHITE_LIST_CONFIG, Settings.BdpWhiteListConfig.WHITE_LIST_FULL));
    }

    public final JSONObject getBreakingChangeConfig() {
        if (BdpEnvVarUtils.isInjectOpt()) {
            JSONObject breakingChangeConfig = MiniAppSettingsCache.get().getBreakingChangeConfig();
            Intrinsics.checkNotNullExpressionValue(breakingChangeConfig, "get().breakingChangeConfig");
            return breakingChangeConfig;
        }
        return MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BREAKING_CHANGE_CONFIG, Settings.BreakingChangeConfig.JS});
    }

    public final boolean getDebug() {
        SwitchManager switchManager;
        SwitchManager switchManager2;
        if (BdpEnvVarUtils.isInjectOpt()) {
            BdpAppContext mAppContext = getMAppContext();
            if (mAppContext == null || (switchManager2 = (SwitchManager) mAppContext.getService(SwitchManager.class)) == null) {
                return false;
            }
            return switchManager2.isVConsoleSwitchOn();
        }
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(getAppId());
        if (appContextByAppId == null || (switchManager = (SwitchManager) appContextByAppId.getService(SwitchManager.class)) == null) {
            return false;
        }
        return switchManager.isVConsoleSwitchOn();
    }

    public final JSONArray getTrialBlockList() {
        MiniAppMetaInfo miniAppMetaInfo;
        String strTrailBlock;
        JSONArray jSONArraySafeToJsonArray;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao == null || (miniAppMetaInfo = miniAppFileDao.metaInfo) == null || (strTrailBlock = miniAppMetaInfo.trailBlock()) == null || !(!StringsKt__StringsKt.isBlank(strTrailBlock)) || (jSONArraySafeToJsonArray = JsonUtils.Companion.safeToJsonArray(strTrailBlock)) == null) {
            return new JSONArray();
        }
        return jSONArraySafeToJsonArray;
    }

    public final boolean isV3Trust() {
        MiniAppMetaInfo miniAppMetaInfo;
        TrustExtra trustExtra;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao == null || (miniAppMetaInfo = miniAppFileDao.metaInfo) == null || (trustExtra = miniAppMetaInfo.trustExtra()) == null || trustExtra.getIntercept_task_id() == null || trustExtra.getVersion() == null || !BdpTrustUITextConfigV3Helper.INSTANCE.enableRecord()) {
            return false;
        }
        return true;
    }

    public final void observerHtmlFinish() {
        Chain.Companion.create().waitIfAbsent(getOrCreateLoadJsResult(WebJsFileType.Html.INSTANCE).finishResult).map(new ALambdaS948S0100000_11(this, 652)).start();
    }

    public final void observerPathFrameFinish() {
        Chain.Companion.create().waitIfAbsent(getOrCreateLoadJsResult(WebJsFileType.PathFrame.INSTANCE).finishResult).map(new ALambdaS948S0100000_11(this, 653)).start();
    }

    @Override // com.tt.miniapp.view.webcore.BaseWebView
    public void onLCP() throws Exception {
        this.isLcpArrived = true;
        final String routeId = getRouteId();
        CodeCacheManager codeCacheManager = CodeCacheManager.INSTANCE;
        if (codeCacheManager.getEnableCollectHitRate()) {
            evalJavascript("CodeCacheHitRate", "JSON.stringify(performance.getEntriesByType('script-metrics'))", new ValueCallback() { // from class: com.tt.miniapp.view.webcore.NestWebView.onLCP.1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str) {
                    BdpPool.postLogicQuickly(new ALambdaS65S2100000_11(NestWebView.this, str, routeId, 8));
                }
            }).start();
        }
        if (codeCacheManager.getEnableWebViewTimeline()) {
            BdpPool.postMain(new ALambdaS842S0100000_11(this, 687));
        }
        super.onLCP();
    }

    public final Chain<ErrorCodeEvent> openPage() throws Exception {
        String str;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        PageRouteParams pageRouteParams = this.routeParams;
        if (pageRouteParams != null) {
            str = pageRouteParams.url;
        } else {
            str = null;
        }
        BdpAppContext mAppContext = getMAppContext();
        if (mAppContext != null) {
            if (miniAppFileDao != null && str != null) {
                return triggerPathFrameReady(str, miniAppFileDao, mAppContext);
            }
            throw new Exception("you must bind fileDao and pagePath first!");
        }
        throw new Exception("you must bind appContext!");
    }

    public final boolean padAdapterMpIdEnable() {
        BdpAppContext mAppContext = getMAppContext();
        if (mAppContext == null) {
            return false;
        }
        BdpWindowSizeUpdateService bdpWindowSizeUpdateService = (BdpWindowSizeUpdateService) BdpManager.getInst().getService(BdpWindowSizeUpdateService.class);
        if (!BdpLargeScreenConfigBase.INSTANCE.enableMpIdAdapt(bdpWindowSizeUpdateService.getMpId(mAppContext)) || bdpWindowSizeUpdateService.isResizeable(mAppContext) == null) {
            return false;
        }
        return true;
    }

    public final void startTrace() {
        BdpLogger.i(this.TAG, "startTrace");
        C0JCQ c0jcq = this.mWebViewProfiler;
        if (c0jcq != null) {
            ((MpTimeLineReporterService) c0jcq.LIZIZ.getService(MpTimeLineReporterService.class)).setTracingRenderViewId(this.webviewId);
        }
        C0JCQ c0jcq2 = this.mWebViewProfiler;
        if (c0jcq2 != null) {
            c0jcq2.LIZIZ(true);
        }
    }

    public final Chain<ErrorCodeEvent> triggerIndustryReady() {
        WebJsFileResult orCreateLoadJsResult = getOrCreateLoadJsResult(WebJsFileType.IndustrySdk.INSTANCE);
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value = orCreateLoadJsResult.triggerResult.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Chain<ErrorCodeEvent> chainWaitNativeMessagePort = waitNativeMessagePort();
        chainWaitNativeMessagePort.trace("triggerIndustrySdkReady");
        return chainWaitNativeMessagePort.joinIfAbsent(orCreateLoadJsResult.triggerResult, new ALambdaS587S0200000_11(orCreateLoadJsResult, this, 263));
    }

    public final Chain<ErrorCodeEvent> waitNativeMessagePort() {
        WebJsFileResult orCreateLoadJsResult = getOrCreateLoadJsResult(WebJsFileType.MsgPort.INSTANCE);
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value = orCreateLoadJsResult.finishResult.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Chain<ErrorCodeEvent> chainWaitHtmlReady = waitHtmlReady();
        chainWaitHtmlReady.trace("triggerNativeMessagePortReady");
        return chainWaitHtmlReady.join(new ALambdaS587S0200000_11(this, orCreateLoadJsResult, 268)).certain(new ALambdaS632S0200000_11(this, orCreateLoadJsResult, 16));
    }

    @Override // com.tt.miniapp.view.webcore.BaseWebView, android.webkit.WebView
    public void destroy() {
        long j;
        JsRuntimeService jsRuntimeService;
        PageTimeline pageTimeline;
        if (this.mDestroyed) {
            return;
        }
        IBdpTTWebComponentPluginManager mPluginManager = getMPluginManager();
        if (mPluginManager != null) {
            mPluginManager.onWebDestroy();
        }
        synchronized (this.mPreloadFlow) {
            Iterator<Flow> it = this.mPreloadFlow.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }
        BdpAppContext mAppContext = getMAppContext();
        if (mAppContext != null && (pageTimeline = (PageTimeline) mAppContext.getService(PageTimeline.class)) != null) {
            pageTimeline.pageDestroy(getRouteId(), getPublishData(), true);
        }
        BdpAppContext mAppContext2 = getMAppContext();
        if (mAppContext2 != null && (jsRuntimeService = (JsRuntimeService) mAppContext2.getService(JsRuntimeService.class)) != null && jsRuntimeService.isSTCCoverageTest()) {
            j = 1000;
        } else {
            j = 0;
        }
        BdpPool.postMain((LifecycleOwner) null, j, new ALambdaS842S0100000_11(this, 686));
    }

    public final long getAppStartTime() {
        String techType;
        Long startUpTimeMs;
        MiniAppStatusService miniAppStatusService;
        IAppInfo appInfo;
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(getAppId());
        long jLongValue = -1;
        try {
            String[] strArr = {"2", "16"};
            if (appContextByAppId != null && (appInfo = appContextByAppId.getAppInfo()) != null) {
                techType = appInfo.getTechType();
            } else {
                techType = null;
            }
            if (ArraysKt___ArraysKt.contains(strArr, techType) || appContextByAppId == null || (miniAppStatusService = (MiniAppStatusService) appContextByAppId.getService(MiniAppStatusService.class)) == null || (startUpTimeMs = miniAppStatusService.getStartUpTimeMs()) == null) {
                startUpTimeMs = -1L;
            }
            jLongValue = startUpTimeMs.longValue();
            return jLongValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.v.web8.NestWebView", "getAppStartTime", "java/lang/Throwable", ProfileManager.VERSION);
            return jLongValue;
        }
    }

    public final JSONObject getExtConfig() {
        String str;
        boolean z;
        MiniAppMetaInfo miniAppMetaInfo;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        JSONObject jSONObject = null;
        if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null) {
            str = miniAppMetaInfo.mExtJson;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!(!z)) {
            str = null;
        }
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.NestWebView", "getExtConfig", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.TAG, "extJson err:", e);
            }
            if (jSONObject != null) {
                return jSONObject;
            }
        }
        return new JSONObject();
    }

    public final boolean isRemoteDebug() throws NumberFormatException {
        SchemaInfo schemaInfo;
        JSONObject inspect;
        String strOptString;
        String strOptString2;
        int i;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao == null || (schemaInfo = miniAppFileDao.schema) == null || (inspect = schemaInfo.getInspect()) == null || (strOptString = inspect.optString("gtoken")) == null) {
            return false;
        }
        JSONObject jsonObjectCustomField = schemaInfo.getJsonObjectCustomField("ide_config");
        if (jsonObjectCustomField == null || (strOptString2 = jsonObjectCustomField.optString("local_debug")) == null) {
            strOptString2 = "false";
        }
        boolean zAreEqual = Intrinsics.areEqual(strOptString2, "true");
        String customField = schemaInfo.getCustomField("ide_inspect_version");
        if (customField != null) {
            i = Integer.parseInt(customField);
        } else {
            i = 0;
        }
        if (strOptString.length() <= 0) {
            return false;
        }
        if (((!StringsKt__StringsJVMKt.startsWith$default(strOptString, "wss:", false, 2, null) || zAreEqual) && (!StringsKt__StringsJVMKt.startsWith$default(strOptString, "ws:", false, 2, null) || !zAreEqual)) || i < 3) {
            return false;
        }
        return true;
    }

    public final void renderGone() throws JSONException {
        String str;
        PageTimeline pageTimeline;
        this.mKernelError = new ErrorCodeEvent(ErrorCode.WEBVIEW.ON_RENDER_PROCESS_GONE, "render process gone", null, null);
        PageRouteParams pageRouteParams = this.routeParams;
        if (pageRouteParams != null && (str = pageRouteParams.routeId) != null) {
            JSONObject point = new JSONObject().put("name", "webview_renderGone").put("timestamp", System.currentTimeMillis());
            BdpAppContext mAppContext = getMAppContext();
            if (mAppContext != null && (pageTimeline = (PageTimeline) mAppContext.getService(PageTimeline.class)) != null) {
                Intrinsics.checkNotNullExpressionValue(point, "point");
                pageTimeline.diagnosePointEvent(str, point);
            }
        }
    }

    public final void reportWebViewTimeline() {
        String strLIZLLL;
        PageTimeline pageTimeline;
        IBdpTTWebViewExtension mWebViewExtension = getMWebViewExtension();
        if (mWebViewExtension == null || (strLIZLLL = mWebViewExtension.LIZLLL()) == null) {
            strLIZLLL = "{}";
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(strLIZLLL).optJSONObject("loading");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            BdpAppContext mAppContext = getMAppContext();
            if (mAppContext != null && (pageTimeline = (PageTimeline) mAppContext.getService(PageTimeline.class)) != null) {
                pageTimeline.webViewTimelineEvent(getRouteId(), jSONObjectOptJSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.v.web8.NestWebView", "reportWebViewTimeline", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, th);
        }
    }

    public final void stcCoverageStatistics() {
        JsRuntimeService jsRuntimeService;
        JsRuntimeService jsRuntimeService2;
        BdpAppContext mAppContext = getMAppContext();
        if (mAppContext != null && (jsRuntimeService = (JsRuntimeService) mAppContext.getService(JsRuntimeService.class)) != null && jsRuntimeService.isSTCCoverageTest()) {
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.put("webview_id", Integer.valueOf(this.webviewId));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build());
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JsonBuilder().put(\"webvi…iewId).build().toString()");
            BdpAppContext mAppContext2 = getMAppContext();
            if (mAppContext2 != null && (jsRuntimeService2 = (JsRuntimeService) mAppContext2.getService(JsRuntimeService.class)) != null) {
                jsRuntimeService2.sendMsgToJsCore("onCollectCoverageData", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }

    public final Chain<ErrorCodeEvent> waitHtmlReady() {
        WebJsFileResult orCreateLoadJsResult = getOrCreateLoadJsResult(WebJsFileType.Html.INSTANCE);
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value = orCreateLoadJsResult.finishResult.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.onCPU();
        chainCreate.runOnAsync(builder);
        chainCreate.trace("triggerHtmlReady");
        Chain chainCertain = chainCreate.joinIfAbsent(orCreateLoadJsResult.triggerResult, new ALambdaS587S0200000_11(this, orCreateLoadJsResult, 266)).certain(new ALambdaS998S0100000_11(orCreateLoadJsResult, 92));
        chainCertain.trace("waitHtmlReady");
        Chain chainWaitIfAbsent = chainCertain.waitIfAbsent(orCreateLoadJsResult.finishResult, this.mHtmlTimeoutSec * 1000);
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(orCreateLoadJsResult, 659);
        return chainWaitIfAbsent.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.view.webcore.NestWebView$waitHtmlReady$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        });
    }

    public final Chain<ErrorCodeEvent> waitPathFrameReady() throws Exception {
        String str;
        BdpAppContext mAppContext = getMAppContext();
        if (mAppContext != null) {
            MiniAppFileDao miniAppFileDao = this.mBindFileDao;
            PageRouteParams pageRouteParams = this.routeParams;
            if (pageRouteParams != null) {
                str = pageRouteParams.url;
            } else {
                str = null;
            }
            if (miniAppFileDao != null && str != null) {
                WebJsFileResult orCreateLoadJsResult = getOrCreateLoadJsResult(WebJsFileType.PathFrame.INSTANCE);
                Chain<ErrorCodeEvent> chainTriggerPathFrameReady = triggerPathFrameReady(str, miniAppFileDao, mAppContext);
                chainTriggerPathFrameReady.trace("waitPathFrameReady");
                return chainTriggerPathFrameReady.join(new ALambdaS587S0200000_11(orCreateLoadJsResult, this, 269));
            }
            throw new Exception("you must bind fileDao and pagePath first!");
        }
        throw new Exception("you must bind appContext!");
    }

    private final ErrorCodeEvent getError() {
        AbsentValue<ErrorCodeEvent> absentValue;
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value;
        AbsentValue<ErrorCodeEvent> absentValue2;
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value2;
        ErrorCodeEvent v;
        AbsentValue<ErrorCodeEvent> absentValue3;
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value3;
        ErrorCodeEvent v2;
        AbsentValue<ErrorCodeEvent> absentValue4;
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value4;
        ErrorCodeEvent v3;
        AbsentValue<ErrorCodeEvent> absentValue5;
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value5;
        ErrorCodeEvent v4;
        ErrorCodeEvent errorCodeEvent = this.mKernelError;
        if (errorCodeEvent == null) {
            WebJsFileResult webJsFileResult = this.mLoadWebJsResult.get(WebJsFileType.Html.INSTANCE);
            if (webJsFileResult == null || (absentValue5 = webJsFileResult.finishResult) == null || (value5 = absentValue5.getValue()) == null || (v4 = value5.getV()) == null) {
                WebJsFileResult webJsFileResult2 = this.mLoadWebJsResult.get(WebJsFileType.MsgPort.INSTANCE);
                if (webJsFileResult2 == null || (absentValue4 = webJsFileResult2.finishResult) == null || (value4 = absentValue4.getValue()) == null || (v3 = value4.getV()) == null) {
                    WebJsFileResult webJsFileResult3 = this.mLoadWebJsResult.get(WebJsFileType.IndustrySdk.INSTANCE);
                    if (webJsFileResult3 == null || (absentValue3 = webJsFileResult3.finishResult) == null || (value3 = absentValue3.getValue()) == null || (v2 = value3.getV()) == null) {
                        WebJsFileResult webJsFileResult4 = this.mLoadWebJsResult.get(WebJsFileType.PageFrame.INSTANCE);
                        if (webJsFileResult4 == null || (absentValue2 = webJsFileResult4.finishResult) == null || (value2 = absentValue2.getValue()) == null || (v = value2.getV()) == null) {
                            WebJsFileResult webJsFileResult5 = this.mLoadWebJsResult.get(WebJsFileType.PathFrame.INSTANCE);
                            if (webJsFileResult5 == null || (absentValue = webJsFileResult5.finishResult) == null || (value = absentValue.getValue()) == null) {
                                return null;
                            }
                            return value.getV();
                        }
                        return v;
                    }
                    return v2;
                }
                return v3;
            }
            return v4;
        }
        return errorCodeEvent;
    }

    public final void openSkeleton() throws Exception {
        String str;
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        PageRouteParams pageRouteParams = this.routeParams;
        String str2 = null;
        if (pageRouteParams != null) {
            str = pageRouteParams.url;
        } else {
            str = null;
        }
        BdpAppContext mAppContext = getMAppContext();
        if (mAppContext != null) {
            if (miniAppFileDao != null && str != null) {
                int skeletonStrategy = ((SkeletonService) mAppContext.getService(SkeletonService.class)).getSkeletonStrategy();
                if (skeletonStrategy != 2 && skeletonStrategy != 4 && skeletonStrategy != 3) {
                    return;
                }
                String pagePath = AppConfigParser.getPagePath(str);
                C0IXY startPageVerifyResult = ((LaunchScheduler) mAppContext.getService(LaunchScheduler.class)).getStartPageVerifyResult();
                if (startPageVerifyResult != null) {
                    str2 = startPageVerifyResult.LIZIZ;
                }
                boolean zEquals = TextUtils.equals(pagePath, str2);
                if ((skeletonStrategy == 3 && zEquals && ((SkeletonService) mAppContext.getService(SkeletonService.class)).getShowLoading()) || !((SkeletonService) mAppContext.getService(SkeletonService.class)).enableSkeleton(mAppContext.getAppInfo().getSchemeInfo())) {
                    return;
                }
                loadSkeletonPage(pagePath, miniAppFileDao, mAppContext);
                return;
            }
            throw new Exception("you must bind fileDao and pagePath first!");
        }
        throw new Exception("you must bind appContext!");
    }

    public final void setCanScrollUp(boolean z) {
        this.canScroll = z;
    }

    public final void setDisableScroll(boolean z) {
        this.disableScroll = z;
    }

    public final void setMWebViewProfiler(C0JCQ c0jcq) {
        this.mWebViewProfiler = c0jcq;
    }

    public final void addNewJsFile(String str) {
        synchronized (this.mHasLoadJsFile) {
            this.mHasLoadJsFile.add(str);
        }
    }

    public boolean com_tt_miniapp_view_webcore_NestWebView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.forceStay) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final boolean hasLoadJsFile(String str) {
        boolean zContains;
        synchronized (this.mHasLoadJsFile) {
            zContains = this.mHasLoadJsFile.contains(str);
        }
        return zContains;
    }

    public final void setVideoFullScreenHelper(VideoFullScreenHelper videoFullScreenHelper) {
        Intrinsics.checkNotNullParameter(videoFullScreenHelper, "videoFullScreenHelper");
        this.mVideoHelper = videoFullScreenHelper;
    }

    public static void com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(NestWebView nestWebView) {
        if (C0WN4.LIZIZ(nestWebView, HostLancetType.WebViewLancet)) {
            nestWebView.com_tt_miniapp_view_webcore_NestWebView__onDetachedFromWindow$___twin___();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(nestWebView);
            nestWebView.com_tt_miniapp_view_webcore_NestWebView__onDetachedFromWindow$___twin___();
        }
    }

    private final void initPerformanceMonitor(BdpAppContext bdpAppContext) {
        final PerformanceService performanceService = (PerformanceService) bdpAppContext.getService(PerformanceService.class);
        if (performanceService.isHitPerformanceCollectSample(PerfMonitor.MonitorType.WEBVIEW)) {
            this.mSimpleScrollStateListener = new SimpleWebViewScrollStateChangedListener() { // from class: com.tt.miniapp.view.webcore.NestWebView.initPerformanceMonitor.1
                @Override // com.tt.miniapp.view.webcore.SimpleWebViewScrollStateChangedListener
                public void onStartFling() {
                    performanceService.startLongTaskMonitor(this);
                }

                @Override // com.tt.miniapp.view.webcore.SimpleWebViewScrollStateChangedListener
                public void onStartScroll() {
                    FrameMetricsHelper.INSTANCE.startMonitor();
                    performanceService.startMonitorFps(this.hashCode(), PerfMonitor.MonitorScene.SCROLL);
                }

                @Override // com.tt.miniapp.view.webcore.SimpleWebViewScrollStateChangedListener
                public void onStopFling(long j) {
                    performanceService.stopLongTaskMonitor(this, j);
                }

                @Override // com.tt.miniapp.view.webcore.SimpleWebViewScrollStateChangedListener
                public void onStopScroll(long j) {
                    FrameMetricsHelper.INSTANCE.stopMonitor();
                    performanceService.stopMonitorFps(this.hashCode());
                }
            };
        }
    }

    public final String concatJsFileName(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("//ttwebview-custom-url:");
        sb.append(str);
        sb.append("\n");
        return StringBuilderCache.release(sb);
    }

    public final AbsentValue<Boolean> getWebviewReadyResult(MiniAppFileDao miniAppFileDao) {
        AbsentValue<Boolean> absentValueInjectRuntimeEnv;
        synchronized (this.mWebEnvAbsentLock) {
            absentValueInjectRuntimeEnv = this.mWebEnvAbsent;
            if (absentValueInjectRuntimeEnv == null) {
                absentValueInjectRuntimeEnv = WebViewEnv.Companion.injectRuntimeEnv(this, miniAppFileDao, false);
                this.mWebEnvAbsent = absentValueInjectRuntimeEnv;
            }
        }
        return absentValueInjectRuntimeEnv;
    }

    public final void setDetectingBlankScreen(boolean z) {
        if (this.isDetectingBlankScreen && !z) {
            PuppetValue<Object> puppetValue = this.destroySuspend;
            if (puppetValue != null) {
                puppetValue.resume(null);
            }
            this.destroySuspend = null;
        }
        this.isDetectingBlankScreen = z;
    }

    private final WebJsFileResult getOrCreateLoadJsResult(WebJsFileType webJsFileType) {
        if (Build.VERSION.SDK_INT >= 24) {
            WebJsFileResult webJsFileResultComputeIfAbsent = this.mLoadWebJsResult.computeIfAbsent(webJsFileType, new Function() { // from class: com.tt.miniapp.view.webcore.NestWebView.getOrCreateLoadJsResult.1
                @Override // java.util.function.Function
                public final WebJsFileResult apply(WebJsFileType it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new WebJsFileResult();
                }
            });
            Intrinsics.checkNotNullExpressionValue(webJsFileResultComputeIfAbsent, "{\n            mLoadWebJs…)\n            }\n        }");
            return webJsFileResultComputeIfAbsent;
        }
        WebJsFileResult webJsFileResult = this.mLoadWebJsResult.get(webJsFileType);
        if (webJsFileResult != null) {
            return webJsFileResult;
        }
        WebJsFileResult webJsFileResult2 = new WebJsFileResult();
        WebJsFileResult webJsFileResultPutIfAbsent = this.mLoadWebJsResult.putIfAbsent(webJsFileType, webJsFileResult2);
        if (webJsFileResultPutIfAbsent == null) {
            return webJsFileResult2;
        }
        return webJsFileResultPutIfAbsent;
    }

    public final void bindIRender(WebViewManager.IRender iRender) throws Exception {
        Intrinsics.checkNotNullParameter(iRender, "iRender");
        BdpAppContext mAppContext = getMAppContext();
        if (mAppContext != null) {
            MiniAppFileDao miniAppFileDao = this.mBindFileDao;
            if (miniAppFileDao != null) {
                PageRouteParams pageRouteParams = this.routeParams;
                if (pageRouteParams != null) {
                    boolean mIsRemoteDebug = ((RemoteDebugManager) mAppContext.getService(RemoteDebugManager.class)).getMIsRemoteDebug();
                    this.mWebBridge.bindAppContext(mAppContext, iRender);
                    sendAppRouteEvent(pageRouteParams, miniAppFileDao, mIsRemoteDebug);
                    return;
                }
                throw new Exception("must call bindAppContext first!");
            }
            throw new Exception("must call bindAppContext first!");
        }
        throw new Exception("must call bindAppContext first!");
    }

    public final AbsentValue<Boolean> checkIndustryReadyResult(MiniAppFileDao miniAppFileDao) {
        AbsentValue<Boolean> absentValue = this.mIndustryEnvAbsent;
        if (absentValue != null) {
            return absentValue;
        }
        if (getOrCreateLoadJsResult(WebJsFileType.IndustrySdk.INSTANCE).triggerResult.getValue() != null && this.hasCallIndustrySDKReady.compareAndSet(false, true)) {
            logInfo(this.TAG, "call onIndustrySDKReady");
            this.mIndustryEnvAbsent = WebViewEnv.Companion.injectRuntimeEnv(this, miniAppFileDao, true);
        }
        return this.mIndustryEnvAbsent;
    }

    public final String produceJsVal(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_KJS");
        Chain.Companion.getClass();
        sb.append(Chain.LJIIJJI.incrementAndGet());
        sb.append('_');
        return StringBuilderCache.release(sb);
    }

    private final Pair<String, Long> resolveReadyKey(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            return TuplesKt.to(str, -1L);
        }
        try {
            return TuplesKt.to(listSplit$default.get(0), Long.valueOf(Long.parseLong((String) listSplit$default.get(1))));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.v.web8.NestWebView", "resolveReadyKey", "java/lang/Throwable", ProfileManager.VERSION);
            return TuplesKt.to(str, -1L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        int action = ev.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.mDispatchedUpOrCancelEvent = true;
            }
        } else {
            this.mDownEvent = MotionEvent.obtain(ev);
            this.mConsumedDownEvent = zDispatchTouchEvent;
            this.mDispatchedUpOrCancelEvent = false;
            this.canScroll = true;
        }
        SimpleWebViewScrollStateChangedListener simpleWebViewScrollStateChangedListener = this.mSimpleScrollStateListener;
        if (simpleWebViewScrollStateChangedListener != null) {
            simpleWebViewScrollStateChangedListener.handleTouchEvent(ev);
        }
        BdpLogger.i(this.TAG, "dispatchTouchEvent: consumed = ", Boolean.valueOf(zDispatchTouchEvent), " event action = ", Integer.valueOf(ev.getAction()));
        return zDispatchTouchEvent;
    }

    public final void loadScript(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append("_webId_");
        sb.append(this.webviewId);
        String strRelease = StringBuilderCache.release(sb);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.lock(strRelease);
        Chain<N> chainJoin = chainCreate.join(new ALambdaS230S1100000_11(this, filePath, 118));
        chainJoin.unlock(strRelease);
        Chain chainJoin2 = chainJoin.join(new ALambdaS230S1100000_11(this, filePath, 119));
        final ALambdaS230S1100000_11 aLambdaS230S1100000_11 = new ALambdaS230S1100000_11(this, filePath, 120);
        chainJoin2.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.view.webcore.NestWebView$loadScript$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS230S1100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.mDestroyed) {
            return;
        }
        if (BdpTrace.ENABLE) {
            BdpTrace.appendTrace("NestWebView(webId:" + this.webviewId + ") loadUrl:" + url, null);
        }
        try {
            INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(this, url);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.NestWebView", "lour", "java/lang/Exception", ProfileManager.VERSION);
            logError(this.TAG, "NestWebView load url:" + url, e);
        }
    }

    public final Chain<ErrorCodeEvent> appendPageFrame(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (getMAppContext() != null) {
            return Chain.Companion.simple(new ErrorCodeEvent(ErrorCode.WEBVIEW.APPEND_PAGE_FRAME, "can not append pageFrame if already bound appContext", null, null));
        }
        if (!this.preloadLoadPageFramePaths.isEmpty() && !this.preloadLoadPageFramePaths.contains(path)) {
            MiniAppFileDao miniAppFileDao = this.mBindFileDao;
            if (miniAppFileDao == null) {
                return Chain.Companion.simple(new ErrorCodeEvent(ErrorCode.WEBVIEW.APPEND_PAGE_FRAME, "mBindFileDao == null", null, null));
            }
            Chain map = Chain.Companion.create().waitIfAbsent(getOrCreateLoadJsResult(WebJsFileType.PageFrame.INSTANCE).triggerResult, this.mFrameTimeoutSec * 1000).map(AFLambdaS424S0000000_11.get$arr$(226));
            map.lock(this.appendPageFrameLock);
            Chain chainJoin = map.join(new ALambdaS180S1200000_11(this, path, miniAppFileDao, 53));
            chainJoin.unlock(this.appendPageFrameLock);
            return chainJoin.certain(AFLambdaS473S0000000_11.get$arr$(34));
        }
        Chain.Companion companion = Chain.Companion;
        ErrorCode.WEBVIEW webview = ErrorCode.WEBVIEW.APPEND_PAGE_FRAME;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadPageFrame is empty or has loaded:");
        sb.append(path);
        return companion.simple(new ErrorCodeEvent(webview, StringBuilderCache.release(sb), null, null));
    }

    public final Chain<Pair<Integer, String>> loadScriptAsync(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (StringsKt__StringsJVMKt.startsWith$default(filePath, "ttpageframe://", false, 2, null)) {
            MiniAppFileDao miniAppFileDao = this.mBindFileDao;
            if (miniAppFileDao == null) {
                return Chain.Companion.simple(TuplesKt.to(Integer.valueOf(JsLoaderBase.LoadScriptErrorCode.OTHER.getCode()), "not bound fileDao"));
            }
            BdpAppContext mAppContext = getMAppContext();
            if (mAppContext == null) {
                return Chain.Companion.simple(TuplesKt.to(Integer.valueOf(JsLoaderBase.LoadScriptErrorCode.OTHER.getCode()), "not bound appContext"));
            }
            PageRouteParams pageRouteParams = this.routeParams;
            if (pageRouteParams == null) {
                return Chain.Companion.simple(TuplesKt.to(Integer.valueOf(JsLoaderBase.LoadScriptErrorCode.OTHER.getCode()), "not bound routeParams"));
            }
            return triggerPathFrameReady(pageRouteParams.getPath(), miniAppFileDao, mAppContext).join(new ALambdaS331S0300000_11(this, pageRouteParams, miniAppFileDao, 172));
        }
        return this.jscLoader.loadPkgFileData(filePath, false, false).join(new ALambdaS948S0100000_11(this, 651));
    }

    @Override // com.tt.miniapp.webbridge.WebBridge.DocumentReadyCallback
    public void onReady(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onReady:");
        sb.append(param);
        logInfo(str, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(param, "page-frame.html")) {
            WebJsFileResult orCreateLoadJsResult = getOrCreateLoadJsResult(WebJsFileType.Html.INSTANCE);
            orCreateLoadJsResult.setFinishTimeMillis(System.currentTimeMillis());
            orCreateLoadJsResult.finishResult.setValueIfAbsent(null);
            return;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(param, "path_frame_ready", false, 2, null)) {
            WebJsFileResult orCreateLoadJsResult2 = getOrCreateLoadJsResult(WebJsFileType.PathFrame.INSTANCE);
            orCreateLoadJsResult2.runJsTimeMillis = resolveReadyKey(param).getSecond().longValue();
            orCreateLoadJsResult2.setFinishTimeMillis(System.currentTimeMillis());
            orCreateLoadJsResult2.finishResult.setValueIfAbsent(null);
            return;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(param, "page_frame_ready", false, 2, null)) {
            WebJsFileResult orCreateLoadJsResult3 = getOrCreateLoadJsResult(WebJsFileType.PageFrame.INSTANCE);
            orCreateLoadJsResult3.runJsTimeMillis = resolveReadyKey(param).getSecond().longValue();
            orCreateLoadJsResult3.setFinishTimeMillis(System.currentTimeMillis());
            orCreateLoadJsResult3.finishResult.setValueIfAbsent(null);
            return;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(param, "industry_ready", false, 2, null)) {
            return;
        }
        WebJsFileResult orCreateLoadJsResult4 = getOrCreateLoadJsResult(WebJsFileType.IndustrySdk.INSTANCE);
        orCreateLoadJsResult4.runJsTimeMillis = resolveReadyKey(param).getSecond().longValue();
        orCreateLoadJsResult4.setFinishTimeMillis(System.currentTimeMillis());
        orCreateLoadJsResult4.finishResult.setValueIfAbsent(null);
    }

    public final void setBizCustomInfo(MiniAppFileDao miniAppFileDao) {
        String version;
        String pluginName;
        PluginFileDao fileDao;
        PluginMetaInfo pluginMetaInfo;
        Lazy lazy = TTWebViewConfig.LIZ;
        if (!((Boolean) TTWebViewConfig.LJ.getValue()).booleanValue()) {
            return;
        }
        BdpLogger.i(this.TAG, "set biz custom info");
        PageRouteParams pageRouteParams = this.routeParams;
        if (pageRouteParams != null && (pluginName = PluginFileManager.getPluginName(pageRouteParams.getPath())) != null && (fileDao = PluginSources.getFileDao(pluginName)) != null && (pluginMetaInfo = fileDao.metaInfo) != null) {
            version = pluginMetaInfo.getVersion();
        } else {
            version = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("if(typeof ttwebview === 'object' && typeof ttwebview.setBizCustomInfo === 'function') {ttwebview.setBizCustomInfo('tma_app_id', '");
        sb.append(miniAppFileDao.metaInfo.appId);
        sb.append("') \nttwebview.setBizCustomInfo('tma_jssdk_version', '");
        sb.append(this.baseBundle.getBaseBundleModel().getVersionInfo().getUpdateVersionStr());
        sb.append("') \nttwebview.setBizCustomInfo('tma_sdk_version', '");
        sb.append(MiniAppVersionHelper.INSTANCE.LIZ());
        sb.append("') \nttwebview.setBizCustomInfo('tma_app_version', '");
        sb.append(miniAppFileDao.metaInfo.version);
        sb.append("') \nttwebview.setBizCustomInfo('tma_plugin_version', '");
        sb.append(version);
        sb.append("') \n}");
        evalJavascript("bizCustomInfo", StringBuilderCache.release(sb), null).start();
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String script, ValueCallback<String> valueCallback) {
        Intrinsics.checkNotNullParameter(script, "script");
        evalJavascript("", script, valueCallback).start();
    }

    @Override // android.webkit.WebView
    public void flingScroll(int i, int i2) {
        if (this.forceStay) {
            return;
        }
        super.flingScroll(i, i2);
    }

    public final Chain<List<PkgFileData>> loadPageFrame(String str, MiniAppFileDao miniAppFileDao) {
        return MiniAppSources.LIZ(miniAppFileDao, MiniAppSources.regularPath(str));
    }

    @Override // android.webkit.WebView, android.view.View
    public void setLayerType(int i, Paint paint) {
        if (this.mDestroyed) {
            return;
        }
        super.setLayerType(i, paint);
    }

    public final Chain<Pair<String, byte[]>> loadSkeletonJs(String str, MiniAppFileDao miniAppFileDao) {
        String strRegularPath = MiniAppSources.regularPath(str);
        if (PluginFileManager.getPluginName(strRegularPath) == null) {
            return MiniAppSources.LIZJ(strRegularPath, miniAppFileDao);
        }
        return Chain.Companion.simple(null);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (this.disableScroll) {
            super.scrollTo(0, 0);
        } else {
            if (this.forceStay) {
                return;
            }
            super.scrollTo(i, i2);
        }
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(BaseWebView baseWebView, String str) {
        if (C0WN4.LIZIZ(baseWebView, HostLancetType.SecLinkLancet)) {
            com_tt_miniapp_view_webcore_NestWebView_466823231_com_tt_miniapp_view_webcore_BaseWebView_loadUrl_super(baseWebView, str);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(baseWebView, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        com_tt_miniapp_view_webcore_NestWebView_466823231_com_tt_miniapp_view_webcore_BaseWebView_loadUrl_super(baseWebView, str);
    }

    public static boolean com_tt_miniapp_view_webcore_NestWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NestWebView nestWebView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nestWebView.com_tt_miniapp_view_webcore_NestWebView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, nestWebView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.NestWebView", "com_tt_miniapp_view_webcore_NestWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final ComponentConfig getOrInitComponentConfig(String str, String str2) {
        MiniAppMetaInfo miniAppMetaInfo;
        ComponentConfig componentConfig = this.mComponentConfig;
        if (componentConfig == null) {
            componentConfig = new ComponentConfig(this);
        }
        if (str == null) {
            MiniAppFileDao miniAppFileDao = this.mBindFileDao;
            if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null) {
                str = miniAppMetaInfo.appId;
            } else {
                str = null;
            }
        }
        if (str2 == null) {
            PageRouteParams pageRouteParams = this.routeParams;
            if (pageRouteParams != null) {
                str2 = pageRouteParams.getPath();
            } else {
                str2 = null;
            }
        }
        componentConfig.setUpEnv(str, str2);
        this.mComponentConfig = componentConfig;
        return componentConfig;
    }

    private final void setMiniAppFileDao(MiniAppFileDao miniAppFileDao, String str) throws Exception {
        MiniAppFileDao miniAppFileDao2 = this.mBindFileDao;
        if (miniAppFileDao2 != null && !Intrinsics.areEqual(miniAppFileDao2.cachePkgId, miniAppFileDao.cachePkgId)) {
            throw new Exception("can not rebound not same fileDao");
        }
        if (this.mBindFileDao == null) {
            this.mBindFileDao = miniAppFileDao;
            setAppId(miniAppFileDao.metaInfo.appId);
            getOrInitComponentConfig(miniAppFileDao.metaInfo.appId, str);
            this.mWebClient.bindMiniAppFileDao(miniAppFileDao);
            this.jscLoader.bindFileDao(miniAppFileDao);
        }
    }

    public final void dispatchTouchEventWithDownCheck(MotionEvent downEvent, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(downEvent, "downEvent");
        Intrinsics.checkNotNullParameter(ev, "ev");
        MotionEvent motionEvent = this.mDownEvent;
        boolean z = false;
        if (motionEvent != null && motionEvent.getDownTime() == downEvent.getDownTime()) {
            z = true;
            if (Intrinsics.areEqual(downEvent, ev)) {
                return;
            }
        }
        int action = ev.getAction();
        if (action != 1 && action != 3) {
            if (!z) {
                dispatchTouchEvent(downEvent);
            }
        } else if (!z || this.mDispatchedUpOrCancelEvent) {
            return;
        }
        dispatchTouchEvent(ev);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url, Map<String, String> additionalHttpHeaders) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(additionalHttpHeaders, "additionalHttpHeaders");
        if (this.mDestroyed) {
            logInfo(this.TAG, "loadUrl err: NestWebView is mDestroyed");
            return;
        }
        try {
            INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(this, url, additionalHttpHeaders);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.NestWebView", "lour", "java/lang/Exception", ProfileManager.VERSION);
            logError(this.TAG, O.C("load url:", url), e);
        }
    }

    public final void preloadWithMiniAppFileDao(String preloadPath, MiniAppFileDao fileDao) throws Exception {
        Intrinsics.checkNotNullParameter(preloadPath, "preloadPath");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        if (getMAppContext() == null) {
            setMiniAppFileDao(fileDao, preloadPath);
            triggerPageFrameReady(preloadPath, fileDao).certain(new ALambdaS998S0100000_11(this, 90)).start(new ALambdaS895S0100000_11(this, 156));
            return;
        }
        throw new Exception("can not bound fileDao, because has bound app context!");
    }

    public final void reportPageResult(BdpAppContext appContext, String pageUrl) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.join(new ALambdaS948S0100000_11(this, 654)).map(new ALambdaS180S1200000_11(appContext, this, pageUrl, 55)).start();
    }

    public final void setForceStay(boolean z, Function0<Unit> onMotionEventSent) {
        Intrinsics.checkNotNullParameter(onMotionEventSent, "onMotionEventSent");
        if (z) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 10.0f, 10.0f, 0);
            onTouchEvent(motionEventObtain);
            BdpPool.postMain(10L, new ALambdaS31S0300100_11(jUptimeMillis, (long) this, (NestWebView) motionEventObtain, (MotionEvent) onMotionEventSent, (Function0<Unit>) 2));
            return;
        }
        this.forceStay = true;
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(BaseWebView baseWebView, String str) {
        if (C0WN4.LIZIZ(baseWebView, HostLancetType.SecWebViewLancet)) {
            INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(baseWebView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(baseWebView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(baseWebView, str);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(BaseWebView baseWebView, String str) {
        if (C0WN4.LIZIZ(baseWebView, HostLancetType.MultiPlatformLancet)) {
            INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(baseWebView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(baseWebView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(baseWebView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(baseWebView, str);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(BaseWebView baseWebView, String str) {
        if (C0WN4.LIZIZ(baseWebView, HostLancetType.WebViewLancet)) {
            INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(baseWebView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(baseWebView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(baseWebView, str);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, baseWebView);
        }
    }

    public final void animateScrollBy(int i, long j) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.scrollAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.scrollAnimator) != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i);
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.view.webcore.NestWebView$animateScrollBy$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Integer num;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                    NestWebView nestWebView = this.this$0;
                    super/*android.webkit.WebView*/.scrollTo(nestWebView.getScrollX(), num.intValue());
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: com.tt.miniapp.view.webcore.NestWebView$animateScrollBy$1$2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                this.this$0.scrollAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.this$0.scrollAnimator = null;
            }
        });
        this.scrollAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.start();
    }

    public final Chain<Boolean> checkNeedLoadIndustrySdk(String str, MiniAppFileDao miniAppFileDao) {
        if (!miniAppFileDao.metaInfo.dependIndustrySdk && !MiniAppIndustrySdkManager.LJIILL(str)) {
            return Chain.Companion.simple(Boolean.FALSE);
        }
        if (!IndustrySDKLazyLoadAB.LIZ(miniAppFileDao.metaInfo.appId)) {
            return Chain.Companion.simple(Boolean.TRUE);
        }
        String pagePath = AppConfigParser.getPagePath(str);
        if (miniAppFileDao.metaInfo.LJIILJJIL(pagePath) != null) {
            return Chain.Companion.simple(Boolean.FALSE);
        }
        if (MiniAppIndustrySdkManager.LJIILL(pagePath)) {
            return Chain.Companion.simple(Boolean.TRUE);
        }
        return miniAppFileDao.loadAppConfig(str).map(new ALambdaS230S1100000_11(pagePath, miniAppFileDao, 117));
    }

    public final Chain<ErrorCodeEvent> triggerPageFrameReady(String str, MiniAppFileDao miniAppFileDao) {
        WebJsFileResult orCreateLoadJsResult = getOrCreateLoadJsResult(WebJsFileType.PageFrame.INSTANCE);
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value = orCreateLoadJsResult.triggerResult.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        String pagePath = AppConfigParser.getPagePath(str);
        this.preloadLoadPageFramePaths.add(pagePath);
        Chain<N> chainJoin = checkNeedLoadIndustrySdk(str, miniAppFileDao).join(new ALambdaS948S0100000_11(this, 656));
        chainJoin.trace("triggerPageFrameReady");
        return chainJoin.joinIfAbsent(orCreateLoadJsResult.triggerResult, new ALambdaS30S2300000_11(orCreateLoadJsResult, this, str, miniAppFileDao, pagePath, 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00ae, code lost:
    
        r9 = new org.json.JSONObject();
        r9.put("codeCacheHit", r12.optBoolean("codeCacheHit"));
        r9.put("noCacheReason", r12.optString("noCacheReason"));
        r9.put("durCompile", r12.optInt("durCompile"));
        r9.put("durExecute", r12.optInt("durExecute"));
        r9.put("durProduceCodeCache", r12.optInt("durProduceCodeCache"));
        r9.put("sourceSize", r12.optInt("sourceSize"));
        r9.put("codeCacheSize", r12.optInt("codeCacheSize"));
        r9.put("compileOptions", r12.optString("compileOptions"));
        r9.put("produceOptions", r12.optString("produceOptions"));
        r18.put(r16.getShortFileLists()[r11], r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0111, code lost:
    
        com.bytedance.bdp.appbase.base.log.BdpLogger.d(r24.TAG, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0138, code lost:
    
        r4 = e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleScriptMetrics(java.lang.String r25, java.lang.String r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.webcore.NestWebView.handleScriptMetrics(java.lang.String, java.lang.String):void");
    }

    public final void forceEvaluateJavascript(final String script, final boolean z, final ValueCallback<String> valueCallback) {
        Intrinsics.checkNotNullParameter(script, "script");
        BdpPool.urgentRunOnMain(new Runnable() { // from class: com.tt.miniapp.view.webcore.NestWebView$forceEvaluateJavascript$evalRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    try {
                        NestWebView nestWebView = this;
                        String str = script;
                        final ValueCallback<String> valueCallback2 = valueCallback;
                        super/*android.webkit.WebView*/.evaluateJavascript(str, new ValueCallback() { // from class: com.tt.miniapp.view.webcore.NestWebView$forceEvaluateJavascript$evalRunnable$1.1
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(String str2) {
                                ValueCallback<String> valueCallback3 = valueCallback2;
                                if (valueCallback3 != null) {
                                    valueCallback3.onReceiveValue(str2);
                                }
                            }
                        });
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.tt.m.v.web8.NestWebView$forceEvaluateJavascript$evalRunnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        String str2 = this.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Force eval error: ");
                        sb.append(th.getMessage());
                        BdpLogger.e(str2, StringBuilderCache.release(sb));
                        return;
                    }
                }
                NestWebView nestWebView2 = this;
                String str3 = script;
                final ValueCallback<String> valueCallback3 = valueCallback;
                super/*android.webkit.WebView*/.evaluateJavascript(str3, new ValueCallback() { // from class: com.tt.miniapp.view.webcore.NestWebView$forceEvaluateJavascript$evalRunnable$1.2
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(String str4) {
                        ValueCallback<String> valueCallback4 = valueCallback3;
                        if (valueCallback4 != null) {
                            valueCallback4.onReceiveValue(str4);
                        }
                    }
                });
            }
        }, "forceEvaluateJavascript");
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(BaseWebView baseWebView, String str, Map map) {
        if (C0WN4.LIZIZ(baseWebView, HostLancetType.SecWebViewLancet)) {
            INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(baseWebView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(baseWebView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(baseWebView, str, map);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(BaseWebView baseWebView, String str, Map map) {
        if (C0WN4.LIZIZ(baseWebView, HostLancetType.MultiPlatformLancet)) {
            INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(baseWebView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(baseWebView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(baseWebView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(baseWebView, str, map);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(BaseWebView baseWebView, String str, Map map) {
        if (C0WN4.LIZIZ(baseWebView, HostLancetType.WebViewLancet)) {
            INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(baseWebView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(baseWebView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(baseWebView, str, map);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, baseWebView);
        }
    }

    private final void loadSkeletonPage(String str, MiniAppFileDao miniAppFileDao, BdpAppContext bdpAppContext) {
        Ref.LongRef longRef = new Ref.LongRef();
        miniAppFileDao.loadAppConfig(str).join(new ALambdaS48S1400000_11(this, str, bdpAppContext, longRef, miniAppFileDao, 8)).map(new ALambdaS331S0300000_11(this, bdpAppContext, longRef, 173)).start();
    }

    @Override // android.webkit.WebView
    public void loadData(String data, String str, String str2) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.mDestroyed) {
            logInfo(this.TAG, "loadData err: NestWebView is mDestroyed");
            return;
        }
        try {
            super.loadData(data, str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.NestWebView", "lod", "java/lang/Exception", ProfileManager.VERSION);
            logError(this.TAG, "loadData", e);
        }
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_webcore_NestWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(BaseWebView baseWebView, String str, Map map) {
        if (C0WN4.LIZIZ(baseWebView, HostLancetType.SecLinkLancet)) {
            m1072xacc0ecbf(baseWebView, str, map);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(baseWebView, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        m1072xacc0ecbf(baseWebView, str, map);
    }

    private final void sendAppRouteEvent(PageRouteParams pageRouteParams, MiniAppFileDao miniAppFileDao, boolean z) {
        if (!this.hasSendAppRoute.compareAndSet(false, true)) {
            return;
        }
        waitHtmlReady().join(new ALambdaS587S0200000_11(this, miniAppFileDao, 261)).join(new ALambdaS331S0300000_11(pageRouteParams, miniAppFileDao, this, 174)).join(new ALambdaS50S0310000_11(z, this, pageRouteParams, miniAppFileDao, 9)).certain(new ALambdaS998S0100000_11(this, 91)).start(new ALambdaS895S0100000_11(this, 157));
    }

    private final Chain<ErrorCodeEvent> triggerPathFrameReady(String str, MiniAppFileDao miniAppFileDao, BdpAppContext bdpAppContext) {
        WebJsFileResult orCreateLoadJsResult = getOrCreateLoadJsResult(WebJsFileType.PathFrame.INSTANCE);
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value = orCreateLoadJsResult.triggerResult.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Chain<ErrorCodeEvent> chainTriggerPageFrameReady = triggerPageFrameReady(str, miniAppFileDao);
        chainTriggerPageFrameReady.lock(this.appendPageFrameLock);
        Chain<N> map = chainTriggerPageFrameReady.map(AFLambdaS424S0000000_11.get$arr$(229));
        map.unlock(this.appendPageFrameLock);
        map.trace("triggerPathFrameReady");
        return map.joinIfAbsent(orCreateLoadJsResult.triggerResult, new ALambdaS48S1400000_11(orCreateLoadJsResult, this, str, miniAppFileDao, bdpAppContext, 9));
    }

    public final Chain<Boolean> evalJavascript(String trace, String script, ValueCallback<String> valueCallback) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(script, "script");
        if (this.mDestroyed) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("evalJavascript trace:");
            sb.append(trace);
            sb.append(" err: NestWebView is mDestroyed");
            logInfo(str, StringBuilderCache.release(sb));
            return Chain.Companion.simple(Boolean.FALSE);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("evalJavascript:");
        sb2.append(trace);
        chainCreate.trace(StringBuilderCache.release(sb2));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onMainUrgent();
        builder.nonCancel();
        chainCreate.runOnTask(builder);
        return chainCreate.map(new ALambdaS51S2200000_11(trace, (String) this, (NestWebView) script, (String) valueCallback, (ValueCallback<String>) 13));
    }

    public final ArrayList<PkgFileData> filterCpPageFrame(String str, MiniAppFileDao miniAppFileDao, List<PkgFileData> list) {
        boolean z;
        ArrayList<PkgFileData> arrayList = new ArrayList<>();
        Object value = miniAppFileDao.metaInfo.LJJIJLIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-extensionMap>(...)");
        if (((Map) value).containsKey(str) && ((Boolean) PlayLetPluginAb.LIZLLL.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        for (PkgFileData pkgFileData : list) {
            if (!hasLoadJsFile(pkgFileData.LIZIZ) && (!this.isInPreloadStatus || !pkgFileData.LJI || PluginManager.getPreloadDependPlugins())) {
                if (this.isInPreloadStatus || !pkgFileData.LJFF || !z) {
                    arrayList.add(pkgFileData);
                }
            }
        }
        return arrayList;
    }

    public final void bindAppContext(BdpAppContext appContext, MiniAppFileDao fileDao, PageRouteParams params) throws Exception {
        AbsentValue<ErrorCodeEvent> absentValue;
        AbsentValue<ErrorCodeEvent> absentValue2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(params, "params");
        PageRouteParams pageRouteParams = this.routeParams;
        if (pageRouteParams != null && !Intrinsics.areEqual(params.getPath(), pageRouteParams.getPath())) {
            throw new Exception("the path of the pageUrl is not equal to the pagePath has bound!");
        }
        this.routeParams = params;
        this.isInPreloadStatus = false;
        setMiniAppFileDao(fileDao, params.url);
        bindAppContext(appContext);
        initPerformanceMonitor(appContext);
        this.mWebClient.bindAppContext(appContext, params.getPath());
        WebJsFileResult webJsFileResult = this.mLoadWebJsResult.get(WebJsFileType.PageFrame.INSTANCE);
        AbsentValue<ErrorCodeEvent>.Value<ErrorCodeEvent> value = null;
        if (webJsFileResult != null && (absentValue2 = webJsFileResult.finishResult) != null) {
            value = absentValue2.getValue();
        }
        if (value != null) {
            this.isPreloadFrame = true;
        }
        WebJsFileResult webJsFileResult2 = this.mLoadWebJsResult.get(WebJsFileType.IndustrySdk.INSTANCE);
        if (webJsFileResult2 != null && (absentValue = webJsFileResult2.finishResult) != null && absentValue.getValue() != null) {
            this.isPreloadIndustrySdk = true;
        }
        if (isTemplateHtmlLoaded()) {
            this.isPreloadHtml = true;
        }
        BdpPreloadTimelineUtil.webUsed(this.preloadId, params.routeId);
        this.usabilityReportService = (UsabilityReportService) appContext.getService(UsabilityReportService.class);
    }

    @Override // com.tt.miniapp.view.webcore.BaseWebView, android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        SimpleWebViewScrollStateChangedListener simpleWebViewScrollStateChangedListener = this.mSimpleScrollStateListener;
        if (simpleWebViewScrollStateChangedListener != null) {
            simpleWebViewScrollStateChangedListener.onScrollChanged(i, i2, i3, i4);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        this.canScroll = !z2;
        if (this.disableScroll) {
            super.scrollTo(0, 0);
        } else {
            super.onOverScrolled(i, i2, z, z2);
        }
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String data, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.mDestroyed) {
            logInfo(this.TAG, "loadDataWithBaseURL err: NestWebView is mDestroyed");
            return;
        }
        try {
            super.loadDataWithBaseURL(str, data, str2, str3, str4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.NestWebView", "loadDataWithBaseURL", "java/lang/Exception", ProfileManager.VERSION);
            logError(this.TAG, "loadDataWithBaseURL", e);
        }
    }

    public NestWebView(Context context, BaseBundleModel baseBundleModel, C0JCQ c0jcq, String str, PreloadEntryType preloadEntryType) throws JSONException {
        super(context);
        this.baseBundle = baseBundleModel;
        this.mWebViewProfiler = c0jcq;
        this.preloadId = str;
        this.entryType = preloadEntryType;
        this.TAG = "NestWebView";
        this.mHtmlTimeoutSec = 12L;
        this.mFrameTimeoutSec = 7L;
        this.mHasLoadJsFile = new LinkedHashSet<>();
        this.tlPointCache = new TLPointCache();
        this.hasSendAppRoute = new AtomicBoolean(false);
        this.stat = ByteBuffer.allocateDirect(24);
        boolean z = true;
        this.canScroll = true;
        WebBridge webBridge = new WebBridge(this);
        this.mWebBridge = webBridge;
        ConcurrentHashMap<WebJsFileType, WebJsFileResult> concurrentHashMap = new ConcurrentHashMap<>();
        this.mLoadWebJsResult = concurrentHashMap;
        this.mLoadJsTimes = new WebJsLoadedTimes(concurrentHashMap);
        MiniAppWebClient miniAppWebClient = new MiniAppWebClient(baseBundleModel, context);
        this.mWebClient = miniAppWebClient;
        TTWebPerfBridge tTWebPerfBridge = new TTWebPerfBridge(this);
        this.ttPerfWebBridge = tTWebPerfBridge;
        this.mPreloadFlow = new ArrayList<>();
        this.preloadXPluginSet = new HashSet<>();
        this.loadScriptJsMap = new ConcurrentHashMap<>();
        this.isInPreloadStatus = true;
        this.hasCallIndustrySDKReady = new AtomicBoolean(false);
        this.preloadLoadPageFramePaths = new HashSet<>(5);
        this.appendPageFrameLock = new Object();
        this.mWebEnvAbsentLock = new Object();
        this.jscLoader = new JsLoaderBase(context, baseBundleModel);
        if (!BdpPool.isOnMain()) {
            DebugUtil.logOrThrow("NestWebView", "Init must be called on UI Thread.");
        }
        AppbrandWebSettingsUtil.setDefaultSetting(baseBundleModel.getBaseBundleModel().getVersionInfo(), getSettings());
        AppbrandWebSettingsUtil.setSafeBrowsingEnable(getSettings());
        if (DebugUtil.debug() || ChannelUtil.isLocalTest() || this.mWebViewProfiler != null) {
            if (!DebugUtil.debug() && !ChannelUtil.isLocalTest() && this.mWebViewProfiler == null) {
                z = false;
            }
            WebView.setWebContentsDebuggingEnabled(z);
        }
        setLayerType();
        webBridge.setDocumentReadyCallback(this);
        addJavascriptInterface(webBridge, "ttJSCore");
        addJavascriptInterface(new WebViewEnv(this), "Env");
        addJavascriptInterface(tTWebPerfBridge, "__ttPerfBridge__");
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this, miniAppWebClient);
        Chain<N> chainJoin = waitNativeMessagePort().join(new ALambdaS948S0100000_11(this, 644));
        chainJoin.runOnMain();
        chainJoin.certain(new ALambdaS998S0100000_11(this, 87)).start(new ALambdaS895S0100000_11(this, 155));
        int screenWidth = DevicesUtil.getScreenWidth(getContext());
        int screenHeight = DevicesUtil.getScreenHeight(getContext());
        measure(View.MeasureSpec.makeMeasureSpec(screenWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(screenHeight, 1073741824));
        layout(0, 0, screenWidth, screenHeight);
        this.nativeMessagePort = new AtomicLong(0L);
    }

    public static final class Companion {
        @JvmStatic
        public final NestWebView create(Context context, BaseBundleModel baseBundle, C0JCQ c0jcq, String preloadId, boolean z, PreloadEntryType entryType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
            Intrinsics.checkNotNullParameter(preloadId, "preloadId");
            Intrinsics.checkNotNullParameter(entryType, "entryType");
            TLPoint tLPoint = new TLPoint("create_webview_begin");
            BdpPreloadTimelineUtil.webCreatedStart(preloadId, z);
            NestWebView nestWebView = new NestWebView(context, baseBundle, c0jcq, preloadId, entryType);
            TLPoint tLPoint2 = new TLPoint("create_webview_end");
            nestWebView.tlPointCache.addNoClearPoint(tLPoint);
            nestWebView.tlPointCache.addNoClearPoint(tLPoint2);
            return nestWebView;
        }
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        if (this.forceStay) {
            return false;
        }
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }
}
