package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C12O2;
import X.C12O3;
import X.C1BQH;
import X.C1BSU;
import X.C1BXO;
import X.C1E7Q;
import X.C21637619fP;
import X.C2401111IsM;
import X.C788130Up6;
import X.InterfaceC1339830krS;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tools.external.hometab.bottom.PublishButton;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes40.dex */
public final class MPFShotDynamicIconComponent extends BaseComponent<ViewModel> implements InterfaceC1339830krS {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFShotDynamicIconComponent";
    }

    @Override // X.InterfaceC1339830krS
    public final int Rc1(C12O3 c12o3) {
        return C12O2.LJFF(c12o3, false, false);
    }

    @Override // X.InterfaceC1339830krS
    public final int TS0(PublishButton publishButton) {
        return C12O2.LJFF(publishButton, true, true);
    }

    @Override // X.InterfaceC1339830krS
    public final boolean y7(String str) {
        FragmentActivity fragmentActivity;
        C1BQH c1bqhLIZ;
        C1BSU c1bsu;
        C1BQH c1bqhLIZ2;
        C1BXO c1bxo;
        AhaUtil.Companion.activity().getClass();
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) mainActivity;
        } else {
            fragmentActivity = null;
        }
        if (C1E7Q.LIZIZ.LIZ() && TextUtils.equals(str, "HOME") && C21637619fP.LIZ.LIZLLL(fragmentActivity)) {
            return true;
        }
        if (TextUtils.equals(str, "FAMILIAR")) {
            if (fragmentActivity != null && (c1bqhLIZ2 = C0M1D.LIZ(fragmentActivity)) != null) {
                ActivityResultCaller activityResultCallerCQ0 = c1bqhLIZ2.cQ0("FAMILIAR");
                if ((activityResultCallerCQ0 instanceof C1BXO) && (c1bxo = (C1BXO) activityResultCallerCQ0) != null) {
                    return c1bxo.e();
                }
                return false;
            }
            return false;
        }
        if (TextUtils.equals(str, "DUOSHAN_DISCOVERY")) {
            if (fragmentActivity != null && (c1bqhLIZ = C0M1D.LIZ(fragmentActivity)) != null) {
                ActivityResultCaller activityResultCallerCQ02 = c1bqhLIZ.cQ0("DUOSHAN_DISCOVERY");
                if ((activityResultCallerCQ02 instanceof C1BSU) && (c1bsu = (C1BSU) activityResultCallerCQ02) != null) {
                    return c1bsu.e();
                }
                return false;
            }
            return false;
        }
        if ((!TextUtils.equals(str, "NEARBY") || !C2401111IsM.LIZIZ.LJJIL()) && !TextUtils.equals(str, "HOME") && !TextUtils.equals(str, "FAMILIAR") && !TextUtils.equals(str, "FOLLOW")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZIZ(InterfaceC1339830krS.class, this, "HomeShotDynamicIconAbility");
        }
    }
}
