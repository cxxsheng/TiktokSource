package kotlin.jvm.internal;

import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteIdData;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapp.view.webcore.PublishDataCount;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS2S1310100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j5;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1310100_11 aLambdaS2S1310100_11) throws JSONException {
        Set<Map.Entry> setEntrySet;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_fp");
        jSONObject.put("timestamp", aLambdaS2S1310100_11.j5);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        RouteIdData routeIdData = (RouteIdData) aLambdaS2S1310100_11.l2;
        boolean z = false;
        if (!routeIdData.curInForeground) {
            long j = routeIdData.lastChangeTimestamp;
            if (1 <= j && j < aLambdaS2S1310100_11.j5) {
                z = true;
            }
        }
        jSONObject2.put("in_background", z);
        jSONObject2.put("has_background", ((RouteIdData) aLambdaS2S1310100_11.l2).hasEnterBackground);
        if (aLambdaS2S1310100_11.z4) {
            jSONObject2.put("create_route_param_end", ((PageTimeline) aLambdaS2S1310100_11.l3).getCreateLaunchRouteParamTime());
            jSONObject2.put("setup_first_single", ((PageTimeline) aLambdaS2S1310100_11.l3).getSetUpFirstSingleTime());
        }
        Map map = (Map) aLambdaS2S1310100_11.l1;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
        }
        ((RouteIdData) aLambdaS2S1310100_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS2S1310100_11.l3).xPluginLoadResult(aLambdaS2S1310100_11.s0);
        ((PageTimeline) aLambdaS2S1310100_11.l3).flushEvent(aLambdaS2S1310100_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1310100_11 aLambdaS2S1310100_11) throws JSONException {
        long jLongValue;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_page_destroy");
        jSONObject.put("timestamp", aLambdaS2S1310100_11.j5);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("net_type", NetUtil.getNetType(((PageTimeline) aLambdaS2S1310100_11.l3).getAppContext().getApplicationContext()));
        long j = aLambdaS2S1310100_11.j5;
        Long l = ((RouteIdData) aLambdaS2S1310100_11.l2).renderViewReadyTimestamp;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = j;
        }
        jSONObject2.put("stay_duration", j - jLongValue);
        jSONObject2.put("has_attach_container", aLambdaS2S1310100_11.z4);
        PublishDataCount publishDataCount = (PublishDataCount) aLambdaS2S1310100_11.l1;
        if (publishDataCount != null) {
            jSONObject2.put("foregroundCount", publishDataCount.foregroundCount);
            jSONObject2.put("otherDataCount", publishDataCount.otherDataCount);
            jSONObject2.put("backgroundCount", publishDataCount.backgroundCount);
            jSONObject2.put("foregroundLcpCount", publishDataCount.foregroundLcpCount);
            jSONObject2.put("otherDataLcpCount", publishDataCount.otherDataLcpCount);
            jSONObject2.put("backgroundLcpCount", publishDataCount.backgroundLcpCount);
        }
        ((RouteIdData) aLambdaS2S1310100_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS2S1310100_11.l3).flushEvent(aLambdaS2S1310100_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1310100_11(long j, PageTimeline pageTimeline, RouteIdData routeIdData, boolean z, PublishDataCount publishDataCount, String str, int i) {
        super(0);
        this.$t = i;
        this.j5 = j;
        this.l3 = pageTimeline;
        this.l2 = routeIdData;
        this.z4 = z;
        this.l1 = publishDataCount;
        this.s0 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS2S1310100_11) (LINE:117702659) kotlin.jvm.internal.ALambdaS2S1310100_11.j5 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS2S1310100_11) (LINE:117702661) kotlin.jvm.internal.ALambdaS2S1310100_11.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS2S1310100_11, kotlin.jvm.internal.Lambda] */
    public ALambdaS2S1310100_11(long j, long j2, RouteIdData routeIdData, boolean z, PageTimeline pageTimeline, Map<String, ? extends Object> map, String str) {
        long j3;
        Object obj;
        lambda.$t = str;
        lambda.j5 = j3;
        lambda.l2 = obj;
        lambda.z4 = routeIdData;
        lambda.l3 = z;
        lambda.l1 = pageTimeline;
        lambda.s0 = map;
        ?? lambda = new Lambda(0);
    }
}
