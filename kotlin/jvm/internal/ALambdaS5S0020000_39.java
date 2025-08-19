package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class ALambdaS5S0020000_39 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0020000_39 aLambdaS5S0020000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activityWillFinish:");
        sb.append(aLambdaS5S0020000_39.z0);
        sb.append(", activityWillFinishInUrlParam:");
        sb.append(aLambdaS5S0020000_39.z1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0020000_39 aLambdaS5S0020000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activityWillFinish:");
        sb.append(aLambdaS5S0020000_39.z0);
        sb.append(", activityWillFinishInUrlParam:");
        sb.append(aLambdaS5S0020000_39.z1);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0020000_39(boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
        this.z1 = z2;
    }
}
