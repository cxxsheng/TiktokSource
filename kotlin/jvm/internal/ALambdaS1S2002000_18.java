package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS1S2002000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2002000_18 aLambdaS1S2002000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("url", aLambdaS1S2002000_18.s1);
        creativeMobEvent.appendParam("error_code", aLambdaS1S2002000_18.i2);
        creativeMobEvent.appendParam("ext", aLambdaS1S2002000_18.i3);
        String str = aLambdaS1S2002000_18.s0;
        if (str == null) {
            str = "null";
        }
        creativeMobEvent.appendParam("msg", str);
        creativeMobEvent.appendParam("is_infini", Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2002000_18 aLambdaS1S2002000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("url", aLambdaS1S2002000_18.s1);
        creativeMobEvent.appendParam("error_code", aLambdaS1S2002000_18.i2);
        creativeMobEvent.appendParam("ext", aLambdaS1S2002000_18.i3);
        String str = aLambdaS1S2002000_18.s0;
        if (str == null) {
            str = "null";
        }
        creativeMobEvent.appendParam("msg", str);
        creativeMobEvent.appendParam("is_infini", Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2002000_18(String str, int i, int i2, String str2, int i3) {
        super(1);
        this.$t = i3;
        this.s1 = str;
        this.i2 = i;
        this.i3 = i2;
        this.s0 = str2;
    }
}
