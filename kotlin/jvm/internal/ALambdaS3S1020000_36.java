package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS3S1020000_36 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public boolean z1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1020000_36 aLambdaS3S1020000_36, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_success", Boolean.valueOf(aLambdaS3S1020000_36.z2));
        creativeMobEvent.appendParam("text_font", aLambdaS3S1020000_36.s0);
        creativeMobEvent.appendParam("is_new_cover", Boolean.valueOf(aLambdaS3S1020000_36.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1020000_36 aLambdaS3S1020000_36, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_success", Boolean.valueOf(aLambdaS3S1020000_36.z2));
        creativeMobEvent.appendParam("template_name", aLambdaS3S1020000_36.s0);
        creativeMobEvent.appendParam("is_new_cover", Boolean.valueOf(aLambdaS3S1020000_36.z1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1020000_36(boolean z, String str, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.s0 = str;
        this.z1 = z2;
    }
}
