package com.bytedance.bdp.app.miniapp.anniex;

import X.C0IXP;
import X.C0J41;
import X.C1516520pSR;
import X.C490060J3p;
import X.C490090J3s;
import X.C490110J3u;
import X.C894320Yvz;
import X.InterfaceC490160J3z;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.TabBar;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.lynx.jsbridge.JSModule;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.behavior.LynxContext;
import com.tt.miniapp.jsbridge.DataCacheQueue;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.RouteData;
import com.tt.miniapp.jsbridge.SApiRuntime;
import com.tt.miniapp.navigate2.Nav2Util;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AnnieContainerContextService extends ContextService<BdpAppContext> {
    public static final C0J41 Companion = new Object() { // from class: X.0J41
    };
    public String a;
    public final C490110J3u appRouteDelegate;
    public long b;
    public final boolean c;
    public final Lazy d;
    public final ConcurrentHashMap<String, String> e;
    public final ArrayList<C490060J3p> f;
    public final Object g;
    public final ArrayList<C490090J3s> h;
    public volatile boolean hasBackgroundRuntime;
    public final AbsentValue<Boolean> i;
    public volatile boolean j;
    public String k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f7413m;
    public final Lazy n;
    public boolean o;
    public volatile boolean p;

    public final void onRuntimeReady() {
    }

    public final boolean getEnableSendEnterForeground() {
        return this.p;
    }

    public final long getJsRuntimeCreateTime() {
        return this.b;
    }

    public final String getJsRuntimeFrom() {
        return this.a;
    }

    public final ArrayList<C490090J3s> getMBdpLynxView() {
        return this.h;
    }

    public final boolean getUseMergeRuntime() {
        return this.c;
    }

    public final InterfaceC490160J3z getMBackgroundJSRuntime() {
        return (InterfaceC490160J3z) this.d.getValue();
    }

    public final List<C490060J3p> getRenderViewList() {
        List<C490060J3p> list;
        synchronized (this.g) {
            list = CollectionsKt___CollectionsKt.toList(this.f);
        }
        return list;
    }

    public final SApiRuntime getSApiRuntime() {
        return (SApiRuntime) this.n.getValue();
    }

    public final boolean isLynxMergeRuntime() {
        if (this.hasBackgroundRuntime) {
            return getMBackgroundJSRuntime().isLynxMergeRuntime();
        }
        return this.c;
    }

    public final JSONObject getAppLaunchData() {
        SchemaInfo schemeInfo;
        JscCoreService jscCoreService = (JscCoreService) getAppContext().getService(JscCoreService.class);
        JSONObject cacheAppLaunchData = jscCoreService.getCacheAppLaunchData();
        if (cacheAppLaunchData == null && ((schemeInfo = getAppContext().getAppInfo().getSchemeInfo()) == null || (cacheAppLaunchData = jscCoreService.appLaunchDataAndSaveSync(schemeInfo)) == null)) {
            return null;
        }
        return cacheAppLaunchData.put("isColdBoot", Intrinsics.areEqual(((PageTimeline) getAppContext().getService(PageTimeline.class)).getCurLaunchType(), RouteType.ColdBoot.INSTANCE));
    }

    public final LynxContext getLynxContext() {
        C490060J3p c490060J3pPrevious;
        AnnieXLynxView annieView;
        String currentPageUrl = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPageUrl();
        ArrayList<C490060J3p> arrayList = this.f;
        ListIterator<C490060J3p> listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                c490060J3pPrevious = listIterator.previous();
                if (Intrinsics.areEqual(c490060J3pPrevious.getParams().url, currentPageUrl)) {
                    break;
                }
            } else {
                c490060J3pPrevious = null;
                break;
            }
        }
        C490060J3p c490060J3p = c490060J3pPrevious;
        if ((c490060J3p == null && (c490060J3p = (C490060J3p) CollectionsKt___CollectionsKt.lastOrNull((List) this.f)) == null) || (annieView = c490060J3p.getAnnieView()) == null) {
            return null;
        }
        return annieView.getLynxContext();
    }

    public final void sendAppEnterBackground() {
        JSModule jSModule;
        if (isLynxMergeRuntime()) {
            BdpLogger.i("AnnieContainerContextService", "isLynxMergeRuntime, skip sendAppEnterBackground");
            return;
        }
        this.o = false;
        if (this.f.isEmpty()) {
            return;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        javaOnlyArray.pushString("onAppEnterBackground");
        JavaOnlyMap javaOnlyMapLIZIZ = C1516520pSR.LIZIZ(new JSONObject());
        JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
        javaOnlyArray2.pushMap(javaOnlyMapLIZIZ);
        javaOnlyArray.pushArray(javaOnlyArray2);
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (jSModule = lynxContext.getJSModule("BDLynxAPIModule")) != null) {
            jSModule.fire("emit", javaOnlyArray);
        }
    }

    public final Chain<Throwable> waitForAllLynxViewDestroy() {
        if (this.f.isEmpty() && this.h.isEmpty()) {
            this.i.setValueIfAbsent(Boolean.TRUE);
            BdpLogger.i("AnnieContainerContextService", "all RenderView Destroy");
            return Chain.Companion.simple(null);
        }
        return Chain.Companion.create().waitIfAbsent(this.i, ImSdkSlowDbOpCostLimitSettings.DEFAULT).certain((AnonymousClass1) new Function3<Flow, Boolean, Throwable, Throwable>() { // from class: com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService.waitForAllLynxViewDestroy.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Throwable invoke(Flow flow, Boolean bool, Throwable th) {
                Flow certain = flow;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                return th2;
            }
        });
    }

    public final class BdpAnnieXLynxModelBuilder {
        public String LIZ;
        public TemplateData LIZIZ;
        public final Map<String, Object> LIZJ = new LinkedHashMap();
        public String LIZLLL;

        public final AnnieXLynxModel LIZ() {
            String strTake;
            String str = this.LIZ;
            Intrinsics.checkNotNull(str);
            Uri uri = Uri.parse(str);
            LynxGroup lynxGroup = AnnieContainerContextService.this.getMBackgroundJSRuntime().getOptions().getLynxGroup();
            this.LIZJ.put("isMiniApp", Boolean.TRUE);
            this.LIZJ.put("isMergeRuntime", Integer.valueOf(AnnieContainerContextService.this.getMBackgroundJSRuntime().isLynxMergeRuntime() ? 1 : 0));
            LynxViewBuilderParams lynxViewBuilderParams = new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, lynxGroup, null, 0, 0, 1.0f, false, false, new ALambdaS519S0200000_47(AnnieContainerContextService.this, this, 5), true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, true, null, false, 1.0f);
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createAnnieXLynxModel: id: ");
            sb.append(AnnieContainerContextService.this.getMBackgroundJSRuntime().LIZIZ());
            sb.append(" url: ");
            String str2 = this.LIZ;
            if (str2 != null) {
                strTake = StringsKt___StringsKt.take(str2, 100);
            } else {
                strTake = null;
            }
            sb.append(strTake);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("AnnieContainerContextService", objArr);
            AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("miniapp", this.LIZJ, lynxViewBuilderParams, false);
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            return annieXLynxModelBuilder.build(uri, true, this.LIZIZ, null, "annieXCard");
        }

        public BdpAnnieXLynxModelBuilder() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void LIZIZ(Map map) {
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    this.LIZJ.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    public final void setEnableSendEnterForeground(boolean z) {
        this.p = z;
    }

    public final void setJsRuntimeCreateTime(long j) {
        this.b = j;
    }

    public final void setJsRuntimeFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    public final String findEmbedIdByContainerId(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        return this.e.get(containerId);
    }

    public final void removeContainerId2EmbedId(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        this.e.remove(containerId);
    }

    public final void registerLynxView(C490090J3s bdpLynxView) {
        Intrinsics.checkNotNullParameter(bdpLynxView, "bdpLynxView");
        synchronized (this.g) {
            this.h.add(bdpLynxView);
        }
    }

    public final void registerRenderView(C490060J3p renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        synchronized (this.g) {
            this.f.add(renderView);
        }
    }

    public final void unRegisterLynxView(C490090J3s bdpLynxView) {
        Intrinsics.checkNotNullParameter(bdpLynxView, "bdpLynxView");
        synchronized (this.g) {
            this.h.remove(bdpLynxView);
            if (this.h.isEmpty() && this.f.isEmpty()) {
                this.i.setValueIfAbsent(Boolean.TRUE);
            }
        }
    }

    public final void unregisterRenderView(C490060J3p renderView) {
        boolean zIsEmpty;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        synchronized (this.g) {
            this.f.remove(renderView);
            if (this.f.isEmpty() && this.h.isEmpty()) {
                this.i.setValueIfAbsent(Boolean.TRUE);
            }
            zIsEmpty = this.f.isEmpty();
        }
        if (zIsEmpty) {
            setEnableSend(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0J3u] */
    public AnnieContainerContextService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        appContext.addLifeObserver(new ILifecycleObserver() { // from class: X.0IZc
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAppContext Destroy: ");
                    sb.append(this.a.hasBackgroundRuntime);
                    BdpLogger.i("AnnieContainerContextService", StringBuilderCache.release(sb));
                    if (this.a.hasBackgroundRuntime) {
                        this.a.getMBackgroundJSRuntime().destroy();
                    }
                }
            }
        });
        this.a = "";
        Lazy lazy = BdpAnnieConfig.LIZ;
        String appId = appContext.getAppInfo().getAppId();
        this.c = BdpAnnieConfig.LIZ(appId == null ? "" : appId);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, appContext, 12));
        this.e = new ConcurrentHashMap<>();
        this.f = new ArrayList<>();
        this.g = new Object();
        this.h = new ArrayList<>();
        this.i = new AbsentValue<>();
        this.j = true;
        this.k = "";
        this.l = true;
        this.appRouteDelegate = new DataCacheQueue<String, JSONObject>() { // from class: X.0J3u
            @Override // com.tt.miniapp.jsbridge.DataCacheQueue
            public final boolean sendTask(String str, JSONObject jSONObject) {
                String key = str;
                JSONObject data = jSONObject;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(data, "data");
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendTask ");
                    sb.append(key);
                    sb.append(" : ");
                    sb.append(data);
                    BdpLogger.i("DataCacheQueue", StringBuilderCache.release(sb));
                }
                return this.LIZ.sendMsgToLynxTmaCoreSync(key, data, null);
            }
        };
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 23));
    }

    public final void sendAppLaunchDataOnRoute(C490060J3p c490060J3p) {
        JSONObject appLaunchData = getAppLaunchData();
        if (appLaunchData == null) {
            return;
        }
        if (Intrinsics.areEqual(c490060J3p.getParams().routeId, this.k) && Intrinsics.areEqual(c490060J3p.getParams().routeType, RouteType.ReLaunch.INSTANCE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#sendAppLaunch hot launch to lynx viewID: ");
            sb.append(c490060J3p.getRenderViewId());
            BdpLogger.i("AnnieContainerContextService", StringBuilderCache.release(sb));
            sendMsgToLynxTmaCoreSync("onAppLaunch", appLaunchData, c490060J3p.getAnnieView());
            this.k = "";
        } else if (this.j) {
            BdpLogger.i("AnnieContainerContextService", "#sendAppLaunch data to lynx ");
            sendMsgToLynxTmaCoreSync("onAppLaunch", appLaunchData, c490060J3p.getAnnieView());
        }
        this.j = false;
    }

    public final void sendAppEnvReadyOnRoute(C490060J3p c490060J3p) {
        JSONObject jSONObject;
        TabBar tabBar;
        JSONObject jSONObject2;
        if (this.l) {
            BdpLogger.i("AnnieContainerContextService", "#sendAppEnvReady to lynx");
            JSONObject jSONObject3 = new JSONObject();
            String extJson = getAppContext().getAppInfo().getExtJson();
            if (extJson != null && extJson.length() != 0) {
                try {
                    jSONObject = new JSONObject(extJson);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.ann36", "senappenvrea2orou", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("AnnieContainerContextService", "extJson err:", e);
                    jSONObject = new JSONObject();
                }
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject3.put("extConfig", jSONObject);
            jSONObject3.put("bgRuntime", this.hasBackgroundRuntime);
            AppConfig appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
            if (appConfigCache != null && (tabBar = appConfigCache.getTabBar()) != null && (jSONObject2 = tabBar.LIZ) != null) {
                jSONObject3.put("tabBar", jSONObject2);
            }
            sendMsgToLynxTmaCoreSync("onAppEnvReady", jSONObject3, c490060J3p.getAnnieView());
            this.l = false;
        }
    }

    public final void sendOnAppRouteFromWebView(JSONObject data) {
        boolean zBooleanValue;
        MiniAppMetaInfo miniAppMetaInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        if (isLynxMergeRuntime()) {
            return;
        }
        boolean z = DebugUtil.DEBUG;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendOnAppRouteFromWebView ");
            sb.append(data);
            BdpLogger.i("AnnieContainerContextService", StringBuilderCache.release(sb));
        }
        Boolean bool = this.f7413m;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
            Boolean boolValueOf = null;
            if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null) {
                boolValueOf = Boolean.valueOf(!miniAppMetaInfo.LJII().isEmpty());
            }
            this.f7413m = boolValueOf;
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mHasAnniePage: ");
                sb2.append(this.f7413m);
                BdpLogger.i("AnnieContainerContextService", StringBuilderCache.release(sb2));
            }
            Boolean bool2 = this.f7413m;
            if (bool2 != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                return;
            }
        }
        if (zBooleanValue) {
            sendOrCacheData("onAppRoute", data);
        }
    }

    public final AnnieXLynxModel createAnnieXLynxModel(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Lazy lazy = BdpAnnieConfig.LIZ;
        if (!((Boolean) BdpAnnieConfig.LJII.getValue()).booleanValue() && !isLynxMergeRuntime()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("isMiniApp", Boolean.TRUE);
            linkedHashMap.put("isMergeRuntime", Integer.valueOf(getMBackgroundJSRuntime().isLynxMergeRuntime() ? 1 : 0));
            Uri uri = Uri.parse(url);
            boolean booleanQueryParameter = uri.getBooleanQueryParameter("enable_canvas", false);
            String appId = getAppContext().getAppInfo().getAppId();
            Intrinsics.checkNotNull(appId);
            LynxGroup.LynxGroupBuilder lynxGroupBuilder = new LynxGroup.LynxGroupBuilder();
            lynxGroupBuilder.setGroupName(appId);
            lynxGroupBuilder.setID(getMBackgroundJSRuntime().LIZIZ());
            lynxGroupBuilder.setEnableCanvas(booleanQueryParameter);
            LynxViewBuilderParams lynxViewBuilderParams = new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, lynxGroupBuilder.build(), null, 0, 0, 1.0f, false, false, new ALambdaS931S0100000_47(this, 33), true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, true, null, false, 1.0f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createAnnieXLynxModel: id: ");
            sb.append(getMBackgroundJSRuntime().LIZIZ());
            sb.append("  url: ");
            sb.append(StringsKt___StringsKt.take(url, 300));
            BdpLogger.i("AnnieContainerContextService", StringBuilderCache.release(sb));
            return new AnnieXLynxModelBuilder("miniapp", linkedHashMap, lynxViewBuilderParams, false).build(uri, true, null, null, "annieXCard");
        }
        BdpAnnieXLynxModelBuilder bdpAnnieXLynxModelBuilder = new BdpAnnieXLynxModelBuilder();
        bdpAnnieXLynxModelBuilder.LIZ = url;
        return bdpAnnieXLynxModelBuilder.LIZ();
    }

    public final void addContainerId2EmbedId(String containerId, String embedId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        this.e.put(containerId, embedId);
    }

    public final C490090J3s createAnnieLynxView(AnnieXLynxModel model, C894320Yvz annieXLifeCycle) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(annieXLifeCycle, "annieXLifeCycle");
        return new C490090J3s(getAppContext(), model, annieXLifeCycle);
    }

    public final void sendOnAppRoute(C490060J3p renderView, RouteData routeData) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        JSONObject jSONObjectRouteDataToJson = ((JscCoreService) getAppContext().getService(JscCoreService.class)).routeDataToJson(routeData);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.nonCancel();
        builder.onOWN();
        builder.priority(BdpTask.Priority.V_HIGH);
        chainCreate.postOnTask(builder);
        chainCreate.waitIfAbsent(renderView.getMRuntimeReady()).map(new ALambdaS331S0300000_11(this, renderView, jSONObjectRouteDataToJson, 2)).start();
    }

    public final void onAppHotLaunch(boolean z, String routeID) {
        C490060J3p c490060J3pPrevious;
        Intrinsics.checkNotNullParameter(routeID, "routeID");
        if (isLynxMergeRuntime()) {
            if (DebugUtil.DEBUG) {
                BdpLogger.i("AnnieContainerContextService", " isLynxMergeRuntime, skip hot launch data");
                return;
            }
            return;
        }
        if (z) {
            this.k = routeID;
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hotLaunchRouteID: ");
                sb.append(this.k);
                BdpLogger.i("AnnieContainerContextService", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        AppbrandViewWindowRoot viewWindowRoot = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot();
        if (viewWindowRoot.getCurrentRenderType() != RenderType.ANNIE) {
            return;
        }
        ArrayList<C490060J3p> arrayList = this.f;
        ListIterator<C490060J3p> listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                c490060J3pPrevious = listIterator.previous();
                if (Intrinsics.areEqual(c490060J3pPrevious.getParams().url, viewWindowRoot.getCurrentPageUrl())) {
                    break;
                }
            } else {
                c490060J3pPrevious = null;
                break;
            }
        }
        C490060J3p c490060J3p = c490060J3pPrevious;
        JSONObject appLaunchData = getAppLaunchData();
        if (c490060J3p != null && appLaunchData != null) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnCPU();
            chainCreate.waitIfAbsent(c490060J3p.getMRuntimeReady()).map(new ALambdaS331S0300000_11(c490060J3p, this, appLaunchData, 1)).start();
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can not find current renderView for: ");
            sb2.append(viewWindowRoot.getCurrentPageUrl());
            BdpLogger.e("AnnieContainerContextService", StringBuilderCache.release(sb2));
        }
    }

    public final void sendAppEnterForeground(SchemaInfo schemaInfo, boolean z) {
        boolean z2 = DebugUtil.DEBUG;
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start sendAppEnterForeground: ");
            sb.append(this.o);
            sb.append(' ');
            sb.append(z);
            BdpLogger.i("AnnieContainerContextService", StringBuilderCache.release(sb));
        }
        if (isLynxMergeRuntime()) {
            BdpLogger.i("AnnieContainerContextService", "isLynxMergeRuntime, skip sendAppEnterForeground");
            return;
        }
        if (this.o && !z) {
            return;
        }
        this.o = true;
        if (!this.p || this.f.isEmpty() || schemaInfo == null) {
            return;
        }
        C0IXP c0ixp = new C0IXP();
        c0ixp.LIZ.put(Scene.SCENE_SERVICE, schemaInfo.getScene());
        c0ixp.LIZ.put("subScene", schemaInfo.getSubScene());
        c0ixp.LIZ.put("shareTicket", schemaInfo.getShareTicket());
        c0ixp.LIZ.put("refererInfo", Nav2Util.getReferer(schemaInfo));
        boolean zSendMsgToLynxTmaCoreSync = sendMsgToLynxTmaCoreSync("onAppEnterForeground", new BdpCpApiInvokeParam(c0ixp.LIZ).toJson().toJson(), null);
        if (z2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendAppEnterForeground: suc: ");
            sb2.append(zSendMsgToLynxTmaCoreSync);
            BdpLogger.i("AnnieContainerContextService", StringBuilderCache.release(sb2));
        }
    }

    public final void sendMsgToLynxTmaCore(String event, JSONObject data, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        Chain<N> map = chainCreate.map(new ALambdaS109S1300000_11(event, data, annieXLynxView, this, 0));
        final ALambdaS230S1100000_11 aLambdaS230S1100000_11 = new ALambdaS230S1100000_11(this, event, 3);
        map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hnz
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS230S1100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:4:0x000a, B:12:0x001b, B:14:0x0038, B:15:0x0054, B:17:0x005c, B:18:0x0061, B:6:0x0010), top: B:23:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean sendMsgToLynxTmaCoreSync(java.lang.String r9, org.json.JSONObject r10, com.bytedance.android.anniex.ui.AnnieXLynxView r11) {
        /*
            r8 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r5 = "AnnieContainerContextService"
            r7 = 0
            if (r11 == 0) goto L10
            com.lynx.tasm.behavior.LynxContext r6 = r11.getLynxContext()     // Catch: java.lang.Throwable -> L79
            if (r6 != 0) goto L17
        L10:
            com.lynx.tasm.behavior.LynxContext r6 = r8.getLynxContext()     // Catch: java.lang.Throwable -> L79
            if (r6 != 0) goto L17
            return r7
        L17:
            r3 = 1
            if (r10 != 0) goto L1b
            return r3
        L1b:
            com.lynx.react.bridge.JavaOnlyArray r4 = new com.lynx.react.bridge.JavaOnlyArray     // Catch: java.lang.Throwable -> L79
            r4.<init>()     // Catch: java.lang.Throwable -> L79
            r4.pushString(r9)     // Catch: java.lang.Throwable -> L79
            com.lynx.react.bridge.JavaOnlyMap r1 = X.C1516520pSR.LIZIZ(r10)     // Catch: java.lang.Throwable -> L79
            com.lynx.react.bridge.JavaOnlyArray r0 = new com.lynx.react.bridge.JavaOnlyArray     // Catch: java.lang.Throwable -> L79
            r0.<init>()     // Catch: java.lang.Throwable -> L79
            r0.pushMap(r1)     // Catch: java.lang.Throwable -> L79
            r4.pushArray(r0)     // Catch: java.lang.Throwable -> L79
            boolean r0 = r8.isLynxMergeRuntime()     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L54
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L79
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L79
            java.lang.String r0 = "sendMsgToLynxTmaCore send "
            r1.append(r0)     // Catch: java.lang.Throwable -> L79
            r1.append(r9)     // Catch: java.lang.Throwable -> L79
            java.lang.String r0 = " is invalid"
            r1.append(r0)     // Catch: java.lang.Throwable -> L79
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L79
            r2[r7] = r0     // Catch: java.lang.Throwable -> L79
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r2)     // Catch: java.lang.Throwable -> L79
        L54:
            java.lang.String r0 = "BDLynxAPIModule"
            com.lynx.jsbridge.JSModule r1 = r6.getJSModule(r0)     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L61
            java.lang.String r0 = "emit"
            r1.fire(r0, r4)     // Catch: java.lang.Throwable -> L79
        L61:
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L79
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L79
            java.lang.String r0 = "#sendMsgToLynxTmaCoreSync finish "
            r1.append(r0)     // Catch: java.lang.Throwable -> L79
            r1.append(r9)     // Catch: java.lang.Throwable -> L79
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L79
            r2[r7] = r0     // Catch: java.lang.Throwable -> L79
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r5, r2)     // Catch: java.lang.Throwable -> L79
            return r3
        L79:
            r4 = move-exception
            java.lang.String r3 = "c.b.bd.ap.m.ann1.ann36"
            java.lang.String r2 = "senmstlytmcorsy"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r8.getAppContext()
            com.bytedance.bdp.appbase.base.log.BdpAppContextLogger r2 = r0.getLog()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sendMsgToLynxTmaCore event="
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r5, r0, r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService.sendMsgToLynxTmaCoreSync(java.lang.String, org.json.JSONObject, com.bytedance.android.anniex.ui.AnnieXLynxView):boolean");
    }
}
