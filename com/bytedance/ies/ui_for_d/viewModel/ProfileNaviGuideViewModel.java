package com.bytedance.ies.ui_for_d.viewModel;

import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;

/* loaded from: classes42.dex */
public final class ProfileNaviGuideViewModel extends BaseJediViewModel<ProfileNaviGuideState> {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ProfileNaviGuideState(false);
    }

    public final void cl1() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(65));
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(66));
    }
}
