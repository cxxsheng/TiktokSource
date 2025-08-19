package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ALambdaS45S0000100_23 extends Lambda implements Function0 {
    public final int $t;
    public long j0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S0000100_23 aLambdaS45S0000100_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prerender local latestLynxVer = ");
        sb.append(aLambdaS45S0000100_23.j0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S0000100_23 aLambdaS45S0000100_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prerender local latestLynxVer = ");
        sb.append(aLambdaS45S0000100_23.j0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0000100_23(long j, int i) {
        super(0);
        this.$t = i;
        this.j0 = j;
    }
}
