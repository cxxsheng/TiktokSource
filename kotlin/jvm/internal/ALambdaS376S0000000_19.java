package kotlin.jvm.internal;

import X.C779860Ubl;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class ALambdaS376S0000000_19 extends Lambda implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS376S0000000_19(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS376S0000000_19 aLambdaS376S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindTipsError throwable = ");
        sb.append(th);
        C779860Ubl.LIZJ("gold_entrance", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS376S0000000_19 aLambdaS376S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindIconError throwable = ");
        sb.append(th);
        C779860Ubl.LIZJ("gold_entrance", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS376S0000000_19 aLambdaS376S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindLottieError throwable = ");
        sb.append(th);
        C779860Ubl.LIZJ("gold_entrance", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
