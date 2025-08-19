package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS73S0001000_29 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S0001000_29 aLambdaS73S0001000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCJPayCallback -> code:");
        sb.append(aLambdaS73S0001000_29.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS73S0001000_29 aLambdaS73S0001000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCJPayCallback -> code:");
        sb.append(aLambdaS73S0001000_29.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS73S0001000_29 aLambdaS73S0001000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCJPayCallback -> code:");
        sb.append(aLambdaS73S0001000_29.i0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0001000_29(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
