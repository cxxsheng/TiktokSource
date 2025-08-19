package kotlin.jvm.internal;

import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.utils.AVSecurityMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public class ALambdaS6S2001000_50 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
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
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S2001000_50 aLambdaS6S2001000_50, Object obj) {
        IAnnieXLifeCycle it = (IAnnieXLifeCycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onModuleMethodInvoked(aLambdaS6S2001000_50.s1, aLambdaS6S2001000_50.s0, aLambdaS6S2001000_50.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S2001000_50 aLambdaS6S2001000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS6S2001000_50.s0);
        creativeMobEvent.appendParam("error_code", aLambdaS6S2001000_50.i2);
        creativeMobEvent.appendParam("msg", aLambdaS6S2001000_50.s1);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S2001000_50 aLambdaS6S2001000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS6S2001000_50.s0);
        creativeMobEvent.appendParam("error_code", aLambdaS6S2001000_50.i2);
        creativeMobEvent.appendParam("msg", aLambdaS6S2001000_50.s1);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS6S2001000_50 aLambdaS6S2001000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS6S2001000_50.s0);
        creativeMobEvent.appendParam("error_code", aLambdaS6S2001000_50.i2);
        creativeMobEvent.appendParam("msg", aLambdaS6S2001000_50.s1);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2001000_50(String str, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s1 = str;
        this.s0 = str2;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2001000_50(String str, int i, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.s1 = str2;
    }
}
