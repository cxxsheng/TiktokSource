package kotlin.jvm.internal;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ALambdaS1S1010100_30 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public String s0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1010100_30 aLambdaS1S1010100_30, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("project_id", String.valueOf(aLambdaS1S1010100_30.j2));
        if (aLambdaS1S1010100_30.z1) {
            str = "live_take_detail";
        } else {
            str = "live_take_entrance";
        }
        sendEvent.put("event_page", str);
        sendEvent.put("list_page", aLambdaS1S1010100_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1010100_30 aLambdaS1S1010100_30, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("project_id", String.valueOf(aLambdaS1S1010100_30.j2));
        if (aLambdaS1S1010100_30.z1) {
            str = "live_take_detail";
        } else {
            str = "live_take_entrance";
        }
        sendEvent.put("event_page", str);
        sendEvent.put("list_page", aLambdaS1S1010100_30.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1010100_30(long j, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.z1 = z;
        this.s0 = str;
    }
}
