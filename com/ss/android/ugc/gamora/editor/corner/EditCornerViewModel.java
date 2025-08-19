package com.ss.android.ugc.gamora.editor.corner;

import X.C693740R2z;
import X.InterfaceC711470Rok;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS31S0001000_16;

/* loaded from: classes9.dex */
public final class EditCornerViewModel extends JediViewModel<EditCornerState> implements InterfaceC711470Rok {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditCornerState(null, null, null, new C693740R2z());
    }

    @Override // X.InterfaceC711470Rok
    public final void e71() {
        setState(AFLambdaS371S0000000_16.get$arr$(506));
    }

    public final void Yk1(int i) {
        setState(new ALambdaS31S0001000_16(i, 24));
    }

    public final void Zk1(int i) {
        setState(new ALambdaS31S0001000_16(i, 25));
    }

    @Override // X.InterfaceC711470Rok
    public final void mB0(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 70));
    }
}
