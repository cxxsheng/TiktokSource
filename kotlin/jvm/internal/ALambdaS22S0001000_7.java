package kotlin.jvm.internal;

import X.InterfaceC329410Coy;
import X.InterfaceC330490Cqi;
import com.bytedance.android.shopping.new_cart.viewmodel.CartState;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.commerce.base.drawable.model.Stroke;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS22S0001000_7 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0001000_7(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0001000_7 aLambdaS22S0001000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJJI(aLambdaS22S0001000_7.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S0001000_7 aLambdaS22S0001000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPageSelected(aLambdaS22S0001000_7.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS22S0001000_7 aLambdaS22S0001000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJJIJL(aLambdaS22S0001000_7.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS22S0001000_7 aLambdaS22S0001000_7, Object obj) {
        CartState setState = (CartState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.hasMore, aLambdaS22S0001000_7.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0001000_7 aLambdaS22S0001000_7, Object obj) {
        boolean z;
        WeakReference listener = (WeakReference) obj;
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC329410Coy interfaceC329410Coy = (InterfaceC329410Coy) listener.get();
        if (interfaceC329410Coy != null) {
            interfaceC329410Coy.LIZ();
        }
        if (listener.get() == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS22S0001000_7 aLambdaS22S0001000_7, Object obj) {
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setColor(aLambdaS22S0001000_7.i0);
        stroke.setWidth(DimensUtilKt.getDp(Double.valueOf(0.5d)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS22S0001000_7 aLambdaS22S0001000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setCornerRadius(DimensUtilKt.getDp(8));
        shapeDrawable.setSolidColor(aLambdaS22S0001000_7.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS22S0001000_7 aLambdaS22S0001000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setCornerRadius(DimensUtilKt.getDp(4));
        shapeDrawable.setSolidColor(aLambdaS22S0001000_7.i0);
        return Unit.INSTANCE;
    }
}
