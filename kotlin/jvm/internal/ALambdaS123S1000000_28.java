package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS123S1000000_28 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS123S1000000_28 aLambdaS123S1000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        String str = aLambdaS123S1000000_28.s0;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        TeenageModeManagerNew.LJIIIZ = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS123S1000000_28 aLambdaS123S1000000_28) {
        FYPAnimationDelayExperiment.LIZ.remove(aLambdaS123S1000000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS123S1000000_28 aLambdaS123S1000000_28) {
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        String str = aLambdaS123S1000000_28.s0;
        teenageModeManager.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        TeenageModeManager.LJIIJJI = str;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1000000_28(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
