package kotlin.jvm.internal;

import X.C687160Qqd;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS7S1010000_16 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S1010000_16 aLambdaS7S1010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("success", aLambdaS7S1010000_16.z1 ? 1 : 0);
        creativeMobEvent.appendParam("file_ext", aLambdaS7S1010000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S1010000_16 aLambdaS7S1010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_stream", aLambdaS7S1010000_16.z1 ? 1 : 0);
        creativeMobEvent.appendParam("music_id", aLambdaS7S1010000_16.s0);
        creativeMobEvent.appendParam("status", "finish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S1010000_16 aLambdaS7S1010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_stream", aLambdaS7S1010000_16.z1 ? 1 : 0);
        creativeMobEvent.appendParam("music_id", aLambdaS7S1010000_16.s0);
        creativeMobEvent.appendParam("status", "start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS7S1010000_16 aLambdaS7S1010000_16, Object obj) {
        C687160Qqd findTabByTagAndExecute = (C687160Qqd) obj;
        Intrinsics.checkNotNullParameter(findTabByTagAndExecute, "$this$findTabByTagAndExecute");
        if (aLambdaS7S1010000_16.z1) {
            findTabByTagAndExecute.L1(aLambdaS7S1010000_16.s0);
        } else {
            findTabByTagAndExecute.D1();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S1010000_16 aLambdaS7S1010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_method", aLambdaS7S1010000_16.s0), TuplesKt.to("is_result_page", String.valueOf(ScanMobHelper.LIZIZ)), TuplesKt.to("is_qr_code", String.valueOf(aLambdaS7S1010000_16.z1)), TuplesKt.to("enter_from", ScanMobHelper.LIZIZ()), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - ScanMobHelper.LIZJ)));
        mapMutableMapOf.put("tab_name", ScanMobHelper.LIZLLL());
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S1010000_16(boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S1010000_16(String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
    }
}
