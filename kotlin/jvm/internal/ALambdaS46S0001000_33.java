package kotlin.jvm.internal;

import X.C1660610tCq;
import X.InterfaceC1655650t4q;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS46S0001000_33 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0001000_33(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S0001000_33 aLambdaS46S0001000_33, Object obj) {
        InterfaceC1655650t4q it = (InterfaceC1655650t4q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPageScrollStateChanged(aLambdaS46S0001000_33.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S0001000_33 aLambdaS46S0001000_33, Object obj) {
        InterfaceC1655650t4q it = (InterfaceC1655650t4q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPageSelected(aLambdaS46S0001000_33.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS46S0001000_33 aLambdaS46S0001000_33, Object obj) {
        C1660610tCq configImageLoad = (C1660610tCq) obj;
        Intrinsics.checkNotNullParameter(configImageLoad, "$this$configImageLoad");
        configImageLoad.LIZIZ = aLambdaS46S0001000_33.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS46S0001000_33 aLambdaS46S0001000_33, Object obj) {
        IHorizonViewPresenter it = (IHorizonViewPresenter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPageScrollStateChanged(aLambdaS46S0001000_33.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS46S0001000_33 aLambdaS46S0001000_33, Object obj) {
        IHorizonViewPresenter it = (IHorizonViewPresenter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPageSelected(aLambdaS46S0001000_33.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS46S0001000_33 aLambdaS46S0001000_33, Object obj) {
        ICommonHorizonViewPresenter iCommonHorizonViewPresenter;
        IHorizonViewPresenter it = (IHorizonViewPresenter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof ICommonHorizonViewPresenter) && (iCommonHorizonViewPresenter = (ICommonHorizonViewPresenter) it) != null) {
            iCommonHorizonViewPresenter.onClipProgressFull(aLambdaS46S0001000_33.i0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS46S0001000_33 aLambdaS46S0001000_33, Object obj) {
        HorizonImageLoadListener horizonImageLoadListener;
        IHorizonViewPresenter it = (IHorizonViewPresenter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof HorizonImageLoadListener) && (horizonImageLoadListener = (HorizonImageLoadListener) it) != null) {
            horizonImageLoadListener.onStarted(aLambdaS46S0001000_33.i0);
        }
        return Unit.INSTANCE;
    }
}
