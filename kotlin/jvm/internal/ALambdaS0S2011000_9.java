package kotlin.jvm.internal;

import X.C427220GiL;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S2011000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public String s0;
    public String s1;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2011000_9 aLambdaS0S2011000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS0S2011000_9.s1);
        creativeMobEvent.appendParam("create_role_status", aLambdaS0S2011000_9.s0);
        creativeMobEvent.appendParam("is_lora_ai_record", aLambdaS0S2011000_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("lora_ai_record_cnt", aLambdaS0S2011000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2011000_9 aLambdaS0S2011000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("update_status", C427220GiL.LIZ(aLambdaS0S2011000_9.z2));
        pairArr[1] = TuplesKt.to("action_type", "save");
        pairArr[2] = TuplesKt.to("pic_count", String.valueOf(aLambdaS0S2011000_9.i3));
        String str = aLambdaS0S2011000_9.s0;
        if (str == null) {
            str = "";
        }
        pairArr[3] = TuplesKt.to("music_id", str);
        pairArr[4] = TuplesKt.to("comment_id", aLambdaS0S2011000_9.s1);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2011000_9(boolean z, int i, String str, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.z2 = z;
        this.i3 = i;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2011000_9(String str, String str2, boolean z, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s1 = str;
        this.s0 = str2;
        this.z2 = z;
        this.i3 = i;
    }
}
