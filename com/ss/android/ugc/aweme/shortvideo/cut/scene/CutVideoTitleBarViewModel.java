package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.ALambdaS26S0010000_16;

/* loaded from: classes9.dex */
public final class CutVideoTitleBarViewModel extends BaseJediViewModel<CutVideoTitleBarState> {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CutVideoTitleBarState(null, null, null, null, null);
    }

    public final void cl1(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 27));
    }
}
