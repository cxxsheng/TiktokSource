package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.image.experiment.ABHangoutHistoryCustomCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS48S0000100_37 extends Lambda implements Function0 {
    public final int $t;
    public long j0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S0000100_37 aLambdaS48S0000100_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkExpiresAvailable: noCache, customCache=");
        sb.append(ABHangoutHistoryCustomCache.LIZ().getEnable());
        sb.append(", expiresTime=");
        sb.append(aLambdaS48S0000100_37.j0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S0000100_37 aLambdaS48S0000100_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkExpiresAvailable: hasCache, customCache=");
        sb.append(ABHangoutHistoryCustomCache.LIZ().getEnable());
        sb.append(", expiresTime=");
        sb.append(aLambdaS48S0000100_37.j0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0000100_37(long j, int i) {
        super(0);
        this.$t = i;
        this.j0 = j;
    }
}
