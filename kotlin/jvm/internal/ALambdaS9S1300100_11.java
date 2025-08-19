package kotlin.jvm.internal;

import X.C0IZ6;
import X.C473820IbJ;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.gametimeline.RouteIdData;
import com.tt.miniapp.report.pagetimeline.CollectEndType;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.view.webcore.CodeCacheManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS9S1300100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1300100_11(long j, C473820IbJ c473820IbJ, RouteIdData routeIdData, GameTimeline gameTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.j4 = j;
        this.l1 = c473820IbJ;
        this.l2 = routeIdData;
        this.l3 = gameTimeline;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1300100_11(long j, ErrorCodeEvent errorCodeEvent, PageTimeline pageTimeline, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, String str, int i) {
        super(0);
        this.$t = i;
        this.j4 = j;
        this.l1 = errorCodeEvent;
        this.l3 = pageTimeline;
        this.l2 = routeIdData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1300100_11(long j, JSONObject jSONObject, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, PageTimeline pageTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.j4 = j;
        this.l1 = jSONObject;
        this.l2 = routeIdData;
        this.l3 = pageTimeline;
        this.s0 = str;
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
            case 15:
                return invoke$15(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "fe_api_invoke");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        JsonUtils.Companion.safePutAll(jSONObject2, (JSONObject) aLambdaS9S1300100_11.l2);
        ((RouteIdData) aLambdaS9S1300100_11.l1).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "fe_first_audio_load");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        JsonUtils.Companion.safePutAll(jSONObject2, (JSONObject) aLambdaS9S1300100_11.l1);
        ((RouteIdData) aLambdaS9S1300100_11.l2).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "fe_canvas_draw");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        JsonUtils.Companion.safePutAll(jSONObject2, (JSONObject) aLambdaS9S1300100_11.l1);
        ((RouteIdData) aLambdaS9S1300100_11.l2).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "fe_first_image_load");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        JsonUtils.Companion.safePutAll(jSONObject2, (JSONObject) aLambdaS9S1300100_11.l1);
        ((RouteIdData) aLambdaS9S1300100_11.l2).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "fe_js_load");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        JsonUtils.Companion.safePutAll(jSONObject2, (JSONObject) aLambdaS9S1300100_11.l1);
        ((RouteIdData) aLambdaS9S1300100_11.l2).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "fe_first_video_load");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        JsonUtils.Companion.safePutAll(jSONObject2, (JSONObject) aLambdaS9S1300100_11.l2);
        ((RouteIdData) aLambdaS9S1300100_11.l1).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_collect_end");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put(MiPushCommandMessage.KEY_REASON, CollectEndType.Error.INSTANCE.name);
        jSONObject2.put("sub_reason", ((ErrorCodeEvent) aLambdaS9S1300100_11.l1).getDetailMsg());
        jSONObject2.put("network_quality_info", ((PageTimeline) aLambdaS9S1300100_11.l3).getNetworkQuality());
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0, 0L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_feedback_result");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("first_feedback_item", ((JSONObject) aLambdaS9S1300100_11.l1).optString("first_feedback_item", ""));
        jSONObject2.put("second_feedback_item", ((JSONObject) aLambdaS9S1300100_11.l1).optString("second_feedback_item", ""));
        jSONObject2.put("feedback_id", ((JSONObject) aLambdaS9S1300100_11.l1).optLong("feedback_id", 0L));
        jSONObject2.put("result_type", ((JSONObject) aLambdaS9S1300100_11.l1).optString("result_type", ""));
        jSONObject.put("params", jSONObject2);
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_launch_fp");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("route_count", ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).launchRouteCount);
        jSONObject2.put("source_path", ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).routePath);
        jSONObject2.put("source_route_id", ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).routeId);
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l1).data.put(jSONObject);
        ((PageTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        String strOptString;
        int length = ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).data.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).data.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("name");
            } else {
                strOptString = null;
            }
            if (Intrinsics.areEqual(strOptString, "na_pagecontainer_info")) {
                ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).data.remove(i);
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_pagecontainer_info");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("records", ((Function0) aLambdaS9S1300100_11.l1).invoke());
        jSONObject.put("params", jSONObject2);
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_wv_timeline");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        List<String> webViewTimelineReportItems = CodeCacheManager.INSTANCE.getWebViewTimelineReportItems();
        JSONObject jSONObject3 = (JSONObject) aLambdaS9S1300100_11.l1;
        for (String str : webViewTimelineReportItems) {
            JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                jSONObject2.put(str, jSONObjectOptJSONObject);
            }
        }
        jSONObject.put("params", jSONObject2);
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_feedback_result");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("first_feedback_item", ((JSONObject) aLambdaS9S1300100_11.l1).optString("first_feedback_item", ""));
        jSONObject2.put("second_feedback_item", ((JSONObject) aLambdaS9S1300100_11.l1).optString("second_feedback_item", ""));
        jSONObject2.put("feedback_id", ((JSONObject) aLambdaS9S1300100_11.l1).optLong("feedback_id", 0L));
        jSONObject2.put("result_type", ((JSONObject) aLambdaS9S1300100_11.l1).optString("result_type", ""));
        jSONObject.put("params", jSONObject2);
        ((RouteIdData) aLambdaS9S1300100_11.l2).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS9S1300100_11 aLambdaS9S1300100_11) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "na_game_first_scene_info");
            jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("params", jSONObject2);
            jSONObject2.put("scene_name", ((C0IZ6) aLambdaS9S1300100_11.l2).LIZ);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject.put("common", jSONObject3);
            jSONObject3.put("scene_loading_ts", ((C0IZ6) aLambdaS9S1300100_11.l2).LIZIZ);
            jSONObject3.put("scene_before_launch_ts", ((C0IZ6) aLambdaS9S1300100_11.l2).LIZJ);
            jSONObject3.put("scene_after_launch_ts", ((C0IZ6) aLambdaS9S1300100_11.l2).LIZLLL);
            jSONObject3.put("scene_draw_ts", ((C0IZ6) aLambdaS9S1300100_11.l2).LJ);
            ((RouteIdData) aLambdaS9S1300100_11.l1).LJ.put(jSONObject);
            ((GameTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.rep1.gam53.GameTimeline$firstSceneEvent$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_blank_detection");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("is_blank", ((C473820IbJ) aLambdaS9S1300100_11.l1).LIZJ);
        jSONObject2.put("is_partial_blank", ((C473820IbJ) aLambdaS9S1300100_11.l1).LIZLLL);
        jSONObject2.put("screen_pic", ((C473820IbJ) aLambdaS9S1300100_11.l1).LJ);
        jSONObject2.put("screenshot_duration", ((C473820IbJ) aLambdaS9S1300100_11.l1).LJIIIIZZ);
        jSONObject2.put("detect_duration", ((C473820IbJ) aLambdaS9S1300100_11.l1).LJI);
        jSONObject2.put("partial_blank_detect_duration", ((C473820IbJ) aLambdaS9S1300100_11.l1).LJII);
        jSONObject2.put("upload_duration", ((C473820IbJ) aLambdaS9S1300100_11.l1).LJIIIZ);
        jSONObject2.put("total_duration", ((C473820IbJ) aLambdaS9S1300100_11.l1).LJIIJ);
        jSONObject2.put("blank_detect_error", ((C473820IbJ) aLambdaS9S1300100_11.l1).LJFF);
        String str = "success";
        if (((C473820IbJ) aLambdaS9S1300100_11.l1).LIZ) {
            obj = "success";
        } else {
            obj = "fail";
        }
        jSONObject2.put("result_type", obj);
        if (!((C473820IbJ) aLambdaS9S1300100_11.l1).LIZIZ) {
            str = "fail";
        }
        jSONObject2.put("partial_result_type", str);
        jSONObject2.put("blank_detect_error", ((C473820IbJ) aLambdaS9S1300100_11.l1).LJFF);
        jSONObject2.put("blank_scene", ((C473820IbJ) aLambdaS9S1300100_11.l1).LJIIJJI);
        ((RouteIdData) aLambdaS9S1300100_11.l2).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_wv_codecache_result");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("webview_js", ((HashMap) aLambdaS9S1300100_11.l1).get("webview.js"));
        jSONObject2.put("events_js", ((HashMap) aLambdaS9S1300100_11.l1).get("events.js"));
        jSONObject2.put("byted_yaw_js", ((HashMap) aLambdaS9S1300100_11.l1).get("byted-yaw.js"));
        jSONObject2.put("polyfills_js", ((HashMap) aLambdaS9S1300100_11.l1).get("polyfills.js"));
        jSONObject2.put("page_frame_js", ((HashMap) aLambdaS9S1300100_11.l1).get("page-frame.js"));
        jSONObject.put("params", jSONObject2);
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS9S1300100_11 aLambdaS9S1300100_11) throws JSONException {
        Object obj;
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_blank_detection");
        jSONObject.put("timestamp", aLambdaS9S1300100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("is_blank", ((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).isFullBlank());
        jSONObject2.put("is_partial_blank", ((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).isPartialBlank());
        jSONObject2.put("screen_pic", ((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).getImageUri());
        jSONObject2.put("screenshot_duration", ((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).getScreenshotDuration());
        jSONObject2.put("detect_duration", ((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).getDetectDuration());
        jSONObject2.put("partial_blank_detect_duration", ((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).getPartialBlankDetectDuration());
        jSONObject2.put("upload_duration", ((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).getUploadDuration());
        jSONObject2.put("total_duration", ((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).getTotalDuration());
        jSONObject2.put("blank_detect_error", ((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).getErrMsg());
        String str2 = "success";
        if (((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).isFullBlankSuccess()) {
            obj = "success";
        } else {
            obj = "fail";
        }
        jSONObject2.put("result_type", obj);
        if (!((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).isPartialBlankSuccess()) {
            str2 = "fail";
        }
        jSONObject2.put("partial_result_type", str2);
        jSONObject2.put("blank_detect_error", ((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).getErrMsg());
        if (((BlankViewUtil.DetectResult) aLambdaS9S1300100_11.l1).isCloseApp()) {
            str = "close";
        } else {
            str = "disappear";
        }
        jSONObject2.put("blank_scene", str);
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS9S1300100_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS9S1300100_11.l3).flushEvent(aLambdaS9S1300100_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1300100_11(long j, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData2, PageTimeline pageTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.j4 = j;
        this.l2 = routeIdData;
        this.l1 = routeIdData2;
        this.l3 = pageTimeline;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1300100_11(long j, C0IZ6 c0iz6, RouteIdData routeIdData, GameTimeline gameTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.j4 = j;
        this.l2 = c0iz6;
        this.l1 = routeIdData;
        this.l3 = gameTimeline;
        this.s0 = str;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS9S1300100_11(long r3, org.json.JSONObject r5, com.minigame.merge.miniapp.report.gametimeline.RouteIdData r6, com.minigame.merge.miniapp.report.gametimeline.GameTimeline r7, java.lang.String r8, int r9) {
        /*
            r2 = this;
            r2.$t = r9
            switch(r9) {
                case 1: goto L15;
                case 6: goto L15;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.j4 = r3
            r1.l1 = r5
            r1.l2 = r6
            r1.l3 = r7
            r1.s0 = r8
            r0 = 0
        L11:
            r1.<init>(r0)
            return
        L15:
            r1 = r2
            r1.j4 = r3
            r1.l2 = r5
            r1.l1 = r6
            r1.l3 = r7
            r1.s0 = r8
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS9S1300100_11.<init>(long, org.json.JSONObject, com.minigame.merge.miniapp.report.gametimeline.RouteIdData, com.minigame.merge.miniapp.report.gametimeline.GameTimeline, java.lang.String, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS9S1300100_11) (LINE:101056519) kotlin.jvm.internal.ALambdaS9S1300100_11.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS9S1300100_11(com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData2, long j, Function0<? extends JSONArray> function0, PageTimeline pageTimeline, String str) {
        Object obj;
        super(0);
        this.$t = str;
        this.l2 = routeIdData;
        this.j4 = routeIdData2;
        this.l1 = obj;
        this.l3 = function0;
        this.s0 = pageTimeline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1300100_11(long j, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, PageTimeline pageTimeline, String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.j4 = j;
        this.l2 = routeIdData;
        this.l3 = pageTimeline;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1300100_11(long j, BlankViewUtil.DetectResult detectResult, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, PageTimeline pageTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.j4 = j;
        this.l1 = detectResult;
        this.l2 = routeIdData;
        this.l3 = pageTimeline;
        this.s0 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS9S1300100_11) (LINE:101253123) kotlin.jvm.internal.ALambdaS9S1300100_11.j4 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS9S1300100_11) (LINE:101253125) kotlin.jvm.internal.ALambdaS9S1300100_11.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS9S1300100_11, kotlin.jvm.internal.Lambda] */
    public ALambdaS9S1300100_11(long j, long j2, HashMap<String, JSONObject> map, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, PageTimeline pageTimeline, String str) {
        long j3;
        Object obj;
        lambda.$t = str;
        lambda.j4 = j3;
        lambda.l1 = obj;
        lambda.l2 = map;
        lambda.l3 = routeIdData;
        lambda.s0 = pageTimeline;
        ?? lambda = new Lambda(0);
    }
}
