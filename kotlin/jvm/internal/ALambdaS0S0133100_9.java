package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S0133100_9 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public int i5;
    public int i6;
    public long j7;
    public Object l0;
    public boolean z1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0133100_9 aLambdaS0S0133100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", !aLambdaS0S0133100_9.z3 ? 1 : 0);
        creativeMobEvent.appendParam("duration", aLambdaS0S0133100_9.j7);
        creativeMobEvent.appendParam("is_preload", aLambdaS0S0133100_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("cursor", aLambdaS0S0133100_9.i5);
        creativeMobEvent.appendParam("count", aLambdaS0S0133100_9.i4);
        creativeMobEvent.appendParam("is_cache", aLambdaS0S0133100_9.z1 ? 1 : 0);
        creativeMobEvent.appendParam("sorting_position", aLambdaS0S0133100_9.i6);
        Integer num = (Integer) aLambdaS0S0133100_9.l0;
        if (num != null) {
            creativeMobEvent.appendParam("error_code", num.intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0133100_9 aLambdaS0S0133100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", !aLambdaS0S0133100_9.z3 ? 1 : 0);
        creativeMobEvent.appendParam("duration", aLambdaS0S0133100_9.j7);
        creativeMobEvent.appendParam("is_preload", aLambdaS0S0133100_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("cursor", aLambdaS0S0133100_9.i5);
        creativeMobEvent.appendParam("count", aLambdaS0S0133100_9.i4);
        creativeMobEvent.appendParam("is_cache", aLambdaS0S0133100_9.z1 ? 1 : 0);
        creativeMobEvent.appendParam("sorting_position", aLambdaS0S0133100_9.i6);
        Integer num = (Integer) aLambdaS0S0133100_9.l0;
        if (num != null) {
            creativeMobEvent.appendParam("error_code", num.intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0133100_9 aLambdaS0S0133100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", !aLambdaS0S0133100_9.z3 ? 1 : 0);
        creativeMobEvent.appendParam("duration", aLambdaS0S0133100_9.j7);
        creativeMobEvent.appendParam("is_preload", aLambdaS0S0133100_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("cursor", aLambdaS0S0133100_9.i5);
        creativeMobEvent.appendParam("count", aLambdaS0S0133100_9.i4);
        creativeMobEvent.appendParam("is_cache", aLambdaS0S0133100_9.z1 ? 1 : 0);
        creativeMobEvent.appendParam("sorting_position", aLambdaS0S0133100_9.i6);
        Integer num = (Integer) aLambdaS0S0133100_9.l0;
        if (num != null) {
            creativeMobEvent.appendParam("error_code", num.intValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0133100_9(boolean z, long j, boolean z2, int i, int i2, boolean z3, int i3, Integer num, int i4) {
        super(1);
        this.$t = i4;
        this.z3 = z;
        this.j7 = j;
        this.z2 = z2;
        this.i5 = i;
        this.i4 = i2;
        this.z1 = z3;
        this.i6 = i3;
        this.l0 = num;
    }
}
