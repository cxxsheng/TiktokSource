package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS3S4000000_16 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S4000000_16 aLambdaS3S4000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("effect_id", aLambdaS3S4000000_16.s0);
        creativeMobEvent.appendParam("effect_name", aLambdaS3S4000000_16.s1);
        creativeMobEvent.appendParam("enter_method", aLambdaS3S4000000_16.s2);
        creativeMobEvent.appendParam("tab_name", aLambdaS3S4000000_16.s3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S4000000_16 aLambdaS3S4000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("effect_id", aLambdaS3S4000000_16.s0);
        creativeMobEvent.appendParam("effect_name", aLambdaS3S4000000_16.s1);
        creativeMobEvent.appendParam("enter_method", aLambdaS3S4000000_16.s2);
        creativeMobEvent.appendParam("tab_name", aLambdaS3S4000000_16.s3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S4000000_16 aLambdaS3S4000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("effect_id", aLambdaS3S4000000_16.s0);
        creativeMobEvent.appendParam("effect_name", aLambdaS3S4000000_16.s1);
        creativeMobEvent.appendParam("enter_method", aLambdaS3S4000000_16.s2);
        creativeMobEvent.appendParam("tab_name", aLambdaS3S4000000_16.s3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S4000000_16 aLambdaS3S4000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("effect_id", aLambdaS3S4000000_16.s0);
        creativeMobEvent.appendParam("effect_name", aLambdaS3S4000000_16.s1);
        creativeMobEvent.appendParam("enter_method", aLambdaS3S4000000_16.s2);
        creativeMobEvent.appendParam("tab_name", aLambdaS3S4000000_16.s3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S4000000_16(String str, String str2, String str3, String str4, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.s3 = str4;
    }
}
