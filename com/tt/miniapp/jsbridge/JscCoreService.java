package com.tt.miniapp.jsbridge;

import X.C0IXN;
import X.C0IXO;
import X.C0IXP;
import X.C0IXQ;
import X.C0IXR;
import X.C0IXS;
import X.C0IXT;
import X.C0IXU;
import X.C0IXV;
import X.C0IXW;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.impl.common.helper.BdpAnalysisAccessFieldFilter;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.BdpLargeScreenConfigBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.lineup.LineUpService;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.navigate2.Nav2Util;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.window.utils.BdpLargeScreenConfig;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS46S1101000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS632S0200000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class JscCoreService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public static final Lazy<Boolean> failToReject$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(544));
    public final String TAG;
    public JSONObject cacheAppLaunchData;
    public final AbsentValue<Throwable> firstViewLaunchFinish;
    public Flow mAppEnterBackgroundFlow;
    public Flow mAppEnterForegroundFlow;
    public final ArrayList<RouteData> mCachedAppRouteData;
    public final AbsentValue<Throwable> mFirstRouteResult;
    public final JsRuntimeService mJsc;
    public AtomicBoolean mNeedCacheRouteData;
    public Flow mSendOnWindowResizeFlow;
    public final Object mSendRouteLock;
    public final AbsPkgSource mSource;
    public final AbsentValue<Throwable> mStartAppLaunchPostResult;
    public final AbsentValue<Throwable> mStartAppLaunchResult;
    public final AbsentValue<Throwable> mStartAppServicePostResult;
    public final AbsentValue<Throwable> mStartAppServiceResult;

    public static final boolean getFailToReject() {
        return Companion.getFailToReject();
    }

    public final JSONObject getCacheAppLaunchData() {
        return this.cacheAppLaunchData;
    }

    public final AbsentValue<Throwable> getFirstViewLaunchFinish() {
        return this.firstViewLaunchFinish;
    }

    public final Flow getMAppEnterBackgroundFlow() {
        return this.mAppEnterBackgroundFlow;
    }

    public final Flow getMAppEnterForegroundFlow() {
        return this.mAppEnterForegroundFlow;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getFailToReject$annotations() {
        }

        public final boolean getFailToReject() {
            return JscCoreService.failToReject$delegate.getValue().booleanValue();
        }
    }

    public final Chain<Event> checkAndJoinIndustrySdkReady() {
        return this.mSource.loadMiniAppFileDao().join(new ALambdaS948S0100000_11(this, 538));
    }

    public final boolean isLynxMergeRuntime() {
        JsRuntime jsRuntime = this.mJsc.getJsRuntime();
        if (jsRuntime == null || !jsRuntime.isLynxMergeRuntime()) {
            return false;
        }
        return true;
    }

    public final Chain<Throwable> waitStartAppLaunchTaskPost() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("waitStartAppLaunchTaskPost");
        return chainCreate.joinIfAbsent(this.mStartAppLaunchPostResult, new ALambdaS948S0100000_11(this, 562));
    }

    public final Chain<Throwable> waitStartAppServiceTaskPost() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("waitStartAppServiceTaskPost start");
        return chainCreate.joinIfAbsent(this.mStartAppServicePostResult, new ALambdaS948S0100000_11(this, 563));
    }

    public final Chain<Throwable> loadStartAppLaunchTask() {
        AbsentValue<Throwable>.Value<Throwable> value = this.mStartAppLaunchResult.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.priority(BdpTask.Priority.V_HIGH);
        chainCreate.runOnAsync(builder);
        chainCreate.trace("loadStartAppLaunchTask absent");
        return chainCreate.joinIfAbsent(this.mStartAppLaunchResult, new ALambdaS948S0100000_11(this, 545));
    }

    public Chain<Throwable> loadStartAppServiceTask() {
        AbsentValue<Throwable>.Value<Throwable> value = this.mStartAppServiceResult.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.priority(BdpTask.Priority.V_HIGH);
        chainCreate.runOnAsync(builder);
        chainCreate.trace("loadStartAppServiceTask start");
        return chainCreate.joinIfAbsent(this.mStartAppServiceResult, new ALambdaS948S0100000_11(this, 549));
    }

    public final boolean padAdapterMpIdEnable() {
        BdpWindowSizeUpdateService bdpWindowSizeUpdateService = (BdpWindowSizeUpdateService) BdpManager.getInst().getService(BdpWindowSizeUpdateService.class);
        if (BdpLargeScreenConfigBase.INSTANCE.enableMpIdAdapt(bdpWindowSizeUpdateService.getMpId(getAppContext())) && bdpWindowSizeUpdateService.isResizeable(getAppContext()) != null) {
            return true;
        }
        return false;
    }

    public final void sendAppEnterBackground() {
        this.mJsc.logInfo(this.TAG, "sendAppEnterBackground start");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.waitIfAbsent(this.mStartAppLaunchPostResult).join(new ALambdaS948S0100000_11(this, 550)).certain(new ALambdaS998S0100000_11(this, 58)).start(new ALambdaS895S0100000_11(this, 113));
    }

    public final Chain<Throwable> waitFirstRouteFinish() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(this.mFirstRouteResult);
        Chain<Throwable> chainJoinIfAbsent = chainCreate.waitIfAbsent(this.firstViewLaunchFinish).joinIfAbsent(this.mFirstRouteResult, new ALambdaS948S0100000_11(this, 561));
        chainJoinIfAbsent.unlock(this.mFirstRouteResult);
        return chainJoinIfAbsent;
    }

    public final void sendAppEnterForeground() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            this.mJsc.logInfo(this.TAG, "sendAppEnterForeground err no schemaInfo");
            return;
        }
        this.mJsc.logInfo(this.TAG, "sendAppEnterForeground start");
        Flow flow = this.mAppEnterForegroundFlow;
        if (flow != null) {
            flow.cancel();
        }
        Flow flow2 = this.mAppEnterBackgroundFlow;
        if (flow2 != null) {
            flow2.cancel();
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        Chain<N> chainWaitIfAbsent = chainCreate.waitIfAbsent(this.mStartAppLaunchPostResult);
        chainWaitIfAbsent.trace("prepare app enter foreground data");
        chainWaitIfAbsent.map(new ALambdaS587S0200000_11(this, schemeInfo, 218)).join(new ALambdaS948S0100000_11(this, 551)).certain(new ALambdaS998S0100000_11(this, 59)).start(new ALambdaS895S0100000_11(this, 114));
    }

    public final Chain<Throwable> sendHotAppLaunchTask() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return Chain.Companion.create().map(AFLambdaS424S0000000_11.get$arr$(196));
        }
        this.mJsc.logInfo(this.TAG, "#sendHotAppLaunchTask (start)");
        if (this.mStartAppLaunchPostResult.getValue() == null) {
            if (DebugUtil.DEBUG) {
                BdpLogger.i(this.TAG, "ignore hotAppLaunch ");
            }
            return Chain.Companion.simple(null);
        }
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11(this, 552)).appendJoin(new ALambdaS587S0200000_11(this, schemeInfo, 219)).combine(AFLambdaS424S0000000_11.get$arr$(195)).join(new ALambdaS948S0100000_11(this, 553)).certain(new ALambdaS998S0100000_11(this, 62));
    }

    public final void sendOnWindowResize() {
        AppbrandSinglePage currentPage;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow == null || (currentPage = topNormalViewWindow.getCurrentPage()) == null) {
            return;
        }
        int iConvertPxToRx = NativeDimenUtil.convertPxToRx(currentPage.getRenderWidth());
        int iConvertPxToRx2 = NativeDimenUtil.convertPxToRx(currentPage.getRenderHeight());
        JsRuntimeService jsRuntimeService = this.mJsc;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendOnWindowResize->width:");
        sb.append(iConvertPxToRx);
        sb.append(" height:");
        sb.append(iConvertPxToRx2);
        jsRuntimeService.logInfo(str, StringBuilderCache.release(sb));
        C0IXV c0ixv = new C0IXV();
        c0ixv.LIZ.put("windowWidth", Integer.valueOf(iConvertPxToRx));
        c0ixv.LIZ.put("windowHeight", Integer.valueOf(iConvertPxToRx2));
        JSONObject json = new BdpCpApiInvokeParam(c0ixv.LIZ).toJson().toJson();
        JsRuntime jsRuntime = this.mJsc.getJsRuntime();
        if (jsRuntime != null && !jsRuntime.isLynxMergeRuntime()) {
            ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).sendMsgToLynxTmaCore(getAppContext(), "onWindowResize", json);
        }
        Flow flow = this.mSendOnWindowResizeFlow;
        if (flow != null) {
            flow.cancel();
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        chainCreate.waitIfAbsent(this.mStartAppLaunchResult).join(new ALambdaS587S0200000_11(this, json, 230)).certain(new ALambdaS998S0100000_11(this, 66)).start(new ALambdaS895S0100000_11(this, 115));
    }

    public final void triggerAllCacheAppRoute() {
        long j;
        if (this.mNeedCacheRouteData.get()) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggerAllCacheAppRoute: size: ");
            sb.append(this.mCachedAppRouteData.size());
            BdpLogger.i(str, StringBuilderCache.release(sb));
            synchronized (this.mCachedAppRouteData) {
                Iterator<RouteData> it = this.mCachedAppRouteData.iterator();
                while (it.hasNext()) {
                    RouteData next = it.next();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(routeDataToJson(next));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "routeDataToJson(routeData).toString()");
                    JsRuntimeService jsRuntimeService = this.mJsc;
                    String str2 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#sendOnAppRoute send renderType:");
                    sb2.append(next.renderType.getTypeName());
                    sb2.append(" routeType:");
                    sb2.append(next.routeType);
                    sb2.append(" viewId:");
                    sb2.append(next.renderViewId);
                    sb2.append(" pageUrl=");
                    sb2.append(next.pageUrl);
                    jsRuntimeService.logInfo(str2, StringBuilderCache.release(sb2));
                    JsRuntimeService jsRuntimeService2 = this.mJsc;
                    Integer numValueOf = Integer.valueOf(next.renderViewId);
                    if (Intrinsics.areEqual(next.routeType, "appLaunch")) {
                        j = 4;
                    } else {
                        j = 6;
                    }
                    jsRuntimeService2.sendStringDataToJsCore("onAppRoute", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, numValueOf, Long.valueOf(j)).map(AFLambdaS424S0000000_11.get$arr$(202)).start();
                }
                this.mCachedAppRouteData.clear();
                this.mNeedCacheRouteData.set(false);
            }
        }
    }

    public final void setCacheAppLaunchData(JSONObject jSONObject) {
        this.cacheAppLaunchData = jSONObject;
    }

    public final void setMAppEnterBackgroundFlow(Flow flow) {
        this.mAppEnterBackgroundFlow = flow;
    }

    public final void setMAppEnterForegroundFlow(Flow flow) {
        this.mAppEnterForegroundFlow = flow;
    }

    public final String routeDataToJsonString(RouteData routeData) {
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(routeDataToJson(routeData));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "routeDataToJson(routeData).toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void sendOnAppRouteToIdeForAnnie(RouteData routeData) {
        ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).sendAppRoute(routeData.renderViewId, AppConfigParser.getPagePath(routeData.pageUrl), RenderType.ANNIE);
    }

    public final void sendOnPageEvent(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mJsc.sendJsonDataToJsCore("onPageEvent", data).certain(new ALambdaS998S0100000_11(this, 64)).start();
    }

    public final Chain<DataBuffer> appLaunchData(SchemaInfo schemaInfo) {
        String startPage = schemaInfo.getStartPage();
        if (startPage == null) {
            startPage = "";
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("prepare app launch data 1");
        chainCreate.runOnAsync();
        Chain<N> chainJoin = chainCreate.join(new ALambdaS180S1200000_11(schemaInfo, this, startPage, 39));
        chainJoin.trace("prepare app launch data 2");
        return chainJoin.map(new ALambdaS180S1200000_11(schemaInfo, this, startPage, 40));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JscCoreService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "JscCoreService";
        this.mStartAppServiceResult = new AbsentValue<>();
        this.mStartAppServicePostResult = new AbsentValue<>();
        this.mStartAppLaunchResult = new AbsentValue<>();
        this.mStartAppLaunchPostResult = new AbsentValue<>();
        this.mSendRouteLock = new Object();
        this.mJsc = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
        this.mSource = (AbsPkgSource) getAppContext().getService(AbsPkgSource.class);
        this.mCachedAppRouteData = new ArrayList<>();
        this.mNeedCacheRouteData = new AtomicBoolean(true);
        this.mFirstRouteResult = new AbsentValue<>();
        this.firstViewLaunchFinish = new AbsentValue<>();
    }

    public final Chain<? extends Object> getLineUpTask(String str) {
        if (((StopLossService) getAppContext().getService(StopLossService.class)).allowStopLoss()) {
            return ((StopLossService) getAppContext().getService(StopLossService.class)).waitIfNeedShowStopLossPage(str, true, StopLossService.TriggerType.COLD);
        }
        if (!((LineUpService) getAppContext().getService(LineUpService.class)).isAppNeedLineUp()) {
            return Chain.Companion.simple(Boolean.TRUE);
        }
        return ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).loadAppConfig(str).join(new ALambdaS230S1100000_11(str, this, 102));
    }

    public final JSONObject makeAppEnterForegroundData(SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        C0IXP c0ixp = new C0IXP();
        c0ixp.LIZ.put(Scene.SCENE_SERVICE, schemaInfo.getScene());
        c0ixp.LIZ.put("subScene", schemaInfo.getSubScene());
        c0ixp.LIZ.put("shareTicket", schemaInfo.getShareTicket());
        c0ixp.LIZ.put("refererInfo", Nav2Util.getReferer(schemaInfo));
        return new BdpCpApiInvokeParam(c0ixp.LIZ).toJson().toJson();
    }

    public final void sendOnBeforeExit(boolean z) {
        int i;
        String str;
        JsRuntimeService jsRuntimeService = this.mJsc;
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendOnBeforeExit->isBackPress:");
        sb.append(z);
        jsRuntimeService.logInfo(str2, StringBuilderCache.release(sb));
        C0IXU c0ixu = new C0IXU();
        if (z) {
            i = 1002;
        } else {
            i = 1001;
        }
        c0ixu.LIZ.put("from", Integer.valueOf(i));
        if (z) {
            str = "backpress";
        } else {
            str = "tap";
        }
        c0ixu.LIZ.put("fromMsg", str);
        this.mJsc.sendJsonDataToJsCore("onBeforeExitMiniProgram", new BdpCpApiInvokeParam(c0ixu.LIZ).toJson().toJson()).certain(new ALambdaS998S0100000_11(this, 63)).start();
    }

    public final void sendPageAnimationFinish(int i) {
        this.mJsc.logInfo(this.TAG, "sendPageAnimationFinish start");
        C0IXN c0ixn = new C0IXN();
        c0ixn.LIZ.put("pageId", Integer.valueOf(i));
        this.mJsc.sendStringDataToJsCore("onPageAnimationFinish", new BdpCpApiInvokeParam(c0ixn.LIZ).toJson().toString(), Integer.valueOf(i), (Long) null).certain(new ALambdaS998S0100000_11(this, 67)).start();
    }

    public final void sendVConsole(JSONArray logs) {
        Intrinsics.checkNotNullParameter(logs, "logs");
        if (!((SwitchManager) getAppContext().getService(SwitchManager.class)).isVConsoleSwitchOn()) {
            return;
        }
        this.mJsc.logInfo(this.TAG, "sendVConsole start");
        C0IXO c0ixo = new C0IXO();
        c0ixo.LIZ.put("logs", logs);
        this.mJsc.sendJsonDataToJsCore("console", new BdpCpApiInvokeParam(c0ixo.LIZ).toJson().toJson()).certain(new ALambdaS998S0100000_11(this, 68)).start();
    }

    public final JSONObject appLaunchDataAndSaveSync(SchemaInfo schemaInfo) {
        String str;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        String startPage = schemaInfo.getStartPage();
        String str2 = "";
        if (startPage == null) {
            startPage = "";
        }
        AppConfig appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache(startPage);
        if (appConfigCache != null) {
            str = AppConfigParser.LIZJ(appConfigCache, startPage).LIZIZ;
        } else {
            str = startPage;
        }
        String[] pagePathAndQuery = AppConfigParser.getPagePathAndQuery(str);
        String str3 = pagePathAndQuery[0];
        String str4 = pagePathAndQuery[1];
        C0IXR c0ixr = new C0IXR();
        c0ixr.LIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str3);
        c0ixr.LIZ.put("query", str4);
        c0ixr.LIZ.put(Scene.SCENE_SERVICE, schemaInfo.getScene());
        String subScene = schemaInfo.getSubScene();
        if (subScene == null) {
            subScene = "";
        }
        c0ixr.LIZ.put("subScene", subScene);
        String shareTicket = schemaInfo.getShareTicket();
        if (shareTicket == null) {
            shareTicket = "";
        }
        c0ixr.LIZ.put("shareTicket", shareTicket);
        String realtimeGroupId = ((DiversionTool) getAppContext().getService(DiversionTool.class)).getRealtimeGroupId();
        if (realtimeGroupId == null) {
            realtimeGroupId = "";
        }
        c0ixr.LIZ.put("group_id", realtimeGroupId);
        String awemeId = ((DiversionTool) getAppContext().getService(DiversionTool.class)).getAwemeId();
        if (awemeId != null) {
            str2 = awemeId;
        }
        c0ixr.LIZ.put("aweme_uid", str2);
        c0ixr.LIZ.put("refererInfo", Nav2Util.getReferer(schemaInfo));
        c0ixr.LIZ.put("originStartPage", startPage);
        if (getAppContext() instanceof MiniAppContext) {
            c0ixr.LIZ.put("appStartTime", String.valueOf(((PageTimeline) getAppContext().getService(PageTimeline.class)).appStartTime));
        }
        BdpAnalysisAccessFieldFilter bdpAnalysisAccessFieldFilter = BdpAnalysisAccessFieldFilter.INSTANCE;
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        SandboxJsonObject json = new BdpCpApiInvokeParam(c0ixr.LIZ).toJson();
        bdpAnalysisAccessFieldFilter.filterAnalysisAccessField(metaInfo, json);
        JSONObject json2 = json.toJson();
        this.cacheAppLaunchData = json2;
        return json2;
    }

    public final JSONObject routeDataToJson(RouteData routeData) {
        String scene;
        String subScene;
        String shareTicket;
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        String[] pagePathAndQuery = AppConfigParser.getPagePathAndQuery(routeData.pageUrl);
        String str = pagePathAndQuery[0];
        String str2 = pagePathAndQuery[1];
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        BdpAnalysisAccessFieldFilter bdpAnalysisAccessFieldFilter = BdpAnalysisAccessFieldFilter.INSTANCE;
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        C0IXT c0ixt = new C0IXT();
        c0ixt.LIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        c0ixt.LIZ.put("query", str2);
        if (schemeInfo != null) {
            scene = schemeInfo.getScene();
        } else {
            scene = null;
        }
        c0ixt.LIZ.put(Scene.SCENE_SERVICE, scene);
        String str3 = "";
        if (schemeInfo == null || (subScene = schemeInfo.getSubScene()) == null) {
            subScene = "";
        }
        c0ixt.LIZ.put("subScene", subScene);
        if (schemeInfo != null && (shareTicket = schemeInfo.getShareTicket()) != null) {
            str3 = shareTicket;
        }
        c0ixt.LIZ.put("shareTicket", str3);
        c0ixt.LIZ.put("openType", routeData.routeType);
        c0ixt.LIZ.put("webviewId", Integer.valueOf(routeData.renderViewId));
        c0ixt.LIZ.put("routeId", routeData.routeId);
        c0ixt.LIZ.put("renderType", routeData.renderType.getTypeName());
        c0ixt.LIZ.put("eventTs", Long.valueOf(routeData.eventTs));
        c0ixt.LIZ.put("padAdapterMpIdEnable", Boolean.valueOf(padAdapterMpIdEnable()));
        c0ixt.LIZ.put("containerId", routeData.containerId);
        SandboxJsonObject json = new BdpCpApiInvokeParam(c0ixt.LIZ).toJson();
        bdpAnalysisAccessFieldFilter.filterAnalysisAccessField(metaInfo, json);
        return json.toJson();
    }

    public final Chain<Throwable> sendOnAppRoute(RouteData routeData) {
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        JsRuntimeService jsRuntimeService = this.mJsc;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#sendOnAppRoute start renderType:");
        sb.append(routeData.renderType.getTypeName());
        sb.append(" routeType:");
        sb.append(routeData.routeType);
        sb.append(" webId:");
        sb.append(routeData.renderViewId);
        sb.append(" pageUrl=");
        sb.append(routeData.pageUrl);
        jsRuntimeService.logInfo(str, StringBuilderCache.release(sb));
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(this.mSendRouteLock);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendOnAppRoute:");
        sb2.append(routeData.getPath());
        chainCreate.trace(StringBuilderCache.release(sb2));
        Chain chainJoin = chainCreate.asMulti().appendJoin(new ALambdaS587S0200000_11(this, routeData, 222)).appendJoin(new ALambdaS587S0200000_11(this, routeData, 223)).combine(AFLambdaS424S0000000_11.get$arr$(199)).map(new ALambdaS948S0100000_11(this, 555)).join(new ALambdaS948S0100000_11(this, 557)).join(new ALambdaS587S0200000_11(routeData, this, 224)).join(new ALambdaS587S0200000_11(this, routeData, 226)).join(new ALambdaS587S0200000_11(this, routeData, 227));
        chainJoin.unlock(this.mSendRouteLock);
        return chainJoin.certain(new ALambdaS632S0200000_11(routeData, this, 9));
    }

    public final void sendOnAppRouteEventToBullet(RouteData routeData) {
        String scene;
        String subScene;
        String shareTicket;
        String[] pagePathAndQuery = AppConfigParser.getPagePathAndQuery(routeData.pageUrl);
        String str = pagePathAndQuery[0];
        String str2 = pagePathAndQuery[1];
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        BdpAnalysisAccessFieldFilter bdpAnalysisAccessFieldFilter = BdpAnalysisAccessFieldFilter.INSTANCE;
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        C0IXT c0ixt = new C0IXT();
        c0ixt.LIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        c0ixt.LIZ.put("query", str2);
        if (schemeInfo != null) {
            scene = schemeInfo.getScene();
        } else {
            scene = null;
        }
        c0ixt.LIZ.put(Scene.SCENE_SERVICE, scene);
        String str3 = "";
        if (schemeInfo == null || (subScene = schemeInfo.getSubScene()) == null) {
            subScene = "";
        }
        c0ixt.LIZ.put("subScene", subScene);
        if (schemeInfo != null && (shareTicket = schemeInfo.getShareTicket()) != null) {
            str3 = shareTicket;
        }
        c0ixt.LIZ.put("shareTicket", str3);
        c0ixt.LIZ.put("openType", routeData.routeType);
        c0ixt.LIZ.put("webviewId", Integer.valueOf(routeData.renderViewId));
        c0ixt.LIZ.put("routeId", routeData.routeId);
        c0ixt.LIZ.put("renderType", routeData.renderType.getTypeName());
        c0ixt.LIZ.put("eventTs", Long.valueOf(routeData.eventTs));
        SandboxJsonObject json = new BdpCpApiInvokeParam(c0ixt.LIZ).toJson();
        bdpAnalysisAccessFieldFilter.filterAnalysisAccessField(metaInfo, json);
        BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
        if (bdpBulletService != null) {
            bdpBulletService.publishBulletEvent(false, "ma_on_app_route", json.toJson());
        }
    }

    public final Chain<Throwable> sendOnAppRouteForAnniePage(RouteData routeData) {
        long j;
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        ((PageTimeline) getAppContext().getService(PageTimeline.class)).sendAppRoute(routeData);
        String strRouteDataToJsonString = routeDataToJsonString(routeData);
        boolean z = false;
        if (this.mNeedCacheRouteData.get()) {
            synchronized (this.mCachedAppRouteData) {
                if (this.mNeedCacheRouteData.get()) {
                    this.mCachedAppRouteData.add(routeData);
                    JsRuntimeService jsRuntimeService = this.mJsc;
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendOnAppRoute cache routeType: ");
                    sb.append(routeData.routeType);
                    sb.append(" viewId:");
                    sb.append(routeData.renderViewId);
                    sb.append(" pageUrl=");
                    sb.append(routeData.pageUrl);
                    jsRuntimeService.logInfo(str, StringBuilderCache.release(sb));
                    z = true;
                }
            }
        }
        if (Intrinsics.areEqual(routeData.routeType, RouteType.Launch.INSTANCE.name)) {
            this.mFirstRouteResult.setValueIfAbsent(null);
        }
        if (z) {
            return Chain.Companion.create().map(new ALambdaS587S0200000_11(this, routeData, 228));
        }
        JsRuntimeService jsRuntimeService2 = this.mJsc;
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#sendOnAppRoute send renderType:");
        sb2.append(routeData.renderType.getTypeName());
        sb2.append(" routeType:");
        sb2.append(routeData.routeType);
        sb2.append(" viewId:");
        sb2.append(routeData.renderViewId);
        sb2.append(" pageUrl=");
        sb2.append(routeData.pageUrl);
        jsRuntimeService2.logInfo(str2, StringBuilderCache.release(sb2));
        JsRuntimeService jsRuntimeService3 = this.mJsc;
        if (Intrinsics.areEqual(routeData.routeType, "appLaunch")) {
            j = 4;
        } else {
            j = 6;
        }
        return jsRuntimeService3.sendStringDataToJsCore("onAppRoute", strRouteDataToJsonString, (Integer) null, Long.valueOf(j)).map(new ALambdaS587S0200000_11(this, routeData, 229));
    }

    public final void sendAppOnPressBackButton(String type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        JsRuntimeService jsRuntimeService = this.mJsc;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendAppOnPressBackButton->type:");
        sb.append(type);
        sb.append(" modalWebViewId:");
        sb.append(i);
        jsRuntimeService.logInfo(str, StringBuilderCache.release(sb));
        C0IXQ c0ixq = new C0IXQ();
        c0ixq.LIZ.put("type", type);
        c0ixq.LIZ.put("id", String.valueOf(i));
        this.mJsc.sendJsonDataToJsCore("onPressedBackButton", new BdpCpApiInvokeParam(c0ixq.LIZ).toJson().toJson()).certain(new ALambdaS998S0100000_11(this, 60)).start();
    }

    public final void sendGeneralConfig(JSONArray blockList, JSONArray ignoreQueryKeyList) {
        Intrinsics.checkNotNullParameter(blockList, "blockList");
        Intrinsics.checkNotNullParameter(ignoreQueryKeyList, "ignoreQueryKeyList");
        this.mJsc.logInfo(this.TAG, "sendGeneralConfig start");
        C0IXS c0ixs = new C0IXS();
        c0ixs.LIZ.put("blockList", blockList);
        c0ixs.LIZ.put("ignoreQueryKeyList", ignoreQueryKeyList);
        this.mJsc.sendJsonDataToJsCore("onPushGeneralConfig", new BdpCpApiInvokeParam(c0ixs.LIZ).toJson().toJson()).certain(new ALambdaS998S0100000_11(this, 61)).start();
    }

    public final void sendLineUpDataToJsc(String pageUrl, int i, String openType) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(openType, "openType");
        JsRuntimeService jsRuntimeService = this.mJsc;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendLineUpDataToJsc webId:");
        sb.append(i);
        sb.append(" start");
        jsRuntimeService.logInfo(str, StringBuilderCache.release(sb));
        String strMakeJsRuntimeParam = ((LineUpService) getAppContext().getService(LineUpService.class)).makeJsRuntimeParam(pageUrl, i, openType);
        this.mJsc.sendStringDataToJsCore("onPageLineUp", strMakeJsRuntimeParam, Integer.valueOf(i), (Long) null).certain(new ALambdaS46S1101000_11(this, i, strMakeJsRuntimeParam, 1)).start();
    }

    public final void sendOnPageReSize(int i, int i2, final String path, final boolean z, final float f) {
        WindowAdapterActivity windowAdapterActivity;
        Intrinsics.checkNotNullParameter(path, "path");
        if (i != 0 && i2 != 0) {
            Activity currentActivity = getAppContext().getCurrentActivity();
            if (currentActivity instanceof WindowAdapterActivity) {
                windowAdapterActivity = (WindowAdapterActivity) currentActivity;
            } else {
                windowAdapterActivity = null;
            }
            if (windowAdapterActivity != null && windowAdapterActivity.isAutoSizeChangeAdapter()) {
                int i3 = i - 1;
                int i4 = i + 1;
                int screenAvailableWidthByResizeable = windowAdapterActivity.getScreenAvailableWidthByResizeable();
                if (i3 > screenAvailableWidthByResizeable || screenAvailableWidthByResizeable > i4) {
                    JsRuntimeService jsRuntimeService = this.mJsc;
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.TAG);
                    sb.append("#sendPageOnWindowReSize return->width:");
                    sb.append(i);
                    sb.append(" height:");
                    sb.append(i2);
                    sb.append(" interactive = ");
                    sb.append(z);
                    sb.append(" screenRation = ");
                    sb.append(f);
                    sb.append(" path = ");
                    sb.append(path);
                    jsRuntimeService.logInfo(str, StringBuilderCache.release(sb));
                    return;
                }
            }
            this.mJsc.logInfo(this.TAG, "sendPageOnReSize start");
            final int iConvertPxToRx = NativeDimenUtil.convertPxToRx(i);
            final int iConvertPxToRx2 = NativeDimenUtil.convertPxToRx(i2);
            if (DebugUtil.DEBUG) {
                JsRuntimeService jsRuntimeService2 = this.mJsc;
                String str2 = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.TAG);
                sb2.append("#sendPageOnWindowReSize->width:");
                sb2.append(iConvertPxToRx);
                sb2.append(" height:");
                sb2.append(iConvertPxToRx2);
                sb2.append(" interactive = ");
                sb2.append(z);
                sb2.append(" screenRation = ");
                sb2.append(f);
                sb2.append(" path = ");
                sb2.append(path);
                jsRuntimeService2.logInfo(str2, StringBuilderCache.release(sb2));
            }
            BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mpId", getAppContext().getAppInfo().getAppId()).put("timestamp", System.currentTimeMillis()).put("windowWidth", iConvertPxToRx).put("windowHeight", iConvertPxToRx2).put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path).put("interactive", z).put("screenRatio", Float.valueOf(f));
            bdpBulletService.publishBulletEvent(false, "ma_on_page_resize", jSONObject);
            loadStartAppLaunchTask().join(new Function2<Flow, Throwable, Chain<Throwable>>() { // from class: com.tt.miniapp.jsbridge.JscCoreService.sendOnPageReSize.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Chain<Throwable> invoke(Flow flow, Throwable th) throws Throwable {
                    Flow join = flow;
                    Throwable th2 = th;
                    Intrinsics.checkNotNullParameter(join, "$this$join");
                    if (th2 == null) {
                        C0IXW c0ixw = new C0IXW();
                        c0ixw.LIZ.put("windowWidth", Integer.valueOf(iConvertPxToRx));
                        c0ixw.LIZ.put("windowHeight", Integer.valueOf(iConvertPxToRx2));
                        c0ixw.LIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
                        c0ixw.LIZ.put("interactive", Boolean.valueOf(z));
                        c0ixw.LIZ.put("screenRatio", Float.valueOf(f));
                        c0ixw.LIZ.put("orientation", DevicesUtil.getScreenOrientation(this.getAppContext().getCurrentActivity()));
                        JSONObject json = new BdpCpApiInvokeParam(c0ixw.LIZ).toJson().toJson();
                        ((WebViewManager) this.getAppContext().getService(WebViewManager.class)).publish(BdpLargeScreenConfig.INSTANCE.getLargeScreenConfigForeground(), "onPageResize", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json));
                        return this.mJsc.sendJsonDataToJsCore("onPageResize", json);
                    }
                    throw th2;
                }
            }).certain(new ALambdaS998S0100000_11(this, 65)).start();
            return;
        }
        JsRuntimeService jsRuntimeService3 = this.mJsc;
        String str3 = this.TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.TAG);
        sb3.append("#sendPageOnWindowReSize return->width:");
        sb3.append(i);
        sb3.append(" height:");
        sb3.append(i2);
        sb3.append(" interactive = ");
        sb3.append(z);
        sb3.append(" screenRation = ");
        sb3.append(f);
        sb3.append(" path = ");
        sb3.append(path);
        jsRuntimeService3.logInfo(str3, StringBuilderCache.release(sb3));
    }
}
