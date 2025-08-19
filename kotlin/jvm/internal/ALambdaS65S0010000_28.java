package kotlin.jvm.internal;

import X.C1315900kEr;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS65S0010000_28 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS65S0010000_28 aLambdaS65S0010000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS65S0010000_28 aLambdaS65S0010000_28) {
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        boolean z = aLambdaS65S0010000_28.z0;
        teenageModeManager.getClass();
        TeenageModeManager.LJI = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS65S0010000_28 aLambdaS65S0010000_28) {
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        boolean z = aLambdaS65S0010000_28.z0;
        teenageModeManager.getClass();
        TeenageModeManager.LJIIJ = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS65S0010000_28 aLambdaS65S0010000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeManagerNew.LJIIIIZZ = aLambdaS65S0010000_28.z0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS65S0010000_28 aLambdaS65S0010000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        boolean z = aLambdaS65S0010000_28.z0;
        if (z != TeenageModeManagerNew.LJIILIIL) {
            TeenageModeManagerNew.LJIILIIL = z;
            TeenModeSpHelper.LIZ().storeBoolean("teen_mode_quick_entrance", z);
            EventBusWrapper.post(new C1315900kEr());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS65S0010000_28 aLambdaS65S0010000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        boolean z = aLambdaS65S0010000_28.z0;
        if (z != TeenageModeManagerNew.LJIILIIL) {
            TeenageModeManagerNew.LJIILIIL = z;
            TeenModeSpHelper.LIZ().storeBoolean("teen_mode_quick_entrance", z);
            EventBusWrapper.post(new C1315900kEr());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS65S0010000_28 aLambdaS65S0010000_28) {
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        boolean z = aLambdaS65S0010000_28.z0;
        teenageModeManager.getClass();
        if (z != TeenageModeManager.LJIILJJIL) {
            TeenageModeManager.LJIILJJIL = z;
            TeenModeSpHelper.LIZ().storeBoolean("teen_mode_quick_entrance", z);
            EventBusWrapper.post(new C1315900kEr());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS65S0010000_28 aLambdaS65S0010000_28) {
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        boolean z = aLambdaS65S0010000_28.z0;
        teenageModeManager.getClass();
        if (z != TeenageModeManager.LJIILJJIL) {
            TeenageModeManager.LJIILJJIL = z;
            TeenModeSpHelper.LIZ().storeBoolean("teen_mode_quick_entrance", z);
            EventBusWrapper.post(new C1315900kEr());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0010000_28(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
