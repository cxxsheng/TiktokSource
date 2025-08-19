package kotlin.jvm.internal;

import android.view.View;
import android.view.animation.Interpolator;
import com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS4S0311000_51 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0311000_51 aLambdaS4S0311000_51, Object obj) {
        Integer defaultHeight = (Integer) obj;
        Intrinsics.checkNotNullParameter(defaultHeight, "defaultHeight");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.heightToCompletable((View) aLambdaS4S0311000_51.l2, aLambdaS4S0311000_51.i4, (Long) aLambdaS4S0311000_51.l0, (Interpolator) aLambdaS4S0311000_51.l1), aLambdaS4S0311000_51.z3, new ALambdaS167S0400000_51((View) aLambdaS4S0311000_51.l2, defaultHeight, (Long) aLambdaS4S0311000_51.l0, (Interpolator) aLambdaS4S0311000_51.l1, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0311000_51 aLambdaS4S0311000_51, Object obj) {
        Integer defaultWidth = (Integer) obj;
        Intrinsics.checkNotNullParameter(defaultWidth, "defaultWidth");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.widthToCompletable((View) aLambdaS4S0311000_51.l2, aLambdaS4S0311000_51.i4, (Long) aLambdaS4S0311000_51.l0, (Interpolator) aLambdaS4S0311000_51.l1), aLambdaS4S0311000_51.z3, new ALambdaS167S0400000_51((View) aLambdaS4S0311000_51.l2, defaultWidth, (Long) aLambdaS4S0311000_51.l0, (Interpolator) aLambdaS4S0311000_51.l1, 8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0311000_51(View view, int i, Long l, Interpolator interpolator, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = view;
        this.i4 = i;
        this.l0 = l;
        this.l1 = interpolator;
        this.z3 = z;
    }
}
