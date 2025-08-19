package com.ss.android.ugc.aweme.teen.creation.edit.gesture;

import X.C693740R2z;
import X.InterfaceC722120SEd;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS0S0000003_17;

/* loaded from: classes10.dex */
public final class EditGestureViewModel extends JediViewModel<EditGestureState> implements InterfaceC722120SEd {
    @Override // X.InterfaceC722120SEd
    public final void Xd() {
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(94));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditGestureState(null, null, null, new C693740R2z());
    }

    public final void Yk1(float f, float f2, float f3) {
        setState(new ALambdaS0S0000003_17(f, f2, f3, 0));
    }
}
