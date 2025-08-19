package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class ALambdaS0S1003100_4 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public int i3;
    public long j4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1003100_4 aLambdaS0S1003100_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS0S1003100_4.j4);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S1003100_4.i3);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S1003100_4.i2);
        creativeMobEvent.appendParam("duration", aLambdaS0S1003100_4.j4);
        creativeMobEvent.appendParam("error_code", aLambdaS0S1003100_4.i1);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S1003100_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1003100_4 aLambdaS0S1003100_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS0S1003100_4.j4);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S1003100_4.i3);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S1003100_4.i2);
        creativeMobEvent.appendParam("duration", aLambdaS0S1003100_4.j4);
        creativeMobEvent.appendParam("error_code", aLambdaS0S1003100_4.i1);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S1003100_4.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1003100_4(long j, int i, int i2, int i3, String str, int i4) {
        super(1);
        this.$t = i4;
        this.j4 = j;
        this.i3 = i;
        this.i2 = i2;
        this.i1 = i3;
        this.s0 = str;
    }
}
