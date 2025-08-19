package kotlin.jvm.internal;

import com.bytedance.android.livesdk.livecommerce.promotion.card.UIConfigFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS4S0002000_14 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0002000_14 aLambdaS4S0002000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(aLambdaS4S0002000_14.i1);
        layout.height(aLambdaS4S0002000_14.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0002000_14 aLambdaS4S0002000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(new ALambdaS4S0002000_14(aLambdaS4S0002000_14.i1, aLambdaS4S0002000_14.i0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S0002000_14 aLambdaS4S0002000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(aLambdaS4S0002000_14.i1);
        layout.height(aLambdaS4S0002000_14.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS4S0002000_14 aLambdaS4S0002000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(new ALambdaS4S0002000_14(aLambdaS4S0002000_14.i1, aLambdaS4S0002000_14.i0, 2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0002000_14(int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.i0 = i2;
    }
}
