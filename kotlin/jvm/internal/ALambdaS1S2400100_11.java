package kotlin.jvm.internal;

import X.C0IZJ;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.gametimeline.RouteIdData;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.cloud.CallContainerService;
import com.tt.miniapp.event.ApiInvokeDurMetric;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JscLoadFileStatistics;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS1S2400100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j6;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2400100_11 aLambdaS1S2400100_11) throws JSONException {
        JscLoadFileStatistics jscLoadFileStatistics;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_collect_end");
        jSONObject.put("timestamp", aLambdaS1S2400100_11.j6);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put(MiPushCommandMessage.KEY_REASON, ((C0IZJ) aLambdaS1S2400100_11.l3).LIZ);
        jSONObject2.put("sub_reason", aLambdaS1S2400100_11.s1);
        JsRuntime jsRuntime = (JsRuntime) aLambdaS1S2400100_11.l2;
        if (jsRuntime != null && (jscLoadFileStatistics = jsRuntime.fileStatistics) != null) {
            jscLoadFileStatistics.calcToParams(jSONObject2);
        }
        jSONObject2.put("network_quality_info", ((GameTimeline) aLambdaS1S2400100_11.l5).getNetworkQuality());
        ((RouteIdData) aLambdaS1S2400100_11.l4).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS1S2400100_11.l5).flushEvent(aLambdaS1S2400100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2400100_11 aLambdaS1S2400100_11) throws JSONException {
        JSONObject jSONObject;
        String strOptString;
        JSONObject lcpImagePrefetchStatus;
        Iterator<String> itKeys;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("name", "na_launch_lcp");
        jSONObject2.put("timestamp", aLambdaS1S2400100_11.j6);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject2.put("params", jSONObject3);
        jSONObject3.put("route_count", ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS1S2400100_11.l4).launchRouteCount);
        jSONObject3.put("source_path", ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS1S2400100_11.l4).routePath);
        jSONObject3.put("source_route_id", ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS1S2400100_11.l4).routeId);
        jSONObject3.put("trigger_scene", aLambdaS1S2400100_11.s1);
        JSONObject jSONObject4 = (JSONObject) aLambdaS1S2400100_11.l2;
        if (jSONObject4 != null && (itKeys = jSONObject4.keys()) != null) {
            JSONObject jSONObject5 = (JSONObject) aLambdaS1S2400100_11.l2;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (Intrinsics.areEqual(next, "duration") && (jSONObject5.opt(next) instanceof Number)) {
                    Object objOpt = jSONObject5.opt(next);
                    Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type kotlin.Number");
                    jSONObject3.put(next, ((Number) objOpt).intValue());
                } else {
                    jSONObject3.put(next, jSONObject5.opt(next));
                }
            }
        }
        ((CallContainerService) ((PageTimeline) aLambdaS1S2400100_11.l5).getAppContext().getService(CallContainerService.class)).fillJSONObject(jSONObject3);
        ApiInvokeDurMetric apiInvokeDurMetric = ApiInvokeDurMetric.INSTANCE;
        apiInvokeDurMetric.markCollectEnd(((PageTimeline) aLambdaS1S2400100_11.l5).getAppContext());
        ApiInvokeDurMetric.ApiInvokeCalcResult apiInvokeCalcResultCalcTopApiInvokeList = apiInvokeDurMetric.calcTopApiInvokeList(((PageTimeline) aLambdaS1S2400100_11.l5).getAppContext(), aLambdaS1S2400100_11.j6, 5);
        if (apiInvokeCalcResultCalcTopApiInvokeList != null) {
            PageTimeline pageTimeline = (PageTimeline) aLambdaS1S2400100_11.l5;
            long j = 1000000;
            jSONObject3.put("jsc_async_api_parse_param_dur", apiInvokeCalcResultCalcTopApiInvokeList.getJscAsyncApiParseParamDur().get() / j);
            jSONObject3.put("jsc_async_api_handle_dur", apiInvokeCalcResultCalcTopApiInvokeList.getJscAsyncApiHandleDur().get() / j);
            jSONObject3.put("web_async_api_parse_param_dur", apiInvokeCalcResultCalcTopApiInvokeList.getWebAsyncApiParseParamDur().get() / j);
            jSONObject3.put("web_async_api_handle_dur", apiInvokeCalcResultCalcTopApiInvokeList.getWebAsyncApiHandleDur().get() / j);
            jSONObject3.put("sync_api_times", apiInvokeCalcResultCalcTopApiInvokeList.getSyncApiTimes());
            jSONObject3.put("sync_api_dur_sum", apiInvokeCalcResultCalcTopApiInvokeList.getSyncApiDurSum());
            jSONObject3.put("async_api_times", apiInvokeCalcResultCalcTopApiInvokeList.getAsyncApiTimes());
            jSONObject3.put("async_api_dur_sum", apiInvokeCalcResultCalcTopApiInvokeList.getAsyncApiDurSum());
            pageTimeline.putTopLaunchApiList$miniapp_basic_release(jSONObject3, "launch_sync_api_list", apiInvokeCalcResultCalcTopApiInvokeList.getTopSyncApiList());
            pageTimeline.putTopLaunchApiList$miniapp_basic_release(jSONObject3, "launch_async_api_list", apiInvokeCalcResultCalcTopApiInvokeList.getTopAsyncApiList());
        }
        JSONObject jSONObject6 = (JSONObject) aLambdaS1S2400100_11.l2;
        if (((jSONObject6 != null && (strOptString = jSONObject6.optString("image_url", null)) != null) || ((jSONObject = (JSONObject) aLambdaS1S2400100_11.l2) != null && (strOptString = jSONObject.optString("video_poster", null)) != null)) && (lcpImagePrefetchStatus = WebImageCachePool.getLcpImagePrefetchStatus(((PageTimeline) aLambdaS1S2400100_11.l5).getAppContext(), strOptString)) != null) {
            Iterator<String> itKeys2 = lcpImagePrefetchStatus.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "status.keys()");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                jSONObject3.put(next2, lcpImagePrefetchStatus.opt(next2));
            }
        }
        if (Intrinsics.areEqual(((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS1S2400100_11.l3).routeType, RouteType.ColdBoot.INSTANCE)) {
            JSONObject prefetchStatistics = ((CpRequestService) ((PageTimeline) aLambdaS1S2400100_11.l5).getAppContext().getService(CpRequestService.class)).getPrefetchStatistics(aLambdaS1S2400100_11.j6);
            if (prefetchStatistics != null) {
                jSONObject3.put("worker_prefetch_request", prefetchStatistics);
            }
            JSONObject prefetchStatistics2 = WebImageCachePool.getPrefetchStatistics(((PageTimeline) aLambdaS1S2400100_11.l5).getAppContext(), aLambdaS1S2400100_11.j6);
            if (prefetchStatistics2 != null) {
                jSONObject3.put("worker_prefetch_images", prefetchStatistics2);
            }
        }
        Long l = ((WebViewManager) ((PageTimeline) aLambdaS1S2400100_11.l5).getAppContext().getService(WebViewManager.class)).publishBulletDurationUs;
        Intrinsics.checkNotNullExpressionValue(l, "appContext.getService(We…).publishBulletDurationUs");
        jSONObject3.put("publish_bullet_duration_us", l.longValue());
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS1S2400100_11.l3).data.put(jSONObject2);
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS1S2400100_11.l3).hasReportLaunchLcp = true;
        ((PageTimeline) aLambdaS1S2400100_11.l5).flushEvent(aLambdaS1S2400100_11.s0, 0L, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2400100_11(long j, C0IZJ c0izj, String str, JsRuntime jsRuntime, GameTimeline gameTimeline, RouteIdData routeIdData, String str2, int i) {
        super(0);
        this.$t = i;
        this.j6 = j;
        this.l3 = c0izj;
        this.s1 = str;
        this.l2 = jsRuntime;
        this.l5 = gameTimeline;
        this.l4 = routeIdData;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2400100_11(long j, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, String str, JSONObject jSONObject, PageTimeline pageTimeline, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData2, String str2, int i) {
        super(0);
        this.$t = i;
        this.j6 = j;
        this.l4 = routeIdData;
        this.s1 = str;
        this.l2 = jSONObject;
        this.l5 = pageTimeline;
        this.l3 = routeIdData2;
        this.s0 = str2;
    }
}
