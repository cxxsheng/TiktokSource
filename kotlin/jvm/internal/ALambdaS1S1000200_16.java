package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS1S1000200_16 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1000200_16 aLambdaS1S1000200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS1S1000200_16.j1 - aLambdaS1S1000200_16.j2);
        creativeMobEvent.appendParam("ts_start", aLambdaS1S1000200_16.j2);
        creativeMobEvent.appendParam("ts_end", aLambdaS1S1000200_16.j1);
        creativeMobEvent.appendParam("type", aLambdaS1S1000200_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1000200_16 aLambdaS1S1000200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS1S1000200_16.j1 - aLambdaS1S1000200_16.j2);
        creativeMobEvent.appendParam("ts_start", aLambdaS1S1000200_16.j2);
        creativeMobEvent.appendParam("ts_end", aLambdaS1S1000200_16.j1);
        creativeMobEvent.appendParam("type", aLambdaS1S1000200_16.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1000200_16(long j, long j2, String str, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.j2 = j2;
        this.s0 = str;
    }
}
