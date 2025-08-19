package kotlin.jvm.internal;

import X.InterfaceC1655650t4q;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS0S0002001_33 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
    public int i0;
    public int i1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0002001_33 aLambdaS0S0002001_33, Object obj) {
        InterfaceC1655650t4q it = (InterfaceC1655650t4q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPageScrolled(aLambdaS0S0002001_33.i0, aLambdaS0S0002001_33.f2, aLambdaS0S0002001_33.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0002001_33 aLambdaS0S0002001_33, Object obj) {
        IHorizonViewPresenter it = (IHorizonViewPresenter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPageScrolled(aLambdaS0S0002001_33.i0, aLambdaS0S0002001_33.f2, aLambdaS0S0002001_33.i1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0002001_33(int i, float f, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.i0 = i;
        this.f2 = f;
        this.i1 = i2;
    }
}
