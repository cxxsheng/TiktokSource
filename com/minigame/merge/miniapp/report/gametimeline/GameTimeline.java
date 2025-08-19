package com.minigame.merge.miniapp.report.gametimeline;

import X.C0IZ5;
import X.C0IZ6;
import X.C0IZ8;
import X.C0IZB;
import X.C0IZC;
import X.C0IZD;
import X.C0IZE;
import X.C0IZH;
import X.C0IZJ;
import X.C0IZL;
import X.C0IZM;
import X.C472450IXw;
import X.C472780IZd;
import X.C473820IbJ;
import X.C482310Ip0;
import Y.ARunnableS347S0100000_11;
import android.app.Application;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReasonEntity;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameInitMgr;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleBizPair;
import com.miniapp.net.WifiObject;
import com.minigame.merge.miniapp.jsbridge.MiniGameJsRuntimeService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.usability.UsabilityReportService;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import com.tt.miniapp.process.manager.base.ProcessCreateInfo;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS0S2300100_11;
import kotlin.jvm.internal.ALambdaS10S0200200_11;
import kotlin.jvm.internal.ALambdaS131S0400000_11;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS15S1200100_11;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS1S1400100_11;
import kotlin.jvm.internal.ALambdaS1S2400100_11;
import kotlin.jvm.internal.ALambdaS2S2200100_11;
import kotlin.jvm.internal.ALambdaS31S0300100_11;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.ALambdaS4S1600000_11;
import kotlin.jvm.internal.ALambdaS56S0200100_11;
import kotlin.jvm.internal.ALambdaS73S0100100_11;
import kotlin.jvm.internal.ALambdaS81S1300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS9S1300100_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GameTimeline extends ContextService<BdpAppContext> {
    public static Integer h;
    public boolean a;
    public long appFpTime;
    public long appStartTime;
    public long appTtiTime;
    public C0IZ8 b;
    public Long c;
    public final BdpTask d;
    public boolean devTTIReady;
    public Long e;
    public Long f;
    public long gameJsReadyTime;
    public boolean isColdBoot;
    public boolean isHotLaunch;
    public String mColdLaunchRouteId;
    public String mCurRouteId;
    public C472450IXw mEngineInteractiveData;
    public C0IZ5 mFeInteractiveData;
    public LinkedHashMap<String, C0IZ6> mSceneEventDataMap;
    public JSONArray mStutterInfo;
    public static final C0IZM Companion = new Object() { // from class: X.0IZM
    };
    public static final ConcurrentHashMap<String, RouteIdData> mPointsMap = new ConcurrentHashMap<>();
    public static final AtomicInteger g = new AtomicInteger(0);

    public final String getCurRouteId() {
        return this.mCurRouteId;
    }

    public final boolean isDevTTIReady() {
        return this.devTTIReady;
    }

    public final void metaLoadBegin() {
        metaLoadBegin(this.mColdLaunchRouteId);
    }

    public final void pkgLoadBeginForUnity() {
        pkgLoadBegin(this.mColdLaunchRouteId);
    }

    public final boolean isPerformanceTest() {
        return ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).isPerformanceTest();
    }

    public final void forceTeaFlush() {
        Integer num = h;
        if (num != null) {
            BdpPool.cancelTask(num.intValue());
        }
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.priority(2);
        builderNewBuilder.delayedMillis(2000L);
        builderNewBuilder.runnable(new ALambdaS842S0100000_11(this, 452));
        h = Integer.valueOf(builderNewBuilder.start());
    }

    public final JSONObject getNetworkQuality() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BdpBpeaDeviceInfoService bdpBpeaDeviceInfoService = (BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        jSONObject.put("connect_type_name", bdpBpeaDeviceInfoService.getNewNetType(application, "bpea-minigame_timeline_getNetworkType"));
        jSONObject.put("wifi_strength", new WifiObject(BdpBaseApp.getApplication()).getSignalStrength());
        return jSONObject;
    }

    public final void LJIIJJI() {
        RouteIdData routeIdData;
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#reportTopSceneEvent (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        synchronized (routeIdData) {
            if (routeIdData.LJIILL) {
                return;
            }
            routeIdData.LJIILL = true;
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#reportTopSceneEvent routeId=");
            sb2.append(str);
            log2.i("GameTimeline", StringBuilderCache.release(sb2));
            long jCurrentTimeMillis = System.currentTimeMillis();
            BdpTask.Builder builderNewBuilder = this.d.newBuilder();
            builderNewBuilder.runnable(new ALambdaS15S1200100_11(jCurrentTimeMillis, this, routeIdData, str, 3));
            builderNewBuilder.start();
        }
    }

    public final void bulletContainerShow() {
        RouteIdData routeIdData;
        String str = this.mCurRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#bulletContainerShow (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#bulletContainerShow routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS73S0100100_11(jCurrentTimeMillis, routeIdData, 2));
        builderNewBuilder.start();
    }

    public final void metaReady() {
        RouteIdData routeIdData;
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#metaReady (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#metaReady routeId=");
        sb2.append(str);
        sb2.append(" duration=");
        sb2.append(jCurrentTimeMillis - this.appStartTime);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS73S0100100_11(jCurrentTimeMillis, routeIdData, 6));
        builderNewBuilder.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, com.minigame.merge.miniapp.jsbridge.TMGRuntime] */
    public final void reportLastedDrawCall() {
        if (((Boolean) TimelineReportConfig.LIZ.getValue()).booleanValue()) {
            return;
        }
        JsRuntimeService jsRuntimeService = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (jsRuntimeService instanceof MiniGameJsRuntimeService) {
            ?? jsRuntime = ((MiniGameJsRuntimeService) jsRuntimeService).getJsRuntime();
            objectRef.element = jsRuntime;
            if (jsRuntime == 0) {
                return;
            }
        }
        JsRuntime jsRuntime2 = (JsRuntime) objectRef.element;
        if (jsRuntime2 != null) {
            jsRuntime2.postOnJsc("getLastDrawCallData", new ALambdaS484S0200000_11(this, (GameTimeline) objectRef, (Ref.ObjectRef<TMGRuntime>) 14));
        }
    }

    public final void firstExit() {
        RouteIdData routeIdData;
        ExitReasonEntity exitReason = ((ExitReasonService) getAppContext().getService(ExitReasonService.class)).getExitReason();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(exitReason.getExitReason().getValue());
        sb.append(": ");
        sb.append(exitReason.getSubExitReason());
        String strRelease = StringBuilderCache.release(sb);
        firstExit(strRelease, System.currentTimeMillis(), this.mCurRouteId);
        String str = this.mCurRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#gameClose (failed: no routeId exist) routeId=");
            sb2.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb2));
        } else {
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("#gameClose routeId=");
            sb3.append(str);
            log2.i("GameTimeline", StringBuilderCache.release(sb3));
            long jCurrentTimeMillis = System.currentTimeMillis();
            BdpTask.Builder builderNewBuilder = this.d.newBuilder();
            builderNewBuilder.runnable(new ALambdaS2S2200100_11(jCurrentTimeMillis, this, strRelease, routeIdData, str, 4));
            builderNewBuilder.start();
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.delayed(3L, TimeUnit.SECONDS);
            builder.runnable(new ALambdaS842S0100000_11(this, 453));
            builder.start();
        }
        LJIIJJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void naInteractiveReady() {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.report.gametimeline.GameTimeline.naInteractiveReady():void");
    }

    public final void gameJsReady(long j) {
        gameJsReady(j, 0L);
    }

    public final void metaLoadEnd(MiniAppMetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        metaLoadEnd(this.mColdLaunchRouteId, metaInfo);
    }

    public final void flushEvent(String str) {
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.priority(1);
        builderNewBuilder.delayedMillis(100L);
        builderNewBuilder.runnable(new ALambdaS187S1100000_11(this, str, 11));
        builderNewBuilder.start();
    }

    public final void markEnterForeground(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData != null && !routeIdData.LJIIJJI) {
            routeIdData.LJIIJJI = true;
            routeIdData.LJIIL = System.currentTimeMillis();
        }
    }

    public final void LJIIJ(RouteIdData routeIdData) {
        synchronized (routeIdData) {
            if (routeIdData.LJIILLIIL) {
                return;
            }
            String str = routeIdData.LIZ;
            ExitReasonEntity exitReason = ((ExitReasonService) getAppContext().getService(ExitReasonService.class)).getExitReason();
            firstExit(exitReason.getExitReason().getValue(), System.currentTimeMillis(), str);
            LJIIJJI();
        }
    }

    public final long getMainPkgSize(PkgReader pkgReader) throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!pkgReader.getPkgFile().exists() && this.appFpTime <= 0 && System.currentTimeMillis() - jCurrentTimeMillis <= 60000) {
            Thread.sleep(50L);
        }
        if (pkgReader.getPkgFile().exists()) {
            return pkgReader.getPkgFile().length();
        }
        return -1L;
    }

    public final void markEnterBackground(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            return;
        }
        routeIdData.LJIILIIL = true;
        if (routeIdData.LJIIJJI) {
            routeIdData.LJIIJJI = false;
            routeIdData.LJIIL = System.currentTimeMillis();
        }
        LJIIJ(routeIdData);
    }

    public final boolean onTTIReady(JSONArray jSONArray) {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(JSONArrayProtectorUtils.getJSONObject(jSONArray, i).optString("name"), "jsc_interactive_ready_developer")) {
                this.appTtiTime = System.currentTimeMillis();
                this.devTTIReady = true;
                return true;
            }
        }
        return false;
    }

    public final void recordJscDurationWhenGameJsReady(long j) throws JSONException {
        boolean z;
        synchronized (this) {
            if (this.e != null) {
                return;
            }
            this.e = Long.valueOf(j);
            Long l = this.f;
            if (l != null) {
                l.longValue();
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Long l2 = this.e;
                Intrinsics.checkNotNull(l2);
                long jLongValue = l2.longValue();
                Long l3 = this.f;
                Intrinsics.checkNotNull(l3);
                gameJsReady(jLongValue, l3.longValue());
            }
        }
    }

    public final void recordNativeDurationWhenGameJsReady(long j) throws JSONException {
        boolean z;
        synchronized (this) {
            if (this.f != null) {
                return;
            }
            this.f = Long.valueOf(j);
            Long l = this.e;
            if (l != null) {
                l.longValue();
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Long l2 = this.e;
                Intrinsics.checkNotNull(l2);
                long jLongValue = l2.longValue();
                Long l3 = this.f;
                Intrinsics.checkNotNull(l3);
                gameJsReady(jLongValue, l3.longValue());
            }
        }
    }

    public final void sendGamePerformanceToIDE(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        String str = this.mCurRouteId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendGamePerformanceToIDE data=");
        sb.append(jsonObject);
        BdpLogger.d("GameTimeline", StringBuilderCache.release(sb));
        ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).sendPerformanceData(str, "na_game_performance", System.currentTimeMillis(), jsonObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameTimeline(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mColdLaunchRouteId = "";
        this.mCurRouteId = "";
        this.mStutterInfo = new JSONArray();
        this.mSceneEventDataMap = new LinkedHashMap<>();
        appContext.addLifeObserver(new ILifecycleObserver() { // from class: X.0IZ7
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_RESUME) {
                    GameTimeline gameTimeline = this.a;
                    gameTimeline.markEnterForeground(gameTimeline.mCurRouteId);
                } else {
                    if (event != Lifecycle.Event.ON_STOP) {
                        return;
                    }
                    GameTimeline gameTimeline2 = this.a;
                    gameTimeline2.markEnterBackground(gameTimeline2.mCurRouteId);
                }
            }
        });
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(BdpTask.Companion.produceGroup(1));
        builder.nonCancel();
        builder.runnable(AFLambdaS307S0000000_11.get$arr$(363));
        this.d = builder.build();
    }

    public final void LIZIZ(JSONObject jSONObject) {
        RouteIdData routeIdData;
        if (jSONObject == null) {
            return;
        }
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#feApiInvoke (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#feApiInvoke routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS9S1300100_11(jCurrentTimeMillis, jSONObject, routeIdData, this, str, 1));
        builderNewBuilder.start();
    }

    public final void LIZJ(JSONObject jSONObject) {
        RouteIdData routeIdData;
        if (jSONObject == null) {
            return;
        }
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#feAudioLoad (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#feAudioLoad routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS9S1300100_11(jCurrentTimeMillis, jSONObject, routeIdData, this, str, 2));
        builderNewBuilder.start();
    }

    public final void LIZLLL(JSONObject jSONObject) {
        RouteIdData routeIdData;
        if (jSONObject == null) {
            return;
        }
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#feCanvasDraw (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#feCanvasDraw routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS9S1300100_11(jCurrentTimeMillis, jSONObject, routeIdData, this, str, 3));
        builderNewBuilder.start();
    }

    public final void LJ(JSONObject jSONObject) {
        RouteIdData routeIdData;
        if (jSONObject == null) {
            return;
        }
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#feImageLoad (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#feImageLoad routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS9S1300100_11(jCurrentTimeMillis, jSONObject, routeIdData, this, str, 4));
        builderNewBuilder.start();
    }

    public final void LJFF(JSONObject jSONObject) {
        RouteIdData routeIdData;
        if (jSONObject == null) {
            return;
        }
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#feVideoLoad (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#feVideoLoad routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS9S1300100_11(jCurrentTimeMillis, jSONObject, routeIdData, this, str, 6));
        builderNewBuilder.start();
    }

    public final void LJI(C0IZ6 c0iz6) {
        RouteIdData routeIdData;
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#FirstSceneEvent (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        synchronized (routeIdData) {
            if (routeIdData.LJIILJJIL) {
                return;
            }
            routeIdData.LJIILJJIL = true;
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#FirstSceneEvent routeId=");
            sb2.append(str);
            log2.i("GameTimeline", StringBuilderCache.release(sb2));
            long jCurrentTimeMillis = System.currentTimeMillis();
            BdpTask.Builder builderNewBuilder = this.d.newBuilder();
            builderNewBuilder.runnable(new ALambdaS9S1300100_11(jCurrentTimeMillis, c0iz6, routeIdData, this, str, 8));
            builderNewBuilder.start();
        }
    }

    public final void LJII(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#fpTimeoutFlush (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#fpTimeoutFlush routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(routeIdData.LIZJ);
        Lazy lazy = TimelineReportConfig.LIZ;
        builder.delayed(((Number) TimelineReportConfig.LIZLLL.getValue()).longValue(), TimeUnit.SECONDS);
        builder.runnable(new ALambdaS187S1100000_11(this, str, 12));
        builder.start();
    }

    public final void LJIIIIZZ(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#gameJsReadyTimeoutFlush (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#gameJsReadyTimeoutFlush routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(routeIdData.LIZIZ);
        builder.delayed(60L, TimeUnit.SECONDS);
        builder.runnable(new ALambdaS187S1100000_11(this, str, 13));
        builder.start();
    }

    public final void LJIILJJIL(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#ttiTimeoutFlush (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#ttiTimeoutFlush routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(routeIdData.LIZLLL);
        Lazy lazy = TimelineReportConfig.LIZ;
        builder.delayed(((Number) TimelineReportConfig.LJ.getValue()).longValue(), TimeUnit.SECONDS);
        builder.runnable(new ALambdaS842S0100000_11(this, 456));
        builder.start();
    }

    public final void bulletContainerResult(JSONObject jSONObject) {
        String curRouteId;
        RouteIdData routeIdData;
        if (jSONObject == null || (curRouteId = jSONObject.optString("route_id", getCurRouteId())) == null) {
            curRouteId = getCurRouteId();
        }
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(curRouteId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#bulletContainerResult (failed: no routeId exist) routeId=");
            sb.append(curRouteId);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#bulletContainerResult routeId=");
        sb2.append(curRouteId);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS56S0200100_11(jCurrentTimeMillis, jSONObject, routeIdData, 0));
        builderNewBuilder.start();
    }

    public final void containerCreateBegin(String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#containerCreateBegin (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#containerCreateBegin routeId=");
        sb2.append(routeId);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS73S0100100_11(jCurrentTimeMillis, routeIdData, 3));
        builderNewBuilder.start();
    }

    public final void containerCreateEnd(String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#containerCreateEnd (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#containerCreateEnd routeId=");
        sb2.append(routeId);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS73S0100100_11(jCurrentTimeMillis, routeIdData, 4));
        builderNewBuilder.start();
    }

    public final void diagnosePointEvent(JSONObject point) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(point, "point");
        String str = this.mCurRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#diagnoseEvent (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#diagnosePointEvent routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS81S1300000_11(routeIdData, point, this, str, 2));
        builderNewBuilder.start();
    }

    public final void feRouteEvent(JSONArray points) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(points, "points");
        String str = this.mCurRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#feRouteEvent (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#feRouteEvent routeId=");
        sb2.append(str);
        sb2.append(", points=");
        sb2.append(points);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS81S1300000_11(points, routeIdData, this, str, 3));
        builderNewBuilder.start();
    }

    public final void feedbackEvent(JSONObject data) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = this.mCurRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#feedbackEvent routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS9S1300100_11(jCurrentTimeMillis, data, routeIdData, this, str, 7));
        builderNewBuilder.start();
    }

    public final void metaLoadBegin(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#metaLoadBegin (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#metaLoadBegin routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS73S0100100_11(jCurrentTimeMillis, routeIdData, 5));
        builderNewBuilder.start();
    }

    public final void pkgLoadBegin(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pkgLoadBegin (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#pkgLoadBegin routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS15S1200100_11(jCurrentTimeMillis, routeIdData, this, str, 2));
        builderNewBuilder.start();
    }

    public final void onFeFirstPaintData(C0IZ8 c0iz8) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        RouteIdData routeIdData;
        if (c0iz8 == null) {
            return;
        }
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onFeFirstPaint ");
        sb.append(c0iz8);
        log.i("GameTimeline", StringBuilderCache.release(sb));
        if (this.b != null) {
            return;
        }
        this.b = c0iz8;
        JSONObject jSONObject5 = c0iz8.LIZ;
        if (jSONObject5 != null) {
            String str = this.mColdLaunchRouteId;
            ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
            synchronized (concurrentHashMap) {
                routeIdData = concurrentHashMap.get(str);
            }
            if (routeIdData == null) {
                BdpAppContextLogger log2 = getAppContext().getLog();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#feJsLoad (failed: no routeId exist) routeId=");
                sb2.append(str);
                log2.i("GameTimeline", StringBuilderCache.release(sb2));
            } else {
                BdpAppContextLogger log3 = getAppContext().getLog();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("#feJsLoad routeId=");
                sb3.append(str);
                log3.i("GameTimeline", StringBuilderCache.release(sb3));
                long jCurrentTimeMillis = System.currentTimeMillis();
                BdpTask.Builder builderNewBuilder = this.d.newBuilder();
                builderNewBuilder.runnable(new ALambdaS9S1300100_11(jCurrentTimeMillis, jSONObject5, routeIdData, this, str, 5));
                builderNewBuilder.start();
            }
        }
        C0IZ8 c0iz82 = this.b;
        JSONObject jSONObject6 = null;
        if (c0iz82 != null) {
            jSONObject = c0iz82.LIZIZ;
        } else {
            jSONObject = null;
        }
        LIZIZ(jSONObject);
        C0IZ8 c0iz83 = this.b;
        if (c0iz83 != null) {
            jSONObject2 = c0iz83.LIZJ;
        } else {
            jSONObject2 = null;
        }
        LIZLLL(jSONObject2);
        C0IZ8 c0iz84 = this.b;
        if (c0iz84 != null) {
            jSONObject3 = c0iz84.LIZLLL;
        } else {
            jSONObject3 = null;
        }
        LJ(jSONObject3);
        C0IZ8 c0iz85 = this.b;
        if (c0iz85 != null) {
            jSONObject4 = c0iz85.LJ;
        } else {
            jSONObject4 = null;
        }
        LJFF(jSONObject4);
        C0IZ8 c0iz86 = this.b;
        if (c0iz86 != null) {
            jSONObject6 = c0iz86.LJFF;
        }
        LIZJ(jSONObject6);
    }

    public final void onFeInteractive(C0IZ5 c0iz5) {
        RouteIdData routeIdData;
        long j;
        long j2;
        GroupConfig groupConfig;
        if (c0iz5 == null) {
            return;
        }
        if (getAppContext().getAppInfo().isSCGame() && getAppContext().getAppInfo().getMetaInfo() != null) {
            getAppContext().getLog().i("GameTimeline", "#onFeInteractive return for native game");
            return;
        }
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onFeInteractive ");
        sb.append(c0iz5);
        log.i("GameTimeline", StringBuilderCache.release(sb));
        if (this.mFeInteractiveData != null) {
            return;
        }
        this.mFeInteractiveData = c0iz5;
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#jscInteractiveReady (failed: no routeId exist) routeId=");
            sb2.append(str);
            log2.i("GameTimeline", StringBuilderCache.release(sb2));
        } else if (this.mFeInteractiveData != null) {
            BdpAppContextLogger log3 = getAppContext().getLog();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("#jscInteractiveReady routeId=");
            sb3.append(str);
            log3.i("GameTimeline", StringBuilderCache.release(sb3));
            C0IZ5 c0iz52 = this.mFeInteractiveData;
            if (c0iz52 != null) {
                j = c0iz52.LJFF;
                j2 = c0iz52.LJ;
            } else {
                j = 0;
                j2 = 0;
            }
            if (j <= 0) {
                j = j2;
            }
            BdpTask.Builder builderNewBuilder = this.d.newBuilder();
            builderNewBuilder.runnable(new ALambdaS15S1200100_11(j, this, routeIdData, str, 1));
            builderNewBuilder.start();
        }
        if (this.mEngineInteractiveData != null) {
            naInteractiveReady();
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        C0IZ5 c0iz53 = this.mFeInteractiveData;
        if (c0iz53 != null) {
            groupConfig = c0iz53.LIZ;
        } else {
            groupConfig = null;
        }
        builder.group(groupConfig);
        builder.delayed(2000L, TimeUnit.MILLISECONDS);
        builder.runnable(new ALambdaS842S0100000_11(this, 455));
        builder.start();
    }

    public final void performanceMonitor(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#performanceMonitor eventObject=");
        sb.append(jSONObject);
        log.i("GameTimeline", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject2 = new JSONObject();
        try {
            double dOptDouble = jSONObject.optDouble("avg_game_fps", 0.0d);
            if (dOptDouble > 0.0d) {
                jSONObject2.put("avg_game_fps", dOptDouble);
            }
            if (isPerformanceTest()) {
                double dOptDouble2 = jSONObject.optDouble("avg_fps", 0.0d);
                if (dOptDouble2 > 0.0d) {
                    jSONObject2.put("avg_game_fps", dOptDouble2);
                }
            }
            int iOptInt = jSONObject.optInt("avg_game_jank", 0);
            double dOptDouble3 = jSONObject.optDouble("game_stutter", 0.0d);
            if (dOptDouble3 > 0.0d) {
                jSONObject2.put("game_stutter", dOptDouble3);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("rate", dOptDouble3);
                jSONObject3.put("count", iOptInt);
                jSONObject3.put("time", System.currentTimeMillis());
                if (this.mStutterInfo.length() > 20) {
                    this.mStutterInfo.remove(0);
                }
                this.mStutterInfo.put(jSONObject3);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.gam53.gam54", "permo", "org/json/JSONException", ProfileManager.VERSION);
        }
        ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).sendPerformanceData(this.mCurRouteId, "na_game_performance", jCurrentTimeMillis, jSONObject2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void pkgLoadEndEventForUnity(Map<String, ? extends Object> result) {
        Boolean bool;
        boolean zBooleanValue;
        int iIntValue;
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(result, "result");
        UnityPackagePointExtraParams[] unityPackagePointExtraParamsArrValues = UnityPackagePointExtraParams.values();
        ArrayList arrayList = new ArrayList(unityPackagePointExtraParamsArrValues.length);
        int iIntValue2 = 0;
        for (UnityPackagePointExtraParams unityPackagePointExtraParams : unityPackagePointExtraParamsArrValues) {
            arrayList.add(unityPackagePointExtraParams.toString());
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            jSONObject.put(str, result.get(str));
        }
        Object obj = result.get("downMainPkg");
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        Object obj2 = result.get("netPkgCount");
        if ((obj2 instanceof Integer) && (num2 = (Integer) obj2) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        Object obj3 = result.get("localPkgCount");
        if ((obj3 instanceof Integer) && (num = (Integer) obj3) != null) {
            iIntValue2 = num.intValue();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str2 = LiveAudienceAvatarConfig.DEFAULT;
        objectRef.element = LiveAudienceAvatarConfig.DEFAULT;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = LiveAudienceAvatarConfig.DEFAULT;
        if (!zBooleanValue) {
            objectRef2.element = "local";
            T t2 = str2;
            if (iIntValue <= 0) {
                t2 = "local";
            }
            objectRef.element = t2;
        } else if (iIntValue > iIntValue2) {
            objectRef.element = LiveAudienceAvatarConfig.DEFAULT;
        } else if (iIntValue == 1) {
            objectRef.element = "local";
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.tryCatch();
        builder.runnable(new ALambdaS131S0400000_11(this, (GameTimeline) objectRef2, (Ref.ObjectRef<String>) objectRef, (Ref.ObjectRef<String>) jSONObject, (JSONObject) 8));
        builder.start();
    }

    public final void setupEngineReady(final long j) {
        final RouteIdData routeIdData;
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#setupEngineReady (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mgl--- #setupEngineReady duration：");
        sb2.append(jCurrentTimeMillis - this.appStartTime);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.minigame.merge.miniapp.report.gametimeline.GameTimeline.setupEngineReady.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_setup_engine_ready");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("duration", j);
                routeIdData.LJ.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
        synchronized (this) {
            routeIdData.LJII = Long.valueOf(jCurrentTimeMillis);
            Long l = this.c;
            if (l != null) {
                LIZ(str, new C0IZE() { // from class: X.0IZF
                }, jCurrentTimeMillis - l.longValue());
            }
        }
    }

    public final void onEngineInteractive(C472450IXw c472450IXw) {
        RouteIdData routeIdData;
        GroupConfig groupConfig;
        if (c472450IXw == null) {
            return;
        }
        BdpAppContext appContext = getAppContext();
        int i = C482310Ip0.LIZIZ;
        BdpPool.runOnAsyncIfMain(new ARunnableS347S0100000_11(appContext, 51));
        if (getAppContext().getAppInfo().isSCGame() && getAppContext().getAppInfo().getMetaInfo() != null && ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).isNativeGame(getAppContext().getAppInfo().getMetaInfo())) {
            getAppContext().getLog().i("GameTimeline", "#onEngineInteractive return for native game");
            return;
        }
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onEngineInteractive ");
        sb.append(c472450IXw);
        log.i("GameTimeline", StringBuilderCache.release(sb));
        if (this.mEngineInteractiveData != null) {
            return;
        }
        this.mEngineInteractiveData = c472450IXw;
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#engineInteractiveReady (failed: no routeId exist) routeId=");
            sb2.append(str);
            log2.i("GameTimeline", StringBuilderCache.release(sb2));
        } else if (this.mEngineInteractiveData != null) {
            BdpAppContextLogger log3 = getAppContext().getLog();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("#engineInteractiveReady routeId=");
            sb3.append(str);
            log3.i("GameTimeline", StringBuilderCache.release(sb3));
            BdpTask.Builder builderNewBuilder = this.d.newBuilder();
            builderNewBuilder.runnable(new ALambdaS140S1200000_11(this, routeIdData, str, 15));
            builderNewBuilder.start();
        }
        if (this.mFeInteractiveData != null) {
            naInteractiveReady();
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        C472450IXw c472450IXw2 = this.mEngineInteractiveData;
        if (c472450IXw2 != null) {
            groupConfig = c472450IXw2.LIZ;
        } else {
            groupConfig = null;
        }
        builder.group(groupConfig);
        builder.delayed(4000L, TimeUnit.MILLISECONDS);
        builder.runnable(new ALambdaS842S0100000_11(this, 454));
        builder.start();
    }

    public final void reportFPAndTTIDiagnose(boolean z) {
        RouteIdData routeIdData;
        boolean zBooleanValue;
        String str;
        String str2;
        String str3 = this.mCurRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str3);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#reportFPAndTTITimeout (failed: no routeId exist) routeId=");
            sb.append(str3);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        if (!routeIdData.LJIIJ && !routeIdData.LJIJ) {
            Lazy lazy = TimelineReportConfig.LIZ;
            if (z) {
                zBooleanValue = ((Boolean) TimelineReportConfig.LIZIZ.getValue()).booleanValue();
            } else {
                zBooleanValue = ((Boolean) TimelineReportConfig.LIZJ.getValue()).booleanValue();
            }
            if (zBooleanValue) {
                getAppContext().getLog().i("GameTimeline", "#reportFPAndTTITimeout return by settings disable");
                return;
            }
            if (!this.a && ((IUnityGameManagerService) getAppContext().getService(IUnityGameManagerService.class)).isNativeGame()) {
                getAppContext().getLog().i("GameTimeline", "#reportFPAndTTITimeout return by unity native");
                return;
            }
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#reportFPAndTTITimeout appFpTime=");
            sb2.append(this.appFpTime);
            sb2.append(", appTtiTime=");
            sb2.append(this.appTtiTime);
            log2.i("GameTimeline", StringBuilderCache.release(sb2));
            if (this.appFpTime <= 0) {
                UsabilityReportService usabilityReportService = (UsabilityReportService) getAppContext().getService(UsabilityReportService.class);
                if (z) {
                    str2 = "fp_timeout";
                } else {
                    str2 = "fp_no_arrive";
                }
                usabilityReportService.collectAndReportMessages(str2);
                return;
            }
            if (this.appTtiTime > 0) {
                return;
            }
            UsabilityReportService usabilityReportService2 = (UsabilityReportService) getAppContext().getService(UsabilityReportService.class);
            if (z) {
                str = "tti_timeout";
            } else {
                str = "tti_no_arrive";
            }
            usabilityReportService2.collectAndReportMessages(str);
            return;
        }
        getAppContext().getLog().i("GameTimeline", "#reportFPAndTTITimeout return by hasCollectDiagnose");
    }

    public final void codePkgLoadEvent(MiniAppFileDao fileDao, String startPage) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(startPage, "startPage");
        pkgLoadEvent(this.mColdLaunchRouteId, fileDao, startPage);
    }

    public final void collectEnd(C0IZJ reason, String subReason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(subReason, "subReason");
        collectEnd(this.mCurRouteId, reason, subReason);
    }

    public final void setRouteId(String routeId, String appId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            if (!concurrentHashMap.containsKey(routeId)) {
                concurrentHashMap.put(routeId, new RouteIdData(routeId, appId));
            }
        }
    }

    public final void appConfigReady(long j, JSONObject jSONObject) {
        RouteIdData routeIdData;
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#appConfigReady (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#appConfigReady routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS10S0200200_11(jCurrentTimeMillis, j, jSONObject, routeIdData, 0));
        builderNewBuilder.start();
    }

    public final void metaLoadEnd(String str, MiniAppMetaInfo miniAppMetaInfo) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#metaLoadEnd (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#metaLoadEnd routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS31S0300100_11(jCurrentTimeMillis, miniAppMetaInfo, this, routeIdData, 1));
        builderNewBuilder.start();
    }

    public final void blankDetection(long j, C473820IbJ result) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(result, "result");
        String str = this.mCurRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#blankDetection (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#blankDetection routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS9S1300100_11(j, result, routeIdData, this, str, 0));
        builderNewBuilder.start();
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_blank", result.LIZJ ? 1 : 0);
        jSONObject.put("is_abnormal_render", result.LIZLLL ? 1 : 0);
        remoteDebugManager.sendPerformanceData(str, "na_blank_detection", j, jSONObject);
    }

    public final void firstPopup(String popupType, String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#firstPopup (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#firstPopup routeId=");
        sb2.append(routeId);
        sb2.append(" popupType=");
        sb2.append(popupType);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        synchronized (routeIdData) {
            if (routeIdData.LJIIZILJ) {
                return;
            }
            routeIdData.LJIIZILJ = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            BdpTask.Builder builderNewBuilder = this.d.newBuilder();
            builderNewBuilder.runnable(new ALambdaS2S2200100_11(jCurrentTimeMillis, popupType, routeIdData, this, routeId, 3));
            builderNewBuilder.start();
        }
    }

    public final void gameJsReady(final long j, final long j2) throws JSONException {
        final RouteIdData routeIdData;
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#gameJsReady (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.gameJsReadyTime = jCurrentTimeMillis;
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mgl--- #gameJsReady duration：");
        sb2.append(jCurrentTimeMillis - this.appStartTime);
        sb2.append(" jsExedur: ");
        sb2.append(j);
        sb2.append(" nativeExedur: ");
        sb2.append(j2);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        BdpPool.cancelGroup(routeIdData.LIZIZ);
        LJII(str);
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.minigame.merge.miniapp.report.gametimeline.GameTimeline.gameJsReady.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_game_js_ready");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("duration", j);
                jSONObject2.put("native_duration", j2);
                routeIdData.LJ.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
        if (this.appStartTime > 0) {
            ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).sendPerformanceData(str, "na_route_start", this.appStartTime, null);
        }
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", j);
        remoteDebugManager.sendPerformanceData(str, "na_game_js_ready", jCurrentTimeMillis, jSONObject);
    }

    public final void interactiveReadyDeveloperToIDE(JSONArray jSONArray, String str) {
        JSONObject jSONObjectOptJSONObject;
        if (((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).isPerformanceTest()) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                String name = jSONObject.optString("name");
                if (Intrinsics.areEqual(name, "jsc_interactive_ready_developer")) {
                    long jOptLong = jSONObject.optLong("timestamp");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("interactiveReadyDeveloperToIDE interactiveReady, timestamp:");
                    sb.append(jOptLong);
                    BdpLogger.d("GameTimeline", StringBuilderCache.release(sb));
                    RemoteDebugManager remoteDebugManager = (RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class);
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    remoteDebugManager.sendPerformanceData(str, name, jOptLong, null);
                } else if (Intrinsics.areEqual(name, "fe_webgl_do_run") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("params")) != null) {
                    long jOptLong2 = jSONObjectOptJSONObject.optLong("wasm_instantiate_start");
                    long jOptLong3 = jSONObjectOptJSONObject.optLong("wasm_instantiate_end");
                    long jOptLong4 = jSONObjectOptJSONObject.optLong("main_call_start");
                    long jOptLong5 = jSONObjectOptJSONObject.optLong("main_call_end");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("interactiveReadyDeveloperToIDE fe_webgl_do_run, wasmStart:");
                    sb2.append(jOptLong2);
                    sb2.append(", wasmEnd:");
                    sb2.append(jOptLong3);
                    sb2.append(", ");
                    BdpLogger.d("GameTimeline", StringBuilderCache.release(sb2));
                    RemoteDebugManager remoteDebugManager2 = (RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("wasm_compile_time", jOptLong3 - jOptLong2);
                    jSONObject2.put("call_main_time", jOptLong5 - jOptLong4);
                    remoteDebugManager2.sendPerformanceData(str, "na_game_performance", jCurrentTimeMillis, jSONObject2);
                }
            }
        }
    }

    public final void runtimePerfEvent(String routeId, String reason) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        GamePerfCollector gamePerfCollector = (GamePerfCollector) getAppContext().getService(GamePerfCollector.class);
        if (!gamePerfCollector.enableReport()) {
            return;
        }
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#runtimePerfEvent (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#runtimePerfEvent routeId=");
        sb2.append(routeId);
        sb2.append(" reason: ");
        sb2.append(reason);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS0S2300100_11(routeIdData, this, routeId, jCurrentTimeMillis, gamePerfCollector, reason, 1));
        builderNewBuilder.start();
    }

    public final void fp(String routeId, long j) {
        RouteIdData routeIdData;
        TMGRuntime jsRuntime;
        final IMglGameEngineAbility iMglGameEngineAbility;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("mgl_opt_block_alog_ab");
        if (jSONObjectLIZ != null && jSONObjectLIZ.optBoolean("enable", false)) {
            BlockALog.LIZJ();
            BdpTask.Builder builderNewBuilder = this.d.newBuilder();
            builderNewBuilder.delayedMillis(700L);
            builderNewBuilder.runnable(AFLambdaS307S0000000_11.get$arr$(362));
            builderNewBuilder.start();
        }
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#fp (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        this.appFpTime = j;
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("real render duration: ");
        sb2.append(this.appFpTime - this.gameJsReadyTime);
        sb2.append("ms");
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        BdpAppContextLogger log3 = getAppContext().getLog();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("mgl--- #fp routeId=");
        sb3.append(routeId);
        sb3.append(", totalTime：");
        sb3.append(j - this.appStartTime);
        log3.i("GameTimeline", StringBuilderCache.release(sb3));
        BdpPool.cancelGroup(routeIdData.LIZJ);
        LJIILJJIL(routeId);
        BdpTask.Builder builderNewBuilder2 = this.d.newBuilder();
        builderNewBuilder2.runnable(new ALambdaS15S1200100_11(this, j, routeIdData, routeId, 0));
        builderNewBuilder2.start();
        collectEnd(routeId, C0IZL.LIZIZ, "fp success");
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).postOnJsc("reportVerboseFirstPaintInfo", new ALambdaS895S0100000_11(this, 73));
        if (!((Boolean) TimelineReportConfig.LIZ.getValue()).booleanValue()) {
            JsRuntimeService jsRuntimeService = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
            if ((jsRuntimeService instanceof MiniGameJsRuntimeService) && (jsRuntime = ((MiniGameJsRuntimeService) jsRuntimeService).getJsRuntime()) != null && (iMglGameEngineAbility = jsRuntime.LJFF) != null) {
                iMglGameEngineAbility.post(new Runnable() { // from class: X.0IUc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            this.a.getAppContext().getLog().i("GameTimeline", "#openDrawCallStatistics");
                            iMglGameEngineAbility.openDrawCallStatistics();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.gam53.GameTimeline$openDrawCallStatistics$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).sendPerformanceData(routeId, "na_fp", j, null);
        if (isPerformanceTest()) {
            ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).notifySendToIDE();
        }
    }

    public final void drawBlock(int i, int i2, long j) {
        ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).sendPerformanceData(this.mCurRouteId, "na_thread_block", j, null);
        try {
            getAppContext().getLog().i("GameTimeline", "#drawBlock start");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "na_drawcall_block");
            jSONObject.put("timestamp", j);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("params", jSONObject2);
            jSONObject2.put("block_type", i);
            jSONObject2.put("block_times", i2);
            diagnosePointEvent(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.gam53.gam54", "drabl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void engineInitReady(final long j, final String engineType, final String engineVersion) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        Intrinsics.checkNotNullParameter(engineVersion, "engineVersion");
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#engineInitReady (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#engineInitReady routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.minigame.merge.miniapp.report.gametimeline.GameTimeline.engineInitReady.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_engine_init_ready");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("duration", j);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("common", jSONObject3);
                jSONObject3.put("na_engine_type", engineType);
                jSONObject3.put("na_engine_version", engineVersion);
                routeIdData.LJ.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }

    public final void firstExit(String str, long j, String str2) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str2);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#firstExit (failed: no routeId exist) routeId=");
            sb.append(str2);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        synchronized (routeIdData) {
            if (routeIdData.LJIILLIIL) {
                return;
            }
            routeIdData.LJIILLIIL = true;
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#firstExit routeId=");
            sb2.append(str2);
            sb2.append(" reason=");
            sb2.append(str);
            log2.i("GameTimeline", StringBuilderCache.release(sb2));
            BdpTask.Builder builderNewBuilder = this.d.newBuilder();
            builderNewBuilder.runnable(new ALambdaS2S2200100_11(j, str, routeIdData, this, str2, 2));
            builderNewBuilder.start();
        }
    }

    public final void LIZ(String str, C0IZE c0ize, long j) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#doubleReady (failed: no routeId exist) routeId=");
            sb.append(str);
            sb.append(" type=");
            sb.append(c0ize);
            sb.append(" interval=");
            sb.append(j);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#doubleReady routeId=");
        sb2.append(str);
        sb2.append(" type=");
        sb2.append(c0ize);
        sb2.append(" interval=");
        sb2.append(j);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        BdpPool.cancelGroup(routeIdData.LIZIZ);
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS10S0200200_11(jCurrentTimeMillis, c0ize, j, routeIdData, 1));
        builderNewBuilder.start();
    }

    public final void collectEnd(String routeId, C0IZJ reason, String subReason) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(subReason, "subReason");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#collectEnd (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        synchronized (routeIdData) {
            if (routeIdData.LJIIIIZZ) {
                return;
            }
            routeIdData.LJIIIIZZ = true;
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#collectEnd routeId=");
            sb2.append(routeId);
            sb2.append(" reason=(");
            sb2.append(reason);
            sb2.append(")(");
            sb2.append(subReason);
            sb2.append(')');
            log2.i("GameTimeline", StringBuilderCache.release(sb2));
            BdpPool.cancelGroup(routeIdData.LIZIZ);
            BdpPool.cancelGroup(routeIdData.LIZJ);
            if (!Intrinsics.areEqual(reason, C0IZL.LIZIZ)) {
                BdpPool.cancelGroup(routeIdData.LIZLLL);
            }
            JsRuntime jsRuntime = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getJsRuntime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            BdpTask.Builder builderNewBuilder = this.d.newBuilder();
            builderNewBuilder.runnable(new ALambdaS1S2400100_11(jCurrentTimeMillis, reason, subReason, jsRuntime, this, routeIdData, routeId, 0));
            builderNewBuilder.start();
        }
    }

    public final void collectEndOfNotReady(String routeId, String appId, String subReason) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(subReason, "subReason");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            if (concurrentHashMap.containsKey(routeId)) {
                BdpAppContextLogger log = getAppContext().getLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#collectEndOfNotReady (failed: no routeId exist) routeId=");
                sb.append(routeId);
                log.i("GameTimeline", StringBuilderCache.release(sb));
                return;
            }
            RouteIdData routeIdData = new RouteIdData(routeId, appId);
            concurrentHashMap.put(routeId, routeIdData);
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#collectEndOfNotReady routeId=");
            sb2.append(routeId);
            sb2.append(" reason=");
            sb2.append(subReason);
            log2.i("GameTimeline", StringBuilderCache.release(sb2));
            long jCurrentTimeMillis = System.currentTimeMillis();
            BdpTask.Builder builderNewBuilder = this.d.newBuilder();
            builderNewBuilder.runnable(new ALambdaS2S2200100_11(jCurrentTimeMillis, subReason, this, routeIdData, routeId, 1));
            builderNewBuilder.start();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void onFeSceneEventData(String sceneName, String eventName, long j) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (sceneName.length() != 0 && eventName.length() != 0 && j > 0) {
            String str = this.mColdLaunchRouteId;
            ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
            synchronized (concurrentHashMap) {
                routeIdData = concurrentHashMap.get(str);
            }
            if (routeIdData == null) {
                BdpAppContextLogger log = getAppContext().getLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#onFeSceneEventData (failed: no routeId exist) routeId=");
                sb.append(str);
                log.i("GameTimeline", StringBuilderCache.release(sb));
                return;
            }
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#onFeSceneEventData routeId=");
            sb2.append(str);
            log2.i("GameTimeline", StringBuilderCache.release(sb2));
            synchronized (this.mSceneEventDataMap) {
                if (this.mSceneEventDataMap.size() >= 3) {
                    return;
                }
                if (!this.mSceneEventDataMap.containsKey(sceneName)) {
                    C0IZ6 c0iz6 = new C0IZ6();
                    c0iz6.LIZ = sceneName;
                    this.mSceneEventDataMap.put(sceneName, c0iz6);
                }
                C0IZ6 c0iz62 = this.mSceneEventDataMap.get(sceneName);
                if (c0iz62 == null) {
                    return;
                }
                switch (eventName.hashCode()) {
                    case -1788107073:
                        if (eventName.equals("EVENT_AFTER_SCENE_DRAW")) {
                            c0iz62.LJ = Long.valueOf(j);
                            LJI(c0iz62);
                            break;
                        }
                        break;
                    case -705624479:
                        if (eventName.equals("EVENT_BEFORE_SCENE_LAUNCH")) {
                            c0iz62.LIZJ = Long.valueOf(j);
                            break;
                        }
                        break;
                    case -170056082:
                        if (eventName.equals("EVENT_AFTER_SCENE_LAUNCH")) {
                            c0iz62.LIZLLL = Long.valueOf(j);
                            break;
                        }
                        break;
                    case -17476562:
                        if (eventName.equals("EVENT_BEFORE_SCENE_LOADING")) {
                            c0iz62.LIZIZ = Long.valueOf(j);
                            break;
                        }
                        break;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [T, com.bytedance.bdp.app.miniapp.pkg.base.PkgReader] */
    /* JADX WARN: Type inference failed for: r0v49, types: [T, java.lang.String] */
    public final void pkgLoadEvent(String routeId, MiniAppFileDao fileDao, String startPage) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(startPage, "startPage");
        SchemaInfo schemaInfo = fileDao.schema;
        boolean z3 = true;
        if (schemaInfo != null && InteractionSdkKt.openGameUseInteractionSdk(schemaInfo)) {
            BdpLogger.e("GameTimeline", "pkgLoadEvent abort because this game is interaction game");
            return;
        }
        pkgLoadBegin(routeId);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = LiveAudienceAvatarConfig.DEFAULT;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "none";
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = "none";
        MiniAppPkgInfo[] pkgInfoDependByPageUrl = fileDao.getPkgInfoDependByPageUrl(startPage);
        boolean zExists = fileDao.getPkgFile(pkgInfoDependByPageUrl[0]).exists();
        if (fileDao.getCachedPkgReader(pkgInfoDependByPageUrl[0].root) != null) {
            z = true;
        } else {
            z = false;
        }
        if (zExists) {
            if (z) {
                objectRef.element = "memory";
            } else {
                objectRef.element = "local";
            }
        } else {
            objectRef.element = LiveAudienceAvatarConfig.DEFAULT;
        }
        if (((Boolean) pkgInfoDependByPageUrl[0].LJIIL.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) objectRef.element);
            sb.append("_wp_main");
            objectRef.element = StringBuilderCache.release(sb);
            if (DebugUtil.isLocalTest()) {
                ToastUtils.INSTANCE.showToast(getAppContext().getApplicationContext(), "本次启动命中分离引擎插件", 3);
            }
        }
        PkgReader pkgReaderAndCached = fileDao.getPkgReaderAndCached(pkgInfoDependByPageUrl[0]);
        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        if (pkgInfoDependByPageUrl.length > 1) {
            boolean zExists2 = fileDao.getPkgFile(pkgInfoDependByPageUrl[1]).exists();
            if (fileDao.getCachedPkgReader(pkgInfoDependByPageUrl[1].root) != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (zExists2) {
                if (z2) {
                    objectRef2.element = "memory";
                } else {
                    objectRef2.element = "local";
                }
            } else {
                objectRef2.element = LiveAudienceAvatarConfig.DEFAULT;
            }
            objectRef4.element = fileDao.getPkgReaderAndCached(pkgInfoDependByPageUrl[1]);
        }
        SchemaInfo schemaInfo2 = fileDao.schema;
        if (schemaInfo2 == null || !InteractionSdkKt.openGameUseInteractionSdk(schemaInfo2)) {
            List<MiniAppPkgInfo> pkgList = fileDao.metaInfo.getPkgList();
            ArrayList arrayList = new ArrayList();
            for (Object obj : pkgList) {
                if (((MiniAppPkgInfo) obj).isSharedPlugin()) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                boolean zExists3 = fileDao.getPkgFile((MiniAppPkgInfo) arrayList.get(0)).exists();
                if (fileDao.getCachedPkgReader(((MiniAppPkgInfo) arrayList.get(0)).root) == null) {
                    z3 = false;
                }
                if (zExists3) {
                    if (z3) {
                        objectRef3.element = "memory";
                    } else {
                        objectRef3.element = "local";
                    }
                } else {
                    objectRef3.element = LiveAudienceAvatarConfig.DEFAULT;
                }
            }
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.tryCatch();
        builder.runnable(new ALambdaS4S1600000_11(pkgReaderAndCached, (PkgReader) objectRef4, (Ref.ObjectRef<PkgReader>) this, (GameTimeline) routeId, (String) objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<String>) objectRef3, (Ref.ObjectRef<String>) 1));
        builder.start();
    }

    public final void LJIIL(final String str, final C0IZB c0izb, final String str2, final String str3) {
        final RouteIdData routeIdData;
        final int iIncrementAndGet;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#routeEnv (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#routeEnv routeId=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        C0IZH c0izh = C0IZH.LIZIZ;
        if (!Intrinsics.areEqual(c0izb, c0izh) && !Intrinsics.areEqual(c0izb, C0IZC.LIZIZ)) {
            iIncrementAndGet = g.get();
        } else {
            iIncrementAndGet = g.incrementAndGet();
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis() - getAppContext().getCreateTime();
        this.isColdBoot = Intrinsics.areEqual(c0izb.LIZ, "coldBoot");
        this.isHotLaunch = Intrinsics.areEqual(c0izb.LIZ, "warmBoot");
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.minigame.merge.miniapp.report.gametimeline.GameTimeline$routeEnv$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException, IOException {
                long jMax;
                ProcessCreateInfo fileName;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_route_env");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("common", jSONObject2);
                jSONObject2.put("na_route_type", c0izb.LIZ);
                jSONObject2.put("na_lib_version", ((JsRuntimeService) this.getAppContext().getService(JsRuntimeService.class)).getBaseBundleVerString());
                jSONObject2.put("na_sdk_version", MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion());
                jSONObject2.put("na_plugin_version", ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getPluginVersion());
                jSONObject2.put("na_context_unique_id", this.getAppContext().getUniqueId());
                jSONObject2.put("na_cold_boot_count", iIncrementAndGet);
                jSONObject2.put("na_start_mode", str2);
                jSONObject2.put("na_settings_time", MiniAppSettingsHelper.getSettingTime());
                if (ProcessUtil.isMainProcess(this.getAppContext().getApplicationContext())) {
                    jMax = -1;
                } else {
                    jMax = Math.max(0L, jElapsedRealtime - ThreadMonitor.processStartUpTimeMs);
                }
                jSONObject2.put("na_process_active_duration", jMax);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("params", jSONObject3);
                jSONObject3.put("context_create_duration", jCurrentTimeMillis2);
                jSONObject3.put("start_launch_from", str3);
                if (Intrinsics.areEqual(c0izb, C0IZC.LIZIZ)) {
                    jSONObject3.put("cloud_version", MiniAppCloudSync.INSTANCE.getCloudConfigVersion());
                    MiniAppBaseBundleManager.INSTANCE.getClass();
                    UnisusBaseBundleBizPair[] configVersion = MiniAppBaseBundleManager.LJFF().getConfigVersion();
                    Intrinsics.checkNotNullExpressionValue(configVersion, "impl.getConfigVersion()");
                    jSONObject3.put("lib_config_version", configVersion);
                    UnisusBaseBundleBizPair[] localExistVersion = MiniAppBaseBundleManager.LJFF().getLocalExistVersion();
                    Intrinsics.checkNotNullExpressionValue(localExistVersion, "impl.getLocalExistVersion()");
                    jSONObject3.put("lib_local_version", localExistVersion);
                    MiniGameInitMgr miniGameInitMgr = MiniGameInitMgr.INSTANCE;
                    jSONObject2.put("na_sdk_init_start", miniGameInitMgr.getInitStartTimestamp());
                    jSONObject2.put("na_sdk_init_finish", miniGameInitMgr.getInitEndTimeStamp());
                    jSONObject2.put("na_base_init_entry_from", miniGameInitMgr.getInitFrom());
                    if (ProcessUtil.isMiniGameProcess(this.getAppContext().getApplicationContext())) {
                        String curSimpleProcessName = ProcessUtil.getCurSimpleProcessName(this.getAppContext().getApplicationContext());
                        Intrinsics.checkNotNullExpressionValue(curSimpleProcessName, "curSimpleProcessName");
                        File fileLJIILJJIL = MiniGameLaunchInfoPool.LJIILJJIL(MiniGameLaunchInfoPool.LJIIIZ(curSimpleProcessName));
                        if (fileLJIILJJIL == null) {
                            fileName = null;
                        } else {
                            ProcessCreateInfo.Companion companion = ProcessCreateInfo.Companion;
                            String name = fileLJIILJJIL.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "file.name");
                            fileName = companion.toFileName(name);
                        }
                        int iMyPid = Process.myPid();
                        if (fileName != null && iMyPid == fileName.childId) {
                            jSONObject2.put("na_process_create_ts", fileName.startTs);
                            jSONObject2.put("na_process_create_times", fileName.childCount);
                            jSONObject2.put("na_process_id", iMyPid);
                        }
                    }
                }
                routeIdData.LJ.put(jSONObject);
                this.flushEvent(str);
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
        if (!Intrinsics.areEqual(c0izb, c0izh) && !Intrinsics.areEqual(c0izb, C0IZC.LIZIZ)) {
            MiniAppFileDao miniGameFileDaoCache = ((PkgSources) getAppContext().getService(PkgSources.class)).getMiniGameFileDaoCache();
            if (miniGameFileDaoCache != null) {
                metaLoadBegin(str);
                metaLoadEnd(str, miniGameFileDaoCache.metaInfo);
                return;
            }
            return;
        }
        LJIIIIZZ(str);
    }

    public final void startUpRouteEnv(C0IZB routeType, LaunchData launchData, SchemaInfo schemaInfo, String startLaunchFrom) {
        String str;
        Intrinsics.checkNotNullParameter(routeType, "routeType");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(startLaunchFrom, "startLaunchFrom");
        String str2 = launchData.routeId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            if (!concurrentHashMap.containsKey(str2)) {
                concurrentHashMap.put(str2, new RouteIdData(str2, schemaInfo.getAppId()));
            }
            RouteIdData routeIdData = concurrentHashMap.get(str2);
            if (routeIdData == null) {
                return;
            }
            if (routeIdData.LJFF) {
                BdpAppContextLogger log = getAppContext().getLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#startUpRouteEnv fail: hasEnv routeId=");
                sb.append(str2);
                log.i("GameTimeline", StringBuilderCache.release(sb));
                return;
            }
            routeIdData.LJFF = true;
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#startUpRouteEnv routeId=");
            sb2.append(str2);
            log2.i("GameTimeline", StringBuilderCache.release(sb2));
            this.appStartTime = launchData.getStartTimestamp();
            this.a = TextUtils.equals(schemaInfo.getMpType(), "micro_game");
            C0IZH c0izh = C0IZH.LIZIZ;
            if (Intrinsics.areEqual(routeType, c0izh) || Intrinsics.areEqual(routeType, C0IZC.LIZIZ)) {
                this.mColdLaunchRouteId = str2;
            }
            this.mCurRouteId = str2;
            if (Intrinsics.areEqual(routeType, c0izh) || ((Intrinsics.areEqual(routeType, C0IZD.LIZIZ) && launchData.getMoveToFront()) || (Intrinsics.areEqual(routeType, C0IZC.LIZIZ) && launchData.getRestartWithExistActivity()))) {
                if (Intrinsics.areEqual(routeType, C0IZC.LIZIZ) && launchData.getRestartWithExistActivity()) {
                    str = "restart";
                } else {
                    str = "resume";
                }
                LJIILIIL(str2, launchData.getStartTimestamp(), schemaInfo, routeType, str);
            }
            LJIIL(str2, routeType, launchData.getStartMode(), startLaunchFrom);
        }
    }

    public final void loadFailed(String routeId, final LoadFailedType type, final String msg, final int i) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#loadFailed (failed: no routeId exist) routeId=");
            sb.append(routeId);
            sb.append(" type=");
            sb.append(type);
            sb.append(" msg=");
            sb.append(msg);
            log.e("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#loadFailed routeId=");
        sb2.append(routeId);
        sb2.append(" type=");
        sb2.append(type);
        sb2.append(" msg=");
        sb2.append(msg);
        log2.e("GameTimeline", StringBuilderCache.release(sb2));
        synchronized (routeIdData) {
            if (routeIdData.LJIIJ) {
                return;
            }
            routeIdData.LJIIJ = true;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            BdpTask.Builder builderNewBuilder = this.d.newBuilder();
            builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.minigame.merge.miniapp.report.gametimeline.GameTimeline.loadFailed.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", "na_load_failed");
                    jSONObject.put("timestamp", jCurrentTimeMillis);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put("params", jSONObject2);
                    jSONObject2.put("error_msg", msg);
                    jSONObject2.put("error_code", i);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject.put("common", jSONObject3);
                    jSONObject3.put("na_failed_type", type.name);
                    jSONObject3.put("na_diagnose_type", "failed");
                    routeIdData.LJ.put(jSONObject);
                    return Unit.INSTANCE;
                }
            });
            builderNewBuilder.start();
            collectEnd(routeId, new C0IZJ() { // from class: X.0IZI
            }, type.name);
            synchronized (routeIdData) {
                if (!routeIdData.LJI) {
                    getAppContext().getLog().i("GameTimeline", "#loadFailed collect diagnose stop by jsc not ready");
                    return;
                }
                if (!this.a && ((IUnityGameManagerService) getAppContext().getService(IUnityGameManagerService.class)).isNativeGame()) {
                    getAppContext().getLog().i("GameTimeline", "#loadFailed collect diagnose stop by unity native");
                    return;
                }
                Lazy lazy = TimelineReportConfig.LIZ;
                if (!((Boolean) TimelineReportConfig.LJFF.getValue()).booleanValue()) {
                    ((UsabilityReportService) getAppContext().getService(UsabilityReportService.class)).collectAndReportMessages("failed");
                }
            }
        }
    }

    public final void LJIILIIL(String str, long j, SchemaInfo schemaInfo, C0IZB c0izb, String str2) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#routeStart (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new ALambdaS1S1400100_11(j, schemaInfo, c0izb, this, str2, routeIdData, 0));
        builderNewBuilder.start();
    }

    public final void jscReady(final long j, final boolean z, final long j2, final int i, final long j3, final String str, final int i2) {
        final RouteIdData routeIdData;
        String str2 = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str2);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#jscReady (failed: no routeId exist) routeId=");
            sb.append(str2);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        synchronized (routeIdData) {
            routeIdData.LJI = true;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mgl--- #jscReady routeId=");
        sb2.append(str2);
        sb2.append(" jscDur=");
        sb2.append(j);
        sb2.append(" predefineDuration=");
        sb2.append(j2);
        sb2.append(" predefineCount=");
        sb2.append(i);
        sb2.append(" predefineSize=");
        sb2.append(j3);
        sb2.append(" predefineJscCount=");
        sb2.append(i2);
        sb2.append(" mismatchType=");
        sb2.append(str);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = this.d.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.minigame.merge.miniapp.report.gametimeline.GameTimeline.jscReady.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                boolean z2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", "na_jsc_ready");
                    jSONObject.put("timestamp", jCurrentTimeMillis);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put("params", jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject.put("common", jSONObject3);
                    jSONObject2.put("jsc_duration", j);
                    jSONObject2.put("predefine_duration", j2);
                    jSONObject2.put("predefine_count", i);
                    jSONObject2.put("predefine_size", j3);
                    jSONObject2.put("predefine_jsc_count", i2);
                    String str3 = str;
                    if (str3 != null) {
                        jSONObject2.put("miss_cache_reason", str3);
                    }
                    jSONObject3.put("na_is_preload_jsc", z);
                    if (i > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    jSONObject3.put("na_is_predefine_jsc", z2);
                    routeIdData.LJ.put(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.gam53.GameTimeline$jscReady$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
        if (DebugUtil.isLocalTest()) {
            if (i > 0) {
                ToastUtils.INSTANCE.showToast(getAppContext().getApplicationContext(), "本次启动命中Predefine", 3);
            } else {
                if (!z) {
                    return;
                }
                ToastUtils.INSTANCE.showToast(getAppContext().getApplicationContext(), "本次启动命中预加载", 3);
            }
        }
    }

    public static void LJIIIZ(final GameTimeline gameTimeline, final String str, final String str2, final String str3, final String str4, final boolean z, long j, JSONObject jSONObject, int i) {
        final RouteIdData routeIdData;
        long jLongValue;
        final JSONObject jSONObject2 = jSONObject;
        final long j2 = j;
        if ((i & 32) != 0) {
            j2 = -1;
        }
        if ((i & 64) != 0) {
            jSONObject2 = null;
        }
        gameTimeline.getClass();
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = gameTimeline.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pkgHeadLoadEnd (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("GameTimeline", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = gameTimeline.getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#pkgHeadLoadEnd routeId=");
        sb2.append(str);
        sb2.append(" mainPkgSource: ");
        sb2.append(str2);
        sb2.append(" subPkgSource: ");
        sb2.append(str3);
        log2.i("GameTimeline", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builderNewBuilder = gameTimeline.d.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.minigame.merge.miniapp.report.gametimeline.GameTimeline$pkgHeadLoadEnd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                int i2;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("name", "na_pkg_load_end");
                jSONObject3.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject3.put("common", jSONObject4);
                jSONObject4.put("na_main_pkg_source", str2);
                jSONObject4.put("na_sub_pkg_source", str3);
                jSONObject4.put("na_plugin_source", str4);
                jSONObject4.put("na_has_preload_modules", z);
                JSONObject jSONObject5 = jSONObject2;
                if (jSONObject5 == null) {
                    jSONObject5 = new JSONObject();
                }
                jSONObject3.put("params", jSONObject5);
                routeIdData.LJ.put(jSONObject3);
                if (gameTimeline.isPerformanceTest()) {
                    long jOptLong = j2;
                    if (jOptLong == -1) {
                        jOptLong = jSONObject5.optLong(UnityPackagePointExtraParams.UnityPackageSize.toString(), -1L);
                    }
                    if (ArraysKt___ArraysKt.contains(new String[]{"local", "memory"}, str2) && !Intrinsics.areEqual(str3, LiveAudienceAvatarConfig.DEFAULT)) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    RemoteDebugManager remoteDebugManager = (RemoteDebugManager) gameTimeline.getAppContext().getService(RemoteDebugManager.class);
                    String str5 = str;
                    long j3 = jCurrentTimeMillis;
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("pkg_size", jOptLong);
                    jSONObject6.put("has_pkg", i2);
                    remoteDebugManager.sendPerformanceData(str5, "na_pkg_load_end", j3, jSONObject6);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
        synchronized (gameTimeline) {
            if (gameTimeline.c == null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                gameTimeline.c = Long.valueOf(jCurrentTimeMillis2);
                Long l = routeIdData.LJII;
                if (l != null) {
                    jLongValue = jCurrentTimeMillis2 - l.longValue();
                } else {
                    jLongValue = -1;
                }
                if (jLongValue < 0) {
                    return;
                }
                gameTimeline.LIZ(str, new C0IZE() { // from class: X.0IZG
                }, jLongValue);
            }
        }
    }
}
