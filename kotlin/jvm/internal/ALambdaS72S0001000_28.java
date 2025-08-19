package kotlin.jvm.internal;

import X.C1621630sBy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS72S0001000_28 extends Lambda implements Function0 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS72S0001000_28 aLambdaS72S0001000_28) {
        return Integer.valueOf(C1621630sBy.LJ(aLambdaS72S0001000_28.i0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS72S0001000_28 aLambdaS72S0001000_28) {
        return Integer.valueOf(C1621630sBy.LJ(aLambdaS72S0001000_28.i0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS72S0001000_28 aLambdaS72S0001000_28) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【时间锁变更感知】发生变更: uid:");
        sb.append(AddictionHighRiskManager.LJFF);
        sb.append(", lastValue:");
        sb.append(AddictionHighRiskManager.LJI);
        sb.append(", currentValue:");
        sb.append(aLambdaS72S0001000_28.i0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0001000_28(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
