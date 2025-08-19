package kotlin.jvm.internal;

import X.C0RGI;
import X.C2318591FiY;
import X.C687760Qrb;
import X.InterfaceC705870Rfi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class ALambdaS7S1000100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S1000100_16 aLambdaS7S1000100_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.step(aLambdaS7S1000100_16.s0, Long.valueOf(aLambdaS7S1000100_16.j1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S1000100_16 aLambdaS7S1000100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("action_name", aLambdaS7S1000100_16.s0);
        creativeMobEvent.appendParam("react_duration", aLambdaS7S1000100_16.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S1000100_16 aLambdaS7S1000100_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str2 = aLambdaS7S1000100_16.s0;
        if (C687760Qrb.LIZLLL(str2)) {
            str = "fast_shoot";
        } else if (C687760Qrb.LJ(str2)) {
            str = "multi_video_record";
        } else {
            str = "unknown";
        }
        creativeMobEvent.appendParam("record_type", str);
        creativeMobEvent.appendParam("duration", aLambdaS7S1000100_16.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S1000100_16 aLambdaS7S1000100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", ScanMobHelper.LIZIZ()), TuplesKt.to("duration", String.valueOf(aLambdaS7S1000100_16.j1 - ScanMobHelper.LJ)), TuplesKt.to("shoot_way", "reality"), TuplesKt.to("creation_id", ScanMobHelper.LJFF));
        String str = aLambdaS7S1000100_16.s0;
        mapMutableMapOf.putAll(C2318591FiY.LIZLLL(C2318591FiY.LIZIZ()));
        if (str != null) {
            mapMutableMapOf.put("tab_name", str);
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS7S1000100_16 aLambdaS7S1000100_16, Object obj) {
        C0RGI data = (C0RGI) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        int i = !data.LJ ? 1 : 0;
        long j = aLambdaS7S1000100_16.j1;
        String str = aLambdaS7S1000100_16.s0;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", System.currentTimeMillis() - j);
            jSONObject.put("effectId", str);
            jSONObject.put("type", -1);
            jSONObject.put("errorCodeRecommend", data.LIZJ);
            jSONObject.put("errorCodeWeak", data.LIZLLL);
            TerminalMonitor.monitorStatusRate("effect_recommend_music_duration", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.rec1.cho.rec2.RecommendMusicStickerHandler$requestMusic$monitor$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S1000100_16(String str, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S1000100_16(long j, String str, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.s0 = str;
    }
}
