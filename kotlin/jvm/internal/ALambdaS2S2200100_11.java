package kotlin.jvm.internal;

import android.app.Activity;
import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.gametimeline.RouteIdData;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS2S2200100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public Object l2;
    public Object l3;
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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2200100_11 aLambdaS2S2200100_11) {
        ToastManager toastManager = ((BasicUiService) aLambdaS2S2200100_11.l3).getToastManager();
        Context applicationContext = (Activity) aLambdaS2S2200100_11.l2;
        if (applicationContext == null) {
            applicationContext = ((BasicUiService) aLambdaS2S2200100_11.l3).getAppContext().getApplicationContext();
        }
        toastManager.showToast(applicationContext, aLambdaS2S2200100_11.s1, aLambdaS2S2200100_11.j4, aLambdaS2S2200100_11.s0, ((BasicUiService) aLambdaS2S2200100_11.l3).getContainerView());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S2200100_11 aLambdaS2S2200100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_first_exit");
        jSONObject.put("timestamp", aLambdaS2S2200100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("exit_reason", aLambdaS2S2200100_11.s0);
        ((RouteIdData) aLambdaS2S2200100_11.l2).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS2S2200100_11.l3).flushEvent(aLambdaS2S2200100_11.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S2200100_11 aLambdaS2S2200100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_popup_first");
        jSONObject.put("timestamp", aLambdaS2S2200100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("type", aLambdaS2S2200100_11.s0);
        ((RouteIdData) aLambdaS2S2200100_11.l2).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS2S2200100_11.l3).flushEvent(aLambdaS2S2200100_11.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS2S2200100_11 aLambdaS2S2200100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_popup_first");
        jSONObject.put("timestamp", aLambdaS2S2200100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("type", aLambdaS2S2200100_11.s0);
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS2S2200100_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS2S2200100_11.l3).flushEvent(aLambdaS2S2200100_11.s1, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS2S2200100_11 aLambdaS2S2200100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_page_shield");
        jSONObject.put("timestamp", aLambdaS2S2200100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("shield_type", aLambdaS2S2200100_11.s1);
        jSONObject.put("params", jSONObject2);
        ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS2S2200100_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS2S2200100_11.l3).flushEvent(aLambdaS2S2200100_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2200100_11 aLambdaS2S2200100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_collect_end");
        jSONObject.put("timestamp", aLambdaS2S2200100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put(MiPushCommandMessage.KEY_REASON, "not_ready");
        jSONObject2.put("sub_reason", aLambdaS2S2200100_11.s1);
        jSONObject2.put("network_quality_info", ((GameTimeline) aLambdaS2S2200100_11.l3).getNetworkQuality());
        ((RouteIdData) aLambdaS2S2200100_11.l2).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS2S2200100_11.l3).flushEvent(aLambdaS2S2200100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S2200100_11 aLambdaS2S2200100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_game_close");
        jSONObject.put("timestamp", aLambdaS2S2200100_11.j4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("net_type", NetUtil.getNetType(((GameTimeline) aLambdaS2S2200100_11.l3).getAppContext().getApplicationContext()));
        jSONObject2.put("close_reason", aLambdaS2S2200100_11.s0);
        if (((GameTimeline) aLambdaS2S2200100_11.l3).mStutterInfo.length() > 0) {
            jSONObject2.put("stutter_info", ((GameTimeline) aLambdaS2S2200100_11.l3).mStutterInfo);
        }
        ((RouteIdData) aLambdaS2S2200100_11.l2).LJ.put(jSONObject);
        ((GameTimeline) aLambdaS2S2200100_11.l3).flushEvent(aLambdaS2S2200100_11.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS2S2200100_11 aLambdaS2S2200100_11) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "na_interactive_ready");
            jSONObject.put("timestamp", aLambdaS2S2200100_11.j4);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("params", jSONObject2);
            jSONObject2.put("trigger_scene", aLambdaS2S2200100_11.s1);
            ((RouteIdData) aLambdaS2S2200100_11.l2).LJ.put(jSONObject);
            ((GameTimeline) aLambdaS2S2200100_11.l3).flushEvent(aLambdaS2S2200100_11.s0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.gam53.GameTimeline$naInteractiveReady$4", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("GameTimeline", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2200100_11(long j, String str, GameTimeline gameTimeline, RouteIdData routeIdData, String str2, int i) {
        super(0);
        this.$t = i;
        this.j4 = j;
        this.s1 = str;
        this.l3 = gameTimeline;
        this.l2 = routeIdData;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2200100_11(long j, GameTimeline gameTimeline, String str, RouteIdData routeIdData, String str2, int i) {
        super(0);
        this.$t = i;
        this.j4 = j;
        this.l3 = gameTimeline;
        this.s0 = str;
        this.l2 = routeIdData;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2200100_11(BasicUiService basicUiService, Activity activity, String str, long j, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = basicUiService;
        this.l2 = activity;
        this.s1 = str;
        this.j4 = j;
        this.s0 = str2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS2S2200100_11(long r3, java.lang.String r5, com.minigame.merge.miniapp.report.gametimeline.RouteIdData r6, com.minigame.merge.miniapp.report.gametimeline.GameTimeline r7, java.lang.String r8, int r9) {
        /*
            r2 = this;
            r2.$t = r9
            switch(r9) {
                case 2: goto L15;
                case 3: goto L15;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.j4 = r3
            r1.s1 = r5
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
            r1.s0 = r5
            r1.l2 = r6
            r1.l3 = r7
            r1.s1 = r8
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S2200100_11.<init>(long, java.lang.String, com.minigame.merge.miniapp.report.gametimeline.RouteIdData, com.minigame.merge.miniapp.report.gametimeline.GameTimeline, java.lang.String, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS2S2200100_11(long r3, java.lang.String r5, com.tt.miniapp.report.pagetimeline.RouteIdData r6, com.tt.miniapp.report.pagetimeline.PageTimeline r7, java.lang.String r8, int r9) {
        /*
            r2 = this;
            r2.$t = r9
            int r9 = 6 - r9
            if (r9 == 0) goto L16
            r1 = r2
            r1.j4 = r3
            r1.s1 = r5
            r1.l2 = r6
            r1.l3 = r7
            r1.s0 = r8
            r0 = 0
        L12:
            r1.<init>(r0)
            return
        L16:
            r1 = r2
            r1.j4 = r3
            r1.s0 = r5
            r1.l2 = r6
            r1.l3 = r7
            r1.s1 = r8
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S2200100_11.<init>(long, java.lang.String, com.tt.miniapp.report.pagetimeline.RouteIdData, com.tt.miniapp.report.pagetimeline.PageTimeline, java.lang.String, int):void");
    }
}
