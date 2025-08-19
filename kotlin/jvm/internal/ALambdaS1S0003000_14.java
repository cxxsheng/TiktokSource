package kotlin.jvm.internal;

import com.bytedance.android.livesdk.livecommerce.promotion.card.UIConfigFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS1S0003000_14 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;
    public int i2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0003000_14 aLambdaS1S0003000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(aLambdaS1S0003000_14.i2 - aLambdaS1S0003000_14.i0);
        layout.height(aLambdaS1S0003000_14.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0003000_14 aLambdaS1S0003000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(new ALambdaS1S0003000_14(aLambdaS1S0003000_14.i2, aLambdaS1S0003000_14.i0, aLambdaS1S0003000_14.i1, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0003000_14(int i, int i2, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.i2 = i;
        this.i0 = i2;
        this.i1 = i3;
    }
}
