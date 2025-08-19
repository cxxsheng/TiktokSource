package kotlin.jvm.internal;

import X.C0OF2;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UIConfigFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS6S0000001_14 extends Lambda implements Function1 {
    public final int $t;
    public float f0;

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
    public ALambdaS6S0000001_14(float f, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0000001_14 aLambdaS6S0000001_14, Object obj) {
        UIConfigFactory.StyleFactory.DesignFactory design = (UIConfigFactory.StyleFactory.DesignFactory) obj;
        Intrinsics.checkNotNullParameter(design, "$this$design");
        design.LJIIIIZZ = aLambdaS6S0000001_14.f0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0000001_14 aLambdaS6S0000001_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.design(new ALambdaS6S0000001_14(aLambdaS6S0000001_14.f0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S0000001_14 aLambdaS6S0000001_14, Object obj) {
        C0OF2 setState = (C0OF2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        float f = aLambdaS6S0000001_14.f0;
        Integer num = setState.LIZ;
        Integer num2 = setState.LIZIZ;
        setState.getClass();
        return new C0OF2(f, num, num2);
    }
}
