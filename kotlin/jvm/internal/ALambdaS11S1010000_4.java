package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS11S1010000_4 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S1010000_4 aLambdaS11S1010000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS11S1010000_4.s0);
        sb.append(", isVisibleToUser: ");
        sb.append(aLambdaS11S1010000_4.z1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S1010000_4 aLambdaS11S1010000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS11S1010000_4.s0);
        sb.append(" match_vo check result is ");
        sb.append(aLambdaS11S1010000_4.z1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S1010000_4 aLambdaS11S1010000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowLoading:");
        sb.append(aLambdaS11S1010000_4.z1);
        sb.append("  triggerType:");
        sb.append(aLambdaS11S1010000_4.s0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1010000_4(String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1010000_4(boolean z, String str, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.s0 = str;
    }
}
