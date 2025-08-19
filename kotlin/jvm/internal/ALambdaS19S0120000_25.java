package kotlin.jvm.internal;

import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public class ALambdaS19S0120000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S0120000_25 aLambdaS19S0120000_25) {
        ((VideoCountPresenter) aLambdaS19S0120000_25.l0).hidePendant(aLambdaS19S0120000_25.z2, aLambdaS19S0120000_25.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S0120000_25 aLambdaS19S0120000_25) {
        ((VideoCountPresenter) aLambdaS19S0120000_25.l0).showPendant(aLambdaS19S0120000_25.z2, aLambdaS19S0120000_25.z1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0120000_25(VideoCountPresenter videoCountPresenter, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoCountPresenter;
        this.z2 = z;
        this.z1 = z2;
    }
}
