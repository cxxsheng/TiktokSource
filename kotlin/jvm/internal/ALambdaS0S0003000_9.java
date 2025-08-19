package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S0003000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;
    public int i2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0003000_9 aLambdaS0S0003000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("click_content", aLambdaS0S0003000_9.i0);
        creativeMobEvent.appendParam("delete_cnt", aLambdaS0S0003000_9.i1);
        creativeMobEvent.appendParam("delete_ai_loading_cnt", aLambdaS0S0003000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0003000_9 aLambdaS0S0003000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("brief_draft_load_count", aLambdaS0S0003000_9.i0);
        creativeMobEvent.appendParam("full_draft_load_count", aLambdaS0S0003000_9.i2);
        creativeMobEvent.appendParam("draft_load_count", aLambdaS0S0003000_9.i1);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS0S0003000_9(int r3, int r4, int r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.i0 = r3
            r1.i2 = r4
            r1.i1 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.i0 = r3
            r1.i1 = r4
            r1.i2 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0003000_9.<init>(int, int, int, int):void");
    }
}
