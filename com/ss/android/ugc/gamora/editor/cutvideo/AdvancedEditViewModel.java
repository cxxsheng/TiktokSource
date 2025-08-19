package com.ss.android.ugc.gamora.editor.cutvideo;

import X.C693740R2z;
import X.InterfaceC709110Rkw;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.ALambdaS27S0010000_17;

/* loaded from: classes10.dex */
public final class AdvancedEditViewModel extends JediViewModel<EditCutVideoState> implements InterfaceC709110Rkw {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditCutVideoState(new C693740R2z(), null, null);
    }

    @Override // X.InterfaceC709110Rkw
    public final void rR(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 21));
    }
}
