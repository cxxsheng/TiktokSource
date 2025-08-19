package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public class ALambdaS131S1000000_38 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS131S1000000_38 aLambdaS131S1000000_38) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id ");
        sb.append(aLambdaS131S1000000_38.s0);
        sb.append(" has not mob show, can't mob end.");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS131S1000000_38 aLambdaS131S1000000_38) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id ");
        sb.append(aLambdaS131S1000000_38.s0);
        sb.append(" has not mob show, can't mob end.");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1000000_38(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
