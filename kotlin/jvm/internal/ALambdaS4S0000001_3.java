package kotlin.jvm.internal;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS4S0000001_3 extends Lambda implements Function1 {
    public final int $t;
    public float f0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0000001_3(float f, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0000001_3 aLambdaS4S0000001_3, Object obj) {
        ElementConstraint.Rule topToTop = (ElementConstraint.Rule) obj;
        Intrinsics.checkNotNullParameter(topToTop, "$this$topToTop");
        topToTop.LIZLLL = aLambdaS4S0000001_3.f0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0000001_3 aLambdaS4S0000001_3, Object obj) {
        ElementConstraint constraint = (ElementConstraint) obj;
        Intrinsics.checkNotNullParameter(constraint, "$this$constraint");
        constraint.LJIIJ(AFLambdaS355S0000000_3.get$arr$(552));
        constraint.LJIIL(ElementType.LIZLLL, new ALambdaS4S0000001_3(aLambdaS4S0000001_3.f0, 0));
        return Unit.INSTANCE;
    }
}
