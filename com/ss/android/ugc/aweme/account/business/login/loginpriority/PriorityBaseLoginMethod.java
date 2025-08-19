package com.ss.android.ugc.aweme.account.business.login.loginpriority;

import X.C0X1W;
import X.C798350VDi;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.login.LoginFlowFactory;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class PriorityBaseLoginMethod {
    public final BaseDYLoginActivity LIZ;
    public Step LIZIZ;
    public Step LIZJ;
    public final Lazy LIZLLL;

    public boolean LIZ() {
        return this instanceof C798350VDi;
    }

    public abstract Step LIZJ();

    public final boolean LIZLLL() {
        return ((Boolean) this.LIZLLL.getValue()).booleanValue();
    }

    public void LJI() {
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        BaseDYLoginActivity baseDYLoginActivity = this.LIZ;
        String string = baseDYLoginActivity.getString(R.string.__res_0x7f1101c4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxToastV2.LJFF(baseDYLoginActivity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
    }

    public PriorityBaseLoginMethod(BaseDYLoginActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        Step step = Step.NONE;
        this.LIZIZ = step;
        this.LIZJ = step;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 138));
    }

    public void LJIIIZ(Bundle bundle) {
        Intent intent;
        C0X1W.LIZ(this.LIZ.w4());
        if (bundle == null && ((intent = this.LIZ.getIntent()) == null || (bundle = intent.getExtras()) == null)) {
            bundle = new Bundle();
        }
        bundle.putBoolean("replace_from_start_fragment", true);
        this.LIZ.q4(LoginFlowFactory.LIZJ.LIZJ(LIZJ(), bundle), bundle);
    }

    public void LJIIIIZZ(BaseAccountLoginFragment baseAccountLoginFragment, DowngradeType downgradeType, Bundle bundle) {
        Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
        if (downgradeType == DowngradeType.FAIL_DOWNGRADE) {
            if (baseAccountLoginFragment != null) {
                baseAccountLoginFragment.ZV(LIZJ(), bundle);
            }
        } else {
            if (baseAccountLoginFragment == null) {
                return;
            }
            baseAccountLoginFragment.jW(LIZJ(), bundle);
        }
    }

    public final void LJII(BaseAccountLoginFragment baseAccountLoginFragment, boolean z, DowngradeType downgradeType, Bundle bundle) {
        Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
        if (z) {
            LJIIIZ(bundle);
        } else {
            LJIIIIZZ(baseAccountLoginFragment, downgradeType, bundle);
        }
    }

    public final void LIZIZ(BaseAccountLoginFragment baseAccountLoginFragment, boolean z, DowngradeType downgradeType, Bundle bundle) {
        Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
        PriorityBaseLoginMethod priorityBaseLoginMethod = (PriorityBaseLoginMethod) ((LinkedHashMap) this.LIZ.B4().LJII).get(this.LIZIZ);
        if (priorityBaseLoginMethod != null) {
            priorityBaseLoginMethod.LJ(baseAccountLoginFragment, z, downgradeType, bundle);
        }
    }

    public void LJ(BaseAccountLoginFragment baseAccountLoginFragment, boolean z, DowngradeType downgradeType, Bundle bundle) {
        Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
        if (LIZ()) {
            LJII(baseAccountLoginFragment, z, downgradeType, bundle);
        } else {
            LIZIZ(baseAccountLoginFragment, z, downgradeType, bundle);
        }
    }
}
