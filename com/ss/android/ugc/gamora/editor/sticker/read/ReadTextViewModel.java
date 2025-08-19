package com.ss.android.ugc.gamora.editor.sticker.read;

import X.C693630R2o;
import X.C963890b56;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.ALambdaS934S0100000_50;

/* loaded from: classes47.dex */
public final class ReadTextViewModel extends BaseJediViewModel<ReadTextState> {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ReadTextState(null);
    }

    public final void cl1(C693630R2o<C963890b56> c693630R2o) {
        setState(new ALambdaS934S0100000_50(c693630R2o, (C693630R2o<C963890b56>) 273));
    }
}
