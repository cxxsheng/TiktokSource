package kotlin.jvm.internal;

import X.C183Q;
import com.bytedance.android.gamecp.business.instantplay.InstantPlayContext;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class ALambdaS14S1000100_39 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S1000100_39 aLambdaS14S1000100_39) {
        InstantPlayContext instantPlayContext = new InstantPlayContext(aLambdaS14S1000100_39.j1, true, aLambdaS14S1000100_39.s0);
        C183Q.LIZ(InstantPlayContext.class, instantPlayContext);
        return instantPlayContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S1000100_39 aLambdaS14S1000100_39) {
        InstantPlayContext instantPlayContext = new InstantPlayContext(aLambdaS14S1000100_39.j1, false, aLambdaS14S1000100_39.s0);
        C183Q.LIZ(InstantPlayContext.class, instantPlayContext);
        return instantPlayContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1000100_39(long j, String str, int i) {
        super(0);
        this.$t = i;
        this.j1 = j;
        this.s0 = str;
    }
}
