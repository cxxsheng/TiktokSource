package kotlin.jvm.internal;

import X.C1717490uga;
import X.C1720390ulG;
import X.C1726380uuv;
import android.view.ViewGroup;
import com.common.utils.UExKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS47S0001000_34 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0001000_34(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS47S0001000_34 aLambdaS47S0001000_34, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.setMarginStart(aLambdaS47S0001000_34.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS47S0001000_34 aLambdaS47S0001000_34, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.setMarginStart(aLambdaS47S0001000_34.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS47S0001000_34 aLambdaS47S0001000_34, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.width = aLambdaS47S0001000_34.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS47S0001000_34 aLambdaS47S0001000_34, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.width = aLambdaS47S0001000_34.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S0001000_34 aLambdaS47S0001000_34, Object obj) {
        C1717490uga setState = (C1717490uga) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1717490uga.LIZ(setState, 0, null, aLambdaS47S0001000_34.i0, null, false, 111);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S0001000_34 aLambdaS47S0001000_34, Object obj) {
        C1717490uga setState = (C1717490uga) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1717490uga.LIZ(setState, aLambdaS47S0001000_34.i0, null, 0, null, false, 126);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS47S0001000_34 aLambdaS47S0001000_34, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.height = UExKt.LIZIZ(aLambdaS47S0001000_34.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS47S0001000_34 aLambdaS47S0001000_34, Object obj) {
        C1717490uga setState = (C1717490uga) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1717490uga.LIZ(setState, 0, null, 0, Integer.valueOf(aLambdaS47S0001000_34.i0), false, 95);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS47S0001000_34 aLambdaS47S0001000_34, Object obj) {
        C1720390ulG setState = (C1720390ulG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720390ulG.LIZ(setState, true, 0, aLambdaS47S0001000_34.i0, false, 10);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS47S0001000_34 aLambdaS47S0001000_34, Object obj) {
        boolean z;
        C1726380uuv it = (C1726380uuv) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJIIIZ == aLambdaS47S0001000_34.i0 && it.LJIIJ != -1) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS47S0001000_34 aLambdaS47S0001000_34, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.width = UExKt.LIZIZ(aLambdaS47S0001000_34.i0);
        updateLayoutParams.height = UExKt.LIZIZ(aLambdaS47S0001000_34.i0);
        return Unit.INSTANCE;
    }
}
