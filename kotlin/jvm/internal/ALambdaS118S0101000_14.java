package kotlin.jvm.internal;

import X.C0OP6;
import X.C591650N2i;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackData;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.WindowTabHybridDataSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public class ALambdaS118S0101000_14 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS118S0101000_14 aLambdaS118S0101000_14, Object obj) {
        WindowTabHybridDataSource windowTabHybridDataSource = (WindowTabHybridDataSource) aLambdaS118S0101000_14.l0;
        int i = aLambdaS118S0101000_14.i1;
        windowTabHybridDataSource.getClass();
        WindowTabHybridDataSource.LIZIZ(i, obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS118S0101000_14 aLambdaS118S0101000_14, Object obj) {
        C0OP6 ecuiPromotion = (C0OP6) obj;
        Intrinsics.checkNotNullParameter(ecuiPromotion, "ecuiPromotion");
        Function2 function2 = (Function2) aLambdaS118S0101000_14.l0;
        if (function2 != null) {
            function2.invoke(ecuiPromotion, Integer.valueOf(aLambdaS118S0101000_14.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS118S0101000_14 aLambdaS118S0101000_14, Object obj) {
        FeedbackData feedbackData = (FeedbackData) obj;
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        int i = aLambdaS118S0101000_14.i1;
        if (i == 1) {
            C591650N2i.LIZLLL((BaseViewHolder) aLambdaS118S0101000_14.l0, feedbackData, "3");
        } else if (i == 2) {
            C591650N2i.LIZLLL((BaseViewHolder) aLambdaS118S0101000_14.l0, feedbackData, "4");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0101000_14(int i, BaseViewHolder baseViewHolder, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = baseViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS118S0101000_14(Function2 function2, Function2<? super C0OP6, ? super Integer, Unit> function22, int i) {
        super(1);
        this.$t = i;
        this.l0 = function2;
        this.i1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0101000_14(WindowTabHybridDataSource windowTabHybridDataSource, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = windowTabHybridDataSource;
        this.i1 = i;
    }
}
