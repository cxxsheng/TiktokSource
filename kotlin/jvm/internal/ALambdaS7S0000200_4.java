package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS7S0000200_4 extends Lambda implements Function0 {
    public final int $t;
    public long j0;
    public long j1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0000200_4 aLambdaS7S0000200_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createLiveComponent duration:");
        sb.append(aLambdaS7S0000200_4.j0 - aLambdaS7S0000200_4.j1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0000200_4 aLambdaS7S0000200_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadUrl duration:");
        sb.append(aLambdaS7S0000200_4.j0 - aLambdaS7S0000200_4.j1);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0000200_4(long j, long j2, int i) {
        super(0);
        this.$t = i;
        this.j0 = j;
        this.j1 = j2;
    }
}
