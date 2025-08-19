package kotlin.jvm.internal;

import X.C472600IYl;
import X.C482270Iow;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.gametimeline.RouteIdData;
import com.tt.miniapp.report.pagetimeline.CollectEndType;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.PerfCollector;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS0S2300100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j5;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2300100_11 aLambdaS0S2300100_11) {
        String appId;
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_interact_preload_result", (BdpAppContext) aLambdaS0S2300100_11.l2, (SchemaInfo) aLambdaS0S2300100_11.l4, null, C482270Iow.LIZ);
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS0S2300100_11.l4;
        if (schemaInfo != null) {
            appId = schemaInfo.getAppId();
        } else {
            appId = null;
        }
        builder.kv("mp_id", appId);
        builder.kv("result_type", aLambdaS0S2300100_11.s1);
        builder.kv("error_msg", aLambdaS0S2300100_11.s0);
        builder.kv("duration", Long.valueOf(aLambdaS0S2300100_11.j5));
        Map map = (Map) aLambdaS0S2300100_11.l3;
        if (map != null) {
            builder.kv(Scene.SCENE_SERVICE, map.get(Scene.SCENE_SERVICE));
            builder.kv("launch_from", ((Map) aLambdaS0S2300100_11.l3).get("launch_from"));
            builder.kv("location", ((Map) aLambdaS0S2300100_11.l3).get("location"));
            builder.addKVJsonObject(C472600IYl.LJII((Map) aLambdaS0S2300100_11.l3));
        }
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2300100_11 aLambdaS0S2300100_11) {
        JSONObject jSONObject = new JSONObject();
        long j = aLambdaS0S2300100_11.j5;
        GamePerfCollector gamePerfCollector = (GamePerfCollector) aLambdaS0S2300100_11.l2;
        String str = aLambdaS0S2300100_11.s1;
        String str2 = aLambdaS0S2300100_11.s0;
        try {
            jSONObject.put("name", "na_rt_perf");
            jSONObject.put("timestamp", j);
            JSONObject jSONObject2 = new JSONObject();
            gamePerfCollector.collectPerfData(str, jSONObject2, j, str2);
            Result.m1866constructorimpl(jSONObject.put("params", jSONObject2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.rep1.gam53.GameTimeline$runtimePerfEvent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ((RouteIdData) aLambdaS0S2300100_11.l3).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS0S2300100_11.l4).flushEvent(aLambdaS0S2300100_11.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S2300100_11 aLambdaS0S2300100_11) throws JSONException {
        RenderType renderType;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_collect_end");
        jSONObject.put("timestamp", aLambdaS0S2300100_11.j5);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put(MiPushCommandMessage.KEY_REASON, CollectEndType.NotReady.INSTANCE.name);
        jSONObject2.put("sub_reason", aLambdaS0S2300100_11.s1);
        com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData = (com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS0S2300100_11.l3;
        if (routeIdData != null && (renderType = routeIdData.renderType) != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject.put("common", jSONObject3);
            jSONObject3.put("na_render_type", renderType.getReportName());
        }
        jSONObject2.put("network_quality_info", ((PageTimeline) aLambdaS0S2300100_11.l4).getNetworkQuality());
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS0S2300100_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS0S2300100_11.l4).flushEvent(aLambdaS0S2300100_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S2300100_11 aLambdaS0S2300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_rt_perf");
        jSONObject.put("timestamp", aLambdaS0S2300100_11.j5);
        JSONObject jSONObject2 = new JSONObject();
        ((PerfCollector) aLambdaS0S2300100_11.l2).collectPerfData(aLambdaS0S2300100_11.s1, jSONObject2, aLambdaS0S2300100_11.j5, aLambdaS0S2300100_11.s0);
        jSONObject.put("params", jSONObject2);
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS0S2300100_11.l3).data.put(jSONObject);
        ((PageTimeline) aLambdaS0S2300100_11.l4).flushEvent(aLambdaS0S2300100_11.s1, 500L, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2300100_11(RouteIdData routeIdData, GameTimeline gameTimeline, String str, long j, GamePerfCollector gamePerfCollector, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = routeIdData;
        this.l4 = gameTimeline;
        this.s1 = str;
        this.j5 = j;
        this.l2 = gamePerfCollector;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2300100_11(long j, PerfCollector perfCollector, String str, String str2, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, PageTimeline pageTimeline, int i) {
        super(0);
        this.$t = i;
        this.j5 = j;
        this.l2 = perfCollector;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = routeIdData;
        this.l4 = pageTimeline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2300100_11(long j, String str, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, PageTimeline pageTimeline, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData2, String str2, int i) {
        super(0);
        this.$t = i;
        this.j5 = j;
        this.s1 = str;
        this.l3 = routeIdData;
        this.l4 = pageTimeline;
        this.l2 = routeIdData2;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x000d: IPUT (r9 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S2300100_11) (LINE:117833741) kotlin.jvm.internal.ALambdaS0S2300100_11.l3 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S2300100_11(BdpAppContext bdpAppContext, BdpAppContext bdpAppContext2, SchemaInfo schemaInfo, String str, String str2, long j, Map<String, String> map) {
        Object obj;
        super(0);
        this.$t = map;
        this.l2 = bdpAppContext;
        this.l4 = bdpAppContext2;
        this.s1 = schemaInfo;
        this.s0 = str;
        this.j5 = str2;
        this.l3 = obj;
    }
}
