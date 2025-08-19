package kotlin.jvm.internal;

import X.C0IZ5;
import X.C0IZ6;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.gametimeline.RouteIdData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS15S1200100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S1200100_11 aLambdaS15S1200100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_fp");
        LoadStateManager loadStateManager = (LoadStateManager) ((GameTimeline) aLambdaS15S1200100_11.l2).getAppContext().getService(LoadStateManager.class);
        jSONObject.put("timestamp", aLambdaS15S1200100_11.j3);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        RouteIdData routeIdData = (RouteIdData) aLambdaS15S1200100_11.l1;
        boolean z = false;
        if (!routeIdData.LJIIJJI) {
            long j = routeIdData.LJIIL;
            if (1 <= j && j < aLambdaS15S1200100_11.j3) {
                z = true;
            }
        }
        jSONObject2.put("in_background", z);
        jSONObject2.put("has_background", ((RouteIdData) aLambdaS15S1200100_11.l1).LJIILIIL);
        jSONObject2.put("render_type", loadStateManager.getRenderType());
        ((RouteIdData) aLambdaS15S1200100_11.l1).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS15S1200100_11.l2).flushEvent(aLambdaS15S1200100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S1200100_11 aLambdaS15S1200100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_pkg_load_begin");
        jSONObject.put("timestamp", aLambdaS15S1200100_11.j3);
        ((RouteIdData) aLambdaS15S1200100_11.l1).LJ.put(jSONObject);
        if (((GameTimeline) aLambdaS15S1200100_11.l2).isPerformanceTest()) {
            ((RemoteDebugManager) ((GameTimeline) aLambdaS15S1200100_11.l2).getAppContext().getService(RemoteDebugManager.class)).sendPerformanceData(aLambdaS15S1200100_11.s0, "na_pkg_load_begin", aLambdaS15S1200100_11.j3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S1200100_11 aLambdaS15S1200100_11) throws JSONException {
        String str;
        int i;
        int i2;
        long j;
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", "na_interactive_ready_jsc");
            jSONObject2.put("timestamp", aLambdaS15S1200100_11.j3);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject2.put("params", jSONObject3);
            C0IZ5 c0iz5 = ((GameTimeline) aLambdaS15S1200100_11.l2).mFeInteractiveData;
            if (c0iz5 == null || (str = c0iz5.LIZIZ) == null) {
                str = "";
            }
            jSONObject3.put("trigger_scene", str);
            C0IZ5 c0iz52 = ((GameTimeline) aLambdaS15S1200100_11.l2).mFeInteractiveData;
            if (c0iz52 != null) {
                i = c0iz52.LIZJ;
            } else {
                i = 0;
            }
            jSONObject3.put("touch_count", i);
            C0IZ5 c0iz53 = ((GameTimeline) aLambdaS15S1200100_11.l2).mFeInteractiveData;
            if (c0iz53 != null) {
                i2 = c0iz53.LIZLLL;
            } else {
                i2 = 0;
            }
            jSONObject3.put("task_count", i2);
            C0IZ5 c0iz54 = ((GameTimeline) aLambdaS15S1200100_11.l2).mFeInteractiveData;
            long j2 = 0;
            if (c0iz54 != null) {
                j = c0iz54.LJ;
            } else {
                j = 0;
            }
            jSONObject3.put("trigger_timeStamp", j);
            C0IZ5 c0iz55 = ((GameTimeline) aLambdaS15S1200100_11.l2).mFeInteractiveData;
            if (c0iz55 != null) {
                j2 = c0iz55.LJFF;
            }
            jSONObject3.put("last_task_timeStamp", j2);
            C0IZ5 c0iz56 = ((GameTimeline) aLambdaS15S1200100_11.l2).mFeInteractiveData;
            if (c0iz56 != null && (jSONObject = c0iz56.LJI) != null) {
                JsonUtils.Companion.safePutAll(jSONObject3, jSONObject);
            }
            ((RouteIdData) aLambdaS15S1200100_11.l1).LJ.put(jSONObject2);
            ((GameTimeline) aLambdaS15S1200100_11.l2).flushEvent(aLambdaS15S1200100_11.s0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.gam53.GameTimeline$jscInteractiveReady$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("GameTimeline", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS15S1200100_11 aLambdaS15S1200100_11) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "na_game_top_scene_info");
            jSONObject.put("timestamp", aLambdaS15S1200100_11.j3);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("params", jSONObject2);
            JSONArray jSONArray = new JSONArray();
            jSONObject2.put("loaded_scene_info", jSONArray);
            GameTimeline gameTimeline = (GameTimeline) aLambdaS15S1200100_11.l2;
            synchronized (gameTimeline.mSceneEventDataMap) {
                Iterator<Map.Entry<String, C0IZ6>> it = gameTimeline.mSceneEventDataMap.entrySet().iterator();
                while (it.hasNext()) {
                    C0IZ6 value = it.next().getValue();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("scene_name", value.LIZ);
                    jSONObject3.put("scene_loading_ts", value.LIZIZ);
                    jSONObject3.put("scene_before_launch_ts", value.LIZJ);
                    jSONObject3.put("scene_after_launch_ts", value.LIZLLL);
                    jSONObject3.put("scene_draw_ts", value.LJ);
                    jSONArray.put(jSONObject3);
                }
            }
            ((RouteIdData) aLambdaS15S1200100_11.l1).LJ.put(jSONObject);
            ((GameTimeline) aLambdaS15S1200100_11.l2).flushEvent(aLambdaS15S1200100_11.s0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.rep1.gam53.GameTimeline$reportTopSceneEvent$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS15S1200100_11 aLambdaS15S1200100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_page_stay");
        jSONObject.put("timestamp", aLambdaS15S1200100_11.j3);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("common", jSONObject2);
        jSONObject2.put("na_page_pause_count", ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS15S1200100_11.l1).pauseCount);
        jSONObject2.put("na_page_stay_duration", ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS15S1200100_11.l1).stayDuration);
        jSONObject2.put("na_mp_stay_duration", ((PageTimeline) aLambdaS15S1200100_11.l2).getMpStayDuration());
        jSONObject2.put("na_first_pause_time", ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS15S1200100_11.l1).firstPauseTime);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject.put("params", jSONObject3);
        jSONObject3.put("first_pause_time", ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS15S1200100_11.l1).firstPauseTime);
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS15S1200100_11.l1).data.put(jSONObject);
        ((PageTimeline) aLambdaS15S1200100_11.l2).flushEvent(aLambdaS15S1200100_11.s0, PageSessionHandleDelay.DEFAULT, false);
        ((PageTimeline) aLambdaS15S1200100_11.l2).xPluginLoadResult(aLambdaS15S1200100_11.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1200100_11(GameTimeline gameTimeline, long j, RouteIdData routeIdData, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = gameTimeline;
        this.j3 = j;
        this.l1 = routeIdData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1200100_11(long j, GameTimeline gameTimeline, RouteIdData routeIdData, String str, int i) {
        super(0);
        this.$t = i;
        this.j3 = j;
        this.l2 = gameTimeline;
        this.l1 = routeIdData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1200100_11(long j, RouteIdData routeIdData, GameTimeline gameTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.j3 = j;
        this.l1 = routeIdData;
        this.l2 = gameTimeline;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1200100_11(long j, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, PageTimeline pageTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.j3 = j;
        this.l1 = routeIdData;
        this.l2 = pageTimeline;
        this.s0 = str;
    }
}
