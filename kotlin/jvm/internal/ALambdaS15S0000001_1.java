package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public class ALambdaS15S0000001_1 extends Lambda implements Function0 {
    public final int $t;
    public float f0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0000001_1 aLambdaS15S0000001_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set aspectRatio for auto-size,value:");
        sb.append(aLambdaS15S0000001_1.f0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0000001_1 aLambdaS15S0000001_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset aspect-ratio to ");
        sb.append(aLambdaS15S0000001_1.f0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0000001_1(float f, int i) {
        super(0);
        this.$t = i;
        this.f0 = f;
    }
}
