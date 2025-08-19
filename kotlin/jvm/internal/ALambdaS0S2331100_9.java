package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S2331100_9 extends Lambda implements Function1 {
    public final int $t;
    public int i8;
    public long j9;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public boolean z5;
    public boolean z6;
    public boolean z7;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2331100_9 aLambdaS0S2331100_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS0S2331100_9.j9;
        Integer num = (Integer) aLambdaS0S2331100_9.l3;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        creativeMobEvent.appendParam("status_code", iIntValue);
        creativeMobEvent.appendParam("sticker_id", aLambdaS0S2331100_9.s1);
        creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
        creativeMobEvent.appendParam("task_status", (Integer) aLambdaS0S2331100_9.l4);
        creativeMobEvent.appendParam("waiting_minutes", aLambdaS0S2331100_9.i8);
        creativeMobEvent.appendParam("is_create_role", aLambdaS0S2331100_9.z5 ? 1 : 0);
        creativeMobEvent.appendParam("delete_old_model", Intrinsics.areEqual((Boolean) aLambdaS0S2331100_9.l2, Boolean.TRUE) ? 1 : 0);
        creativeMobEvent.appendParam("is_sync_generated", aLambdaS0S2331100_9.z6 ? 1 : 0);
        creativeMobEvent.appendParam("need_generate_sticker", aLambdaS0S2331100_9.z7 ? 1 : 0);
        creativeMobEvent.appendParam("aigc_type", aLambdaS0S2331100_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2331100_9 aLambdaS0S2331100_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS0S2331100_9.j9;
        Integer num = (Integer) aLambdaS0S2331100_9.l3;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        creativeMobEvent.appendParam("status_code", iIntValue);
        creativeMobEvent.appendParam("sticker_id", aLambdaS0S2331100_9.s1);
        creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
        creativeMobEvent.appendParam("task_status", (Integer) aLambdaS0S2331100_9.l4);
        creativeMobEvent.appendParam("waiting_minutes", aLambdaS0S2331100_9.i8);
        creativeMobEvent.appendParam("is_create_role", aLambdaS0S2331100_9.z5 ? 1 : 0);
        creativeMobEvent.appendParam("delete_old_model", Intrinsics.areEqual((Boolean) aLambdaS0S2331100_9.l2, Boolean.TRUE) ? 1 : 0);
        creativeMobEvent.appendParam("is_sync_generated", aLambdaS0S2331100_9.z6 ? 1 : 0);
        creativeMobEvent.appendParam("need_generate_sticker", aLambdaS0S2331100_9.z7 ? 1 : 0);
        creativeMobEvent.appendParam("aigc_type", aLambdaS0S2331100_9.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2331100_9(long j, Integer num, String str, Integer num2, int i, boolean z, Boolean bool, boolean z2, boolean z3, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.j9 = j;
        this.l3 = num;
        this.s1 = str;
        this.l4 = num2;
        this.i8 = i;
        this.z5 = z;
        this.l2 = bool;
        this.z6 = z2;
        this.z7 = z3;
        this.s0 = str2;
    }
}
