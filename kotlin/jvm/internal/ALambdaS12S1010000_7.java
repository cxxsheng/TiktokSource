package kotlin.jvm.internal;

import X.C348940DfN;
import com.bytedance.android.shopping.sku.common.controller.SkuCommonBigPicCacheController;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS12S1010000_7 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S1010000_7 aLambdaS12S1010000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS12S1010000_7.s0);
        sb.append(", forward: ");
        sb.append(aLambdaS12S1010000_7.z1);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S1010000_7 aLambdaS12S1010000_7) {
        SkuCommonBigPicCacheController.LIZ.put(aLambdaS12S1010000_7.s0, new C348940DfN(aLambdaS12S1010000_7.z1, System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1010000_7(String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
    }
}
