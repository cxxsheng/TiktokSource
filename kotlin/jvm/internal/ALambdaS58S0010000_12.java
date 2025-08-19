package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class ALambdaS58S0010000_12 extends Lambda implements Function0 {
    public final int $t;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS58S0010000_12 aLambdaS58S0010000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("☆☆☆☆☆onClick hasIntercepted:");
        sb.append(aLambdaS58S0010000_12.z0);
        sb.append("☆☆☆☆☆");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS58S0010000_12 aLambdaS58S0010000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("☆☆☆☆☆onExposure hasIntercepted:");
        sb.append(aLambdaS58S0010000_12.z0);
        sb.append("☆☆☆☆☆");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0010000_12(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
