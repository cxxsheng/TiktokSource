package com.ss.android.ugc.aweme.familiar.landing.component;

import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C788130Up6;
import X.InterfaceC1659480tB1;
import X.InterfaceC2209291BSa;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MPFFeedFamiliarAbilityComponent extends BaseComponent<ViewModel> implements InterfaceC1659480tB1 {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFFeedFamiliarAbilityComponent";
    }

    @Override // X.InterfaceC1659480tB1
    public final boolean LLIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (BaseMainPageExperimentHelper.LIZ()) {
            MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
            Intrinsics.checkNotNull(mainActivityTabServiceLJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.service.MainActivityTabService");
            if (mainActivityTabServiceLJI.isUnderMainTab(getActivity()) && (getActivity() instanceof IMainActivity) && (C0M1D.LIZ(getActivity()).getCurFragment() instanceof InterfaceC2209291BSa)) {
                return FamiliarTabService.INSTANCE.baseService().LLILL();
            }
            return false;
        }
        return MainActivityTabServiceImpl.LJI().LLIIL(activity);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && getActivity() != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC1659480tB1.class, this, activity);
        }
    }
}
