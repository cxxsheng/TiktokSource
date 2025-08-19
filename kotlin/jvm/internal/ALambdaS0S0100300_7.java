package kotlin.jvm.internal;

import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardDiscountOrMarketPriceView;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardPrefixActivityIconPriceView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS0S0100300_7 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
    public long j3;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0100300_7 aLambdaS0S0100300_7, Object obj) {
        String str;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS0S0100300_7.j1));
        long j = aLambdaS0S0100300_7.j2;
        if (j != 0 && j != aLambdaS0S0100300_7.j3) {
            str = ((ProductFlowCardDiscountOrMarketPriceView) aLambdaS0S0100300_7.l0).f;
        } else {
            str = null;
        }
        it.setSuffixText(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0100300_7 aLambdaS0S0100300_7, Object obj) {
        Long lValueOf;
        String str;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long j = aLambdaS0S0100300_7.j1;
        long j2 = aLambdaS0S0100300_7.j3;
        if (j < j2 && j > 0) {
            lValueOf = Long.valueOf(j);
        } else {
            lValueOf = Long.valueOf(j2);
        }
        it.setPriceInFen(lValueOf);
        if (aLambdaS0S0100300_7.j2 > aLambdaS0S0100300_7.j3) {
            str = ((ProductFlowCardPrefixActivityIconPriceView) aLambdaS0S0100300_7.l0).f;
        } else {
            str = null;
        }
        it.setSuffixText(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0100300_7(long j, long j2, long j3, ProductFlowCardDiscountOrMarketPriceView productFlowCardDiscountOrMarketPriceView, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.j2 = j2;
        this.j3 = j3;
        this.l0 = productFlowCardDiscountOrMarketPriceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0100300_7(long j, long j2, long j3, ProductFlowCardPrefixActivityIconPriceView productFlowCardPrefixActivityIconPriceView, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.j3 = j2;
        this.j2 = j3;
        this.l0 = productFlowCardPrefixActivityIconPriceView;
    }
}
