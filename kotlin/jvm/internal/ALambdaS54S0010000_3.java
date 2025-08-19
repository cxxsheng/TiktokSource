package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes34.dex */
public class ALambdaS54S0010000_3 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS54S0010000_3 aLambdaS54S0010000_3) {
        int i;
        if (aLambdaS54S0010000_3.z0) {
            i = 8;
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS54S0010000_3 aLambdaS54S0010000_3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request success. ");
        sb.append(aLambdaS54S0010000_3.z0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0010000_3(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
