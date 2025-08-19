package com.bytedance.ies.ui_for_d.viewModel;

import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.services.clonex.LightInteractModel;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS5S2110000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviVirtualRoleViewModel extends BaseJediViewModel<ProfileNaviVirtualRoleState> {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ProfileNaviVirtualRoleState(null, null, null, null, false, false, false);
    }

    public final void cl1() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(73));
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(74));
    }

    public final void dl1() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(75));
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(76));
    }

    public final void el1(String userName, String userState, List interactList, boolean z) {
        Intrinsics.checkNotNullParameter(interactList, "interactList");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(userState, "userState");
        setStateImmediate(new ALambdaS5S2110000_46(userName, userState, (String) interactList, (List<LightInteractModel>) z, false));
    }
}
