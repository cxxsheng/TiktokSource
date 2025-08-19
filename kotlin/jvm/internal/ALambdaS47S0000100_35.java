package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS47S0000100_35 extends Lambda implements Function0 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS47S0000100_35 aLambdaS47S0000100_35) {
        return Long.valueOf(aLambdaS47S0000100_35.j0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S0000100_35 aLambdaS47S0000100_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("measure cost:");
        sb.append(aLambdaS47S0000100_35.j0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S0000100_35 aLambdaS47S0000100_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("measure cost:");
        sb.append(aLambdaS47S0000100_35.j0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS47S0000100_35 aLambdaS47S0000100_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("measure cost:");
        sb.append(aLambdaS47S0000100_35.j0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0000100_35(long j, int i) {
        super(0);
        this.$t = i;
        this.j0 = j;
    }
}
