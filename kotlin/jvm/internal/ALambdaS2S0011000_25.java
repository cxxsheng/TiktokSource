package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public class ALambdaS2S0011000_25 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public boolean z0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0011000_25 aLambdaS2S0011000_25) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addTargetView,index:");
        sb.append(aLambdaS2S0011000_25.i1);
        sb.append(",isSelfValid:");
        sb.append(aLambdaS2S0011000_25.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0011000_25 aLambdaS2S0011000_25) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addTargetView,index:");
        sb.append(aLambdaS2S0011000_25.i1);
        sb.append(",isSelfValid:");
        sb.append(aLambdaS2S0011000_25.z0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0011000_25(int i, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.z0 = z;
    }
}
