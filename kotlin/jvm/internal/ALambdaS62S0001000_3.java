package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes34.dex */
public class ALambdaS62S0001000_3 extends Lambda implements Function0 {
    public final int $t;
    public int i0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS62S0001000_3 aLambdaS62S0001000_3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start ");
        sb.append(aLambdaS62S0001000_3.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS62S0001000_3 aLambdaS62S0001000_3) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request data from ");
        if (aLambdaS62S0001000_3.i0 == 1) {
            str = "preLoad";
        } else {
            str = "click";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0001000_3(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
