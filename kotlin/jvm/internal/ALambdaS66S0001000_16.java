package kotlin.jvm.internal;

import X.C695510R9u;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes9.dex */
public class ALambdaS66S0001000_16 extends Lambda implements Function0 {
    public final int $t;
    public int i0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS66S0001000_16 aLambdaS66S0001000_16) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("firstFrame, type ");
        sb.append(aLambdaS66S0001000_16.i0);
        C695510R9u.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS66S0001000_16 aLambdaS66S0001000_16) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("firstFrame, type ");
        sb.append(aLambdaS66S0001000_16.i0);
        C695510R9u.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS66S0001000_16 aLambdaS66S0001000_16) {
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(aLambdaS66S0001000_16.i0, 1), Runtime.getRuntime().availableProcessors() << 1);
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(iCoerceAtMost);
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0001000_16(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
