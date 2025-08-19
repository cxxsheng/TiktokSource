package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;

/* loaded from: classes42.dex */
public final class CutVideoEditViewModel extends BaseJediViewModel<CutVideoEditState> {
    public int a;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CutVideoEditState(null, null, null, null, null);
    }
}
