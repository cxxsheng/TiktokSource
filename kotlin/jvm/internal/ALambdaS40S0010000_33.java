package kotlin.jvm.internal;

import X.InterfaceC1685040tqF;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS40S0010000_33 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0010000_33(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS40S0010000_33 aLambdaS40S0010000_33, Object obj) {
        IHorizonViewPresenter it = (IHorizonViewPresenter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onSelected(aLambdaS40S0010000_33.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S0010000_33 aLambdaS40S0010000_33, Object obj) {
        int i;
        ConstraintLayout.LayoutParams updateConstraint = (ConstraintLayout.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateConstraint, "$this$updateConstraint");
        boolean z = aLambdaS40S0010000_33.z0;
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = R.id.ez5;
        }
        updateConstraint.topToTop = i;
        if (!z) {
            i2 = R.id.ez5;
        }
        updateConstraint.bottomToBottom = i2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S0010000_33 aLambdaS40S0010000_33, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setLoop(false);
        if (!aLambdaS40S0010000_33.z0) {
            build.setMute(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS40S0010000_33 aLambdaS40S0010000_33, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setLoop(false);
        if (!aLambdaS40S0010000_33.z0) {
            build.setMute(true);
        }
        build.setSubTag("nearby_video_present");
        return Unit.INSTANCE;
    }
}
