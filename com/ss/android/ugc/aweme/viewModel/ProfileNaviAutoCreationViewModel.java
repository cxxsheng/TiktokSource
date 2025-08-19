package com.ss.android.ugc.aweme.viewModel;

import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;

/* loaded from: classes42.dex */
public final class ProfileNaviAutoCreationViewModel extends BaseJediViewModel<ProfileNaviAutoCreationState> {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ProfileNaviAutoCreationState(false, null, false, false, false, null, null);
    }
}
