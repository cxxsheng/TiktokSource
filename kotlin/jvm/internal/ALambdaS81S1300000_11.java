package kotlin.jvm.internal;

import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.utils.CpuUsageUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogBeforeUnloadConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveMonitorUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveStreamHelper;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.SinglePageDebugView;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteIdData;
import com.tt.miniapp.trust.DistrustUIType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS81S1300000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S1300000_11(BdpAppContext bdpAppContext, DistrustUIType distrustUIType, String str, Boolean bool, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.l2 = distrustUIType;
        this.s0 = str;
        this.l3 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S1300000_11(AlertBeforeUnloadConfigServiceImpl alertBeforeUnloadConfigServiceImpl, String str, AppbrandSinglePage appbrandSinglePage, CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig, int i) {
        super(0);
        this.$t = i;
        this.l3 = alertBeforeUnloadConfigServiceImpl;
        this.s0 = str;
        this.l2 = appbrandSinglePage;
        this.l1 = customDialogBeforeUnloadConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS81S1300000_11(AppbrandSinglePage appbrandSinglePage, AppbrandSinglePage appbrandSinglePage2, ArrayList<String> arrayList, String str, Boolean bool) {
        super(0);
        this.$t = bool;
        this.l3 = appbrandSinglePage;
        this.l1 = appbrandSinglePage2;
        this.s0 = arrayList;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S1300000_11(SinglePageDebugView singlePageDebugView, MiniAppContext miniAppContext, String str, BaseRenderView baseRenderView, int i) {
        super(0);
        this.$t = i;
        this.l3 = singlePageDebugView;
        this.l1 = miniAppContext;
        this.s0 = str;
        this.l2 = baseRenderView;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS81S1300000_11 aLambdaS81S1300000_11) {
        SchemaInfo schemaInfo;
        BdpAppPreloadEntity bdpAppPreloadEntity = (BdpAppPreloadEntity) aLambdaS81S1300000_11.l1;
        if (bdpAppPreloadEntity != null) {
            schemaInfo = bdpAppPreloadEntity.getSchemaInfo();
        } else {
            schemaInfo = null;
        }
        MiniGamePreload.preloadChildProcess(null, schemaInfo, (PreloadEntryType.PreloadApp) aLambdaS81S1300000_11.l2, ((Ref.BooleanRef) aLambdaS81S1300000_11.l3).element, aLambdaS81S1300000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS81S1300000_11 aLambdaS81S1300000_11) {
        ((RouteIdData) aLambdaS81S1300000_11.l2).putCollectEvent("diagnose_point", (JSONObject) aLambdaS81S1300000_11.l1);
        ((PageTimeline) aLambdaS81S1300000_11.l3).flushEvent(aLambdaS81S1300000_11.s0, 2000L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS81S1300000_11 aLambdaS81S1300000_11) throws JSONException {
        ((com.minigame.merge.miniapp.report.gametimeline.RouteIdData) aLambdaS81S1300000_11.l2).LIZ("diagnose_point", (JSONObject) aLambdaS81S1300000_11.l1);
        ((GameTimeline) aLambdaS81S1300000_11.l3).flushEvent(aLambdaS81S1300000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS81S1300000_11 aLambdaS81S1300000_11) {
        ((AlertBeforeUnloadConfigServiceImpl) aLambdaS81S1300000_11.l3).sendCustomDialogEvent(4, aLambdaS81S1300000_11.s0, null);
        ((AlertBeforeUnloadConfigServiceImpl) aLambdaS81S1300000_11.l3).mobPopClickEvent((AppbrandSinglePage) aLambdaS81S1300000_11.l2, (CustomDialogBeforeUnloadConfig) aLambdaS81S1300000_11.l1, "change", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS81S1300000_11 aLambdaS81S1300000_11) throws Throwable {
        ((AppbrandSinglePage) aLambdaS81S1300000_11.l3).showTrustEnterDialogIfNeed((ArrayList) aLambdaS81S1300000_11.l1, aLambdaS81S1300000_11.s0, (Boolean) aLambdaS81S1300000_11.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS81S1300000_11 aLambdaS81S1300000_11) throws Throwable {
        ((AppbrandSinglePage) aLambdaS81S1300000_11.l3).showTrustEnterBottomToastIfNeed(DistrustUIType.STRONG_BOTTOM_TOAST, (ArrayList) aLambdaS81S1300000_11.l1, aLambdaS81S1300000_11.s0, (Boolean) aLambdaS81S1300000_11.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS81S1300000_11 aLambdaS81S1300000_11) throws Throwable {
        ((AppbrandSinglePage) aLambdaS81S1300000_11.l3).showTrustEnterBottomToastIfNeed(DistrustUIType.WEEK_BOTTOM_TOAST, (ArrayList) aLambdaS81S1300000_11.l1, aLambdaS81S1300000_11.s0, (Boolean) aLambdaS81S1300000_11.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS81S1300000_11 aLambdaS81S1300000_11) throws IOException {
        if (((GameLiveServiceImpl) aLambdaS81S1300000_11.l3).isLiving()) {
            ((Function1) aLambdaS81S1300000_11.l2).invoke(0);
        } else {
            ((GameLiveServiceImpl) aLambdaS81S1300000_11.l3).getMDataHelper$minigame_ext_live_stream_release().getMIPCClient$minigame_ext_live_stream_release().tryConnectServer();
            GLiveStreamHelper mStreamHelper$minigame_ext_live_stream_release = ((GameLiveServiceImpl) aLambdaS81S1300000_11.l3).getMStreamHelper$minigame_ext_live_stream_release();
            if (mStreamHelper$minigame_ext_live_stream_release != null) {
                mStreamHelper$minigame_ext_live_stream_release.startLive(new ALambdaS43S1300000_11((GameLiveServiceImpl) aLambdaS81S1300000_11.l3, (GameLiveServiceImpl) aLambdaS81S1300000_11.l2, (Function1<? super Integer, Unit>) aLambdaS81S1300000_11.s0, (String) aLambdaS81S1300000_11.l1, (Boolean) 0));
            }
            if (!((GameLiveServiceImpl) aLambdaS81S1300000_11.l3).isLiveAllowed$minigame_ext_live_stream_release()) {
                GLiveMonitorUtil.INSTANCE.event(((GameLiveServiceImpl) aLambdaS81S1300000_11.l3).getAppContext(), "illegal_start", new JSONObject().put("type", aLambdaS81S1300000_11.s0));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS81S1300000_11 aLambdaS81S1300000_11) {
        int length = ((JSONArray) aLambdaS81S1300000_11.l1).length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject((JSONArray) aLambdaS81S1300000_11.l1, i);
            if (jSONObject != null) {
                String collectName = jSONObject.optString("collectName");
                Intrinsics.checkNotNullExpressionValue(collectName, "collectName");
                if (collectName.length() == 0) {
                    ((RouteIdData) aLambdaS81S1300000_11.l2).data.put(((JSONArray) aLambdaS81S1300000_11.l1).get(i));
                } else {
                    ((RouteIdData) aLambdaS81S1300000_11.l2).putCollectEvent(collectName, jSONObject);
                }
            }
        }
        ((PageTimeline) aLambdaS81S1300000_11.l3).flushEvent(aLambdaS81S1300000_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS81S1300000_11 aLambdaS81S1300000_11) throws JSONException {
        int length = ((JSONArray) aLambdaS81S1300000_11.l1).length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject((JSONArray) aLambdaS81S1300000_11.l1, i);
            if (jSONObject != null) {
                String collectName = jSONObject.optString("collectName");
                Intrinsics.checkNotNullExpressionValue(collectName, "collectName");
                if (collectName.length() == 0) {
                    ((com.minigame.merge.miniapp.report.gametimeline.RouteIdData) aLambdaS81S1300000_11.l2).LJ.put(((JSONArray) aLambdaS81S1300000_11.l1).get(i));
                } else {
                    ((com.minigame.merge.miniapp.report.gametimeline.RouteIdData) aLambdaS81S1300000_11.l2).LIZ(collectName, jSONObject);
                }
            }
        }
        ((GameTimeline) aLambdaS81S1300000_11.l3).interactiveReadyDeveloperToIDE((JSONArray) aLambdaS81S1300000_11.l1, aLambdaS81S1300000_11.s0);
        ((GameTimeline) aLambdaS81S1300000_11.l3).onTTIReady((JSONArray) aLambdaS81S1300000_11.l1);
        ((GameTimeline) aLambdaS81S1300000_11.l3).flushEvent(aLambdaS81S1300000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS81S1300000_11 aLambdaS81S1300000_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_create_components");
        jSONObject.put("timestamp", System.currentTimeMillis());
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((HashSet) aLambdaS81S1300000_11.l1).iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject2.put("na_native_component_list", jSONArray);
        jSONObject.put("common", jSONObject2);
        ((RouteIdData) aLambdaS81S1300000_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS81S1300000_11.l3).flushEvent(aLambdaS81S1300000_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS81S1300000_11 aLambdaS81S1300000_11) throws JSONException {
        RouteIdData routeIdData;
        double cpuRate = CpuUsageUtil.getCpuRate((CpuUsageUtil.InstantCpuTimes) aLambdaS81S1300000_11.l2, CpuUsageUtil.getInstantCpuTimes(), false);
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = PageTimeline.mPointsMap;
        String str = aLambdaS81S1300000_11.s0;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            PageTimeline pageTimeline = (PageTimeline) aLambdaS81S1300000_11.l3;
            String str2 = aLambdaS81S1300000_11.s0;
            BdpAppContextLogger log = pageTimeline.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#perfWaterLevel routeId=");
            sb.append(str2);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
        } else if (!routeIdData.hasDestroyed) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "na_perf_water_level");
            jSONObject.put("timestamp", jCurrentTimeMillis);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("params", jSONObject2);
            jSONObject2.put("memory_used", Float.valueOf(((PerformanceEntity.MemoryInfo) aLambdaS81S1300000_11.l1).memoryUsedRate()));
            jSONObject2.put("cpu_used", cpuRate);
            routeIdData.data.put(jSONObject);
            ((PageTimeline) aLambdaS81S1300000_11.l3).flushEvent(aLambdaS81S1300000_11.s0, 500L, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS81S1300000_11 aLambdaS81S1300000_11) {
        Object objOpt;
        Integer num;
        int level;
        int i;
        TrustExtra trustExtra;
        TrustExtra trustExtra2;
        JSONObject bdpLog;
        SchemaInfo schemeInfo = ((BdpAppContext) aLambdaS81S1300000_11.l1).getAppInfo().getSchemeInfo();
        String version = null;
        if (schemeInfo != null && (bdpLog = schemeInfo.getBdpLog()) != null) {
            objOpt = bdpLog.opt("trust_level");
        } else {
            objOpt = null;
        }
        if (objOpt instanceof Integer) {
            num = (Integer) objOpt;
        } else {
            num = null;
        }
        Event.Builder builder = Event.builder("mp_order_reminder_close_click", (BdpAppContext) aLambdaS81S1300000_11.l1, null, null);
        MetaInfo metaInfo = ((BdpAppContext) aLambdaS81S1300000_11.l1).getAppInfo().getMetaInfo();
        int iIntValue = 0;
        if (metaInfo != null && (trustExtra2 = metaInfo.trustExtra()) != null) {
            level = trustExtra2.getLevel();
        } else {
            level = 0;
        }
        builder.kv("mp_trust_level", Integer.valueOf(level));
        if (((DistrustUIType) aLambdaS81S1300000_11.l2) == DistrustUIType.STRONG_BOTTOM_TOAST) {
            i = 1;
        } else {
            i = 0;
        }
        builder.kv("reminder_level", Integer.valueOf(i));
        if (num != null) {
            iIntValue = num.intValue();
        }
        builder.kv("mp_order_trust_level", Integer.valueOf(iIntValue));
        builder.kv("page_template", aLambdaS81S1300000_11.s0);
        builder.kv("is_v3", Integer.valueOf(Intrinsics.areEqual((Boolean) aLambdaS81S1300000_11.l3, Boolean.TRUE) ? 1 : 0));
        MetaInfo metaInfo2 = ((BdpAppContext) aLambdaS81S1300000_11.l1).getAppInfo().getMetaInfo();
        if (metaInfo2 != null && (trustExtra = metaInfo2.trustExtra()) != null) {
            version = trustExtra.getVersion();
        }
        builder.kv("version", version);
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS81S1300000_11 aLambdaS81S1300000_11) {
        Object objOpt;
        Integer num;
        int level;
        int i;
        TrustExtra trustExtra;
        TrustExtra trustExtra2;
        JSONObject bdpLog;
        SchemaInfo schemeInfo = ((BdpAppContext) aLambdaS81S1300000_11.l1).getAppInfo().getSchemeInfo();
        String version = null;
        if (schemeInfo != null && (bdpLog = schemeInfo.getBdpLog()) != null) {
            objOpt = bdpLog.opt("trust_level");
        } else {
            objOpt = null;
        }
        if (objOpt instanceof Integer) {
            num = (Integer) objOpt;
        } else {
            num = null;
        }
        Event.Builder builder = Event.builder("mp_order_reminder_show", (BdpAppContext) aLambdaS81S1300000_11.l1, null, null);
        MetaInfo metaInfo = ((BdpAppContext) aLambdaS81S1300000_11.l1).getAppInfo().getMetaInfo();
        int iIntValue = 0;
        if (metaInfo != null && (trustExtra2 = metaInfo.trustExtra()) != null) {
            level = trustExtra2.getLevel();
        } else {
            level = 0;
        }
        builder.kv("mp_trust_level", Integer.valueOf(level));
        if (((DistrustUIType) aLambdaS81S1300000_11.l2) == DistrustUIType.STRONG_BOTTOM_TOAST) {
            i = 1;
        } else {
            i = 0;
        }
        builder.kv("reminder_level", Integer.valueOf(i));
        if (num != null) {
            iIntValue = num.intValue();
        }
        builder.kv("mp_order_trust_level", Integer.valueOf(iIntValue));
        builder.kv("page_template", aLambdaS81S1300000_11.s0);
        builder.kv("is_v3", Integer.valueOf(Intrinsics.areEqual((Boolean) aLambdaS81S1300000_11.l3, Boolean.TRUE) ? 1 : 0));
        MetaInfo metaInfo2 = ((BdpAppContext) aLambdaS81S1300000_11.l1).getAppInfo().getMetaInfo();
        if (metaInfo2 != null && (trustExtra = metaInfo2.trustExtra()) != null) {
            version = trustExtra.getVersion();
        }
        builder.kv("version", version);
        builder.flush();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS81S1300000_11 r19) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS81S1300000_11.invoke$8(kotlin.jvm.internal.ALambdaS81S1300000_11):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S1300000_11(BdpAppPreloadEntity bdpAppPreloadEntity, PreloadEntryType.PreloadApp preloadApp, Ref.BooleanRef booleanRef, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppPreloadEntity;
        this.l2 = preloadApp;
        this.l3 = booleanRef;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S1300000_11(JSONArray jSONArray, com.minigame.merge.miniapp.report.gametimeline.RouteIdData routeIdData, GameTimeline gameTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = jSONArray;
        this.l2 = routeIdData;
        this.l3 = gameTimeline;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS81S1300000_11(HashSet hashSet, HashSet<String> hashSet2, RouteIdData routeIdData, PageTimeline pageTimeline, String str) {
        super(0);
        this.$t = str;
        this.l1 = hashSet;
        this.l2 = hashSet2;
        this.l3 = routeIdData;
        this.s0 = pageTimeline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S1300000_11(JSONArray jSONArray, RouteIdData routeIdData, PageTimeline pageTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = jSONArray;
        this.l2 = routeIdData;
        this.l3 = pageTimeline;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S1300000_11(RouteIdData routeIdData, JSONObject jSONObject, PageTimeline pageTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = routeIdData;
        this.l1 = jSONObject;
        this.l3 = pageTimeline;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S1300000_11(com.minigame.merge.miniapp.report.gametimeline.RouteIdData routeIdData, JSONObject jSONObject, GameTimeline gameTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = routeIdData;
        this.l1 = jSONObject;
        this.l3 = gameTimeline;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S1300000_11(CpuUsageUtil.InstantCpuTimes instantCpuTimes, PerformanceEntity.MemoryInfo memoryInfo, PageTimeline pageTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = instantCpuTimes;
        this.l1 = memoryInfo;
        this.l3 = pageTimeline;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS81S1300000_11(GameLiveServiceImpl gameLiveServiceImpl, GameLiveServiceImpl gameLiveServiceImpl2, Function1<? super Integer, Unit> function1, String str, Boolean bool) {
        super(0);
        this.$t = bool;
        this.l3 = gameLiveServiceImpl;
        this.l2 = gameLiveServiceImpl2;
        this.s0 = function1;
        this.l1 = str;
    }
}
