package kotlin.jvm.internal;

import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes34.dex */
public class ALambdaS197S0101000_3 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS197S0101000_3(Function1 function1, Function1<? super Integer, Unit> function12, int i) {
        super(2);
        this.$t = i;
        this.l0 = function1;
        this.i1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S0101000_3(int i, GradientDrawable gradientDrawable, int i2) {
        super(2);
        this.$t = i2;
        this.i1 = i;
        this.l0 = gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS197S0101000_3 aLambdaS197S0101000_3, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
        ((Function1) aLambdaS197S0101000_3.l0).invoke(Integer.valueOf(aLambdaS197S0101000_3.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS197S0101000_3 aLambdaS197S0101000_3, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        ((GradientDrawable) aLambdaS197S0101000_3.l0).setColors(new int[]{Color.argb(72, Color.red(aLambdaS197S0101000_3.i1), Color.green(aLambdaS197S0101000_3.i1), Color.blue(aLambdaS197S0101000_3.i1)), Color.argb(iIntValue, Color.red(aLambdaS197S0101000_3.i1), Color.green(aLambdaS197S0101000_3.i1), Color.blue(aLambdaS197S0101000_3.i1))});
        return Unit.INSTANCE;
    }
}
