package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS0S5001000_6 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S5001000_6 aLambdaS0S5001000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("words_source", "sug");
        creativeMobEvent.appendParam("words_position", aLambdaS0S5001000_6.i5);
        creativeMobEvent.appendParam("words_content", aLambdaS0S5001000_6.s4);
        creativeMobEvent.appendParam("raw_query", aLambdaS0S5001000_6.s2);
        creativeMobEvent.appendParam("impr_id", aLambdaS0S5001000_6.s1);
        creativeMobEvent.appendParam("group_id", aLambdaS0S5001000_6.s0);
        creativeMobEvent.appendParam("search_position", "inspiration_tab");
        creativeMobEvent.appendParam("tab_name", aLambdaS0S5001000_6.s3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S5001000_6 aLambdaS0S5001000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("words_source", "sug");
        creativeMobEvent.appendParam("words_position", aLambdaS0S5001000_6.i5);
        creativeMobEvent.appendParam("words_content", aLambdaS0S5001000_6.s4);
        creativeMobEvent.appendParam("raw_query", aLambdaS0S5001000_6.s2);
        creativeMobEvent.appendParam("impr_id", aLambdaS0S5001000_6.s1);
        creativeMobEvent.appendParam("group_id", aLambdaS0S5001000_6.s0);
        creativeMobEvent.appendParam("search_position", "inspiration_tab");
        creativeMobEvent.appendParam("tab_name", aLambdaS0S5001000_6.s3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S5001000_6(int i, String str, String str2, String str3, String str4, String str5, int i2) {
        super(1);
        this.$t = i2;
        this.i5 = i;
        this.s4 = str;
        this.s2 = str2;
        this.s1 = str3;
        this.s0 = str4;
        this.s3 = str5;
    }
}
