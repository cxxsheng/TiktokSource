package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS2S2000100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2000100_16 aLambdaS2S2000100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS2S2000100_16.j2);
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS2S2000100_16.s1);
        creativeMobEvent.appendParam("enter_from", aLambdaS2S2000100_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2000100_16 aLambdaS2S2000100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS2S2000100_16.j2);
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS2S2000100_16.s1);
        creativeMobEvent.appendParam("enter_from", aLambdaS2S2000100_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S2000100_16 aLambdaS2S2000100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS2S2000100_16.j2);
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS2S2000100_16.s1);
        creativeMobEvent.appendParam("enter_from", aLambdaS2S2000100_16.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2000100_16(long j, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.s1 = str;
        this.s0 = str2;
    }
}
