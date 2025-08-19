package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS0S2111000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l2;
    public String s0;
    public String s1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2111000_12 aLambdaS0S2111000_12, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", !aLambdaS0S2111000_12.z3 ? 1 : 0);
        creativeMobEvent.appendParam("count", aLambdaS0S2111000_12.i4);
        creativeMobEvent.appendParam("album_id", aLambdaS0S2111000_12.s0);
        if (!aLambdaS0S2111000_12.z3) {
            Integer num = (Integer) aLambdaS0S2111000_12.l2;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = Integer.MIN_VALUE;
            }
            creativeMobEvent.appendParam("error_code", iIntValue);
            String str = aLambdaS0S2111000_12.s1;
            if (str == null) {
                str = "unknown error msg";
            }
            creativeMobEvent.appendParam("error_msg", str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d4 A[PHI: r1
      0x00d4: PHI (r1v7 java.lang.String) = (r1v4 java.lang.String), (r1v5 java.lang.String), (r1v8 java.lang.String) binds: [B:32:0x0112, B:35:0x0118, B:18:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS0S2111000_12 r37, java.lang.Object r38) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S2111000_12.invoke$1(kotlin.jvm.internal.ALambdaS0S2111000_12, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2111000_12(int i, ShortVideoContext shortVideoContext, String str, boolean z, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.i4 = i;
        this.l2 = shortVideoContext;
        this.s0 = str;
        this.z3 = z;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2111000_12(boolean z, int i, String str, Integer num, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.z3 = z;
        this.i4 = i;
        this.s0 = str;
        this.l2 = num;
        this.s1 = str2;
    }
}
