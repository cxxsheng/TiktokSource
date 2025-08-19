package kotlin.jvm.internal;

import android.animation.TimeInterpolator;
import android.view.View;
import com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS1S0300002_51 extends Lambda implements Function0 {
    public final int $t;
    public float f3;
    public float f4;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0300002_51 aLambdaS1S0300002_51) {
        return RxViewAnimationExtensionKt.translation((View) aLambdaS1S0300002_51.l2, aLambdaS1S0300002_51.f3, aLambdaS1S0300002_51.f4, (Long) aLambdaS1S0300002_51.l0, (TimeInterpolator) aLambdaS1S0300002_51.l1, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0300002_51 aLambdaS1S0300002_51) {
        return RxViewAnimationExtensionKt.animate((View) aLambdaS1S0300002_51.l2, null, null, null, Float.valueOf(aLambdaS1S0300002_51.f3), Float.valueOf(aLambdaS1S0300002_51.f4), null, null, null, null, null, null, (Long) aLambdaS1S0300002_51.l0, (TimeInterpolator) aLambdaS1S0300002_51.l1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0300002_51(View view, float f, float f2, Long l, TimeInterpolator timeInterpolator, int i) {
        super(0);
        this.$t = i;
        this.l2 = view;
        this.f3 = f;
        this.f4 = f2;
        this.l0 = l;
        this.l1 = timeInterpolator;
    }
}
