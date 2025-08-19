package kotlin.jvm.internal;

import X.InterfaceC679930Qey;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS154S0101000_9 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS154S0101000_9 aLambdaS154S0101000_9) {
        ((InterfaceC679930Qey) aLambdaS154S0101000_9.l0).T1(aLambdaS154S0101000_9.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS154S0101000_9 aLambdaS154S0101000_9) {
        ((InterfaceC679930Qey) aLambdaS154S0101000_9.l0).T1(aLambdaS154S0101000_9.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS154S0101000_9 aLambdaS154S0101000_9) {
        ((GradientDrawable) aLambdaS154S0101000_9.l0).setStroke(aLambdaS154S0101000_9.i1, Color.argb(13, 255, 255, 255));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S0101000_9(GradientDrawable gradientDrawable, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = gradientDrawable;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S0101000_9(InterfaceC679930Qey interfaceC679930Qey, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = interfaceC679930Qey;
        this.i1 = i;
    }
}
