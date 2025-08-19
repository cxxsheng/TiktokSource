package kotlin.jvm.internal;

import X.C1748690vUu;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ALambdaS118S1000000_23 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return this.s0;
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS118S1000000_23 aLambdaS118S1000000_23) {
        return Boolean.valueOf(C1748690vUu.LIZ(aLambdaS118S1000000_23.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS118S1000000_23 aLambdaS118S1000000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreloadConfigLib: ");
        sb.append(aLambdaS118S1000000_23.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS118S1000000_23 aLambdaS118S1000000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreloadConfigLib: ");
        sb.append(aLambdaS118S1000000_23.s0);
        sb.append(" -> success");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS118S1000000_23 aLambdaS118S1000000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreloadLastLaunchLib: ");
        sb.append(aLambdaS118S1000000_23.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS118S1000000_23 aLambdaS118S1000000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreloadLastLaunchLib: ");
        sb.append(aLambdaS118S1000000_23.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS118S1000000_23 aLambdaS118S1000000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreloadLastLaunchLib: ");
        sb.append(aLambdaS118S1000000_23.s0);
        sb.append(" -> success");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S1000000_23(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
