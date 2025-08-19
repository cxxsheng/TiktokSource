package com.ss.android.ugc.aweme.shortvideo.ui.component;

import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.ALambdaS26S0010000_16;

/* loaded from: classes9.dex */
public final class RecordPermissionViewModel extends BaseJediViewModel<RecordPermissionStates> {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new RecordPermissionStates(false, false, false, false);
    }

    public final void cl1(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 56));
    }

    public final void dl1(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 57));
    }

    public final void el1(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 58));
    }
}
