package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS0S2020000_29 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2020000_29 aLambdaS0S2020000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS0S2020000_29.s0);
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, aLambdaS0S2020000_29.s1);
        creativeMobEvent.appendParam("story_category", "memories");
        creativeMobEvent.appendParam("flashback_status", aLambdaS0S2020000_29.z2 ? 1 : 0);
        creativeMobEvent.appendParam("from_local", aLambdaS0S2020000_29.z3 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2020000_29 aLambdaS0S2020000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS0S2020000_29.s0);
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, aLambdaS0S2020000_29.s1);
        creativeMobEvent.appendParam("story_category", "memories");
        creativeMobEvent.appendParam("flashback_status", aLambdaS0S2020000_29.z2 ? 1 : 0);
        creativeMobEvent.appendParam("from_local", aLambdaS0S2020000_29.z3 ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2020000_29(String str, String str2, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.z2 = z;
        this.z3 = z2;
    }
}
