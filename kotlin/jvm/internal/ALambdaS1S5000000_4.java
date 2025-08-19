package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class ALambdaS1S5000000_4 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S5000000_4 aLambdaS1S5000000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S5000000_4.s4);
        creativeMobEvent.appendParam("content_source", aLambdaS1S5000000_4.s0);
        creativeMobEvent.appendParam("content_type", aLambdaS1S5000000_4.s1);
        creativeMobEvent.appendParam("creation_id", aLambdaS1S5000000_4.s2);
        creativeMobEvent.appendParam("entrance", aLambdaS1S5000000_4.s3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S5000000_4 aLambdaS1S5000000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S5000000_4.s4);
        creativeMobEvent.appendParam("content_source", aLambdaS1S5000000_4.s0);
        creativeMobEvent.appendParam("content_type", aLambdaS1S5000000_4.s1);
        creativeMobEvent.appendParam("creation_id", aLambdaS1S5000000_4.s2);
        creativeMobEvent.appendParam("entrance", aLambdaS1S5000000_4.s3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S5000000_4(String str, String str2, String str3, String str4, String str5, int i) {
        super(1);
        this.$t = i;
        this.s4 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.s2 = str4;
        this.s3 = str5;
    }
}
