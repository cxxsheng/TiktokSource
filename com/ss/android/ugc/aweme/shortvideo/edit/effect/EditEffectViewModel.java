package com.ss.android.ugc.aweme.shortvideo.edit.effect;

import X.C693740R2z;
import X.InterfaceC709170Rl2;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS52S0010000_53;
import kotlin.jvm.internal.ALambdaS61S0001000_53;

/* loaded from: classes50.dex */
public final class EditEffectViewModel extends JediViewModel<EditEffectState> implements InterfaceC709170Rl2 {
    @Override // X.InterfaceC709170Rl2
    public final void C60() {
        setStateImmediate(AFLambdaS413S0000000_53.get$arr$(328));
    }

    @Override // X.InterfaceC709170Rl2
    public final void Hz() {
        setStateImmediate(AFLambdaS413S0000000_53.get$arr$(325));
    }

    @Override // X.InterfaceC709170Rl2
    public final void TN() {
        setStateImmediate(AFLambdaS413S0000000_53.get$arr$(327));
    }

    @Override // X.InterfaceC709170Rl2
    public final void hide() {
        setStateImmediate(AFLambdaS413S0000000_53.get$arr$(326));
    }

    @Override // X.InterfaceC709170Rl2
    public final void show() {
        setStateImmediate(AFLambdaS413S0000000_53.get$arr$(329));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditEffectState(new C693740R2z(), null, null, null, null, null, null);
    }

    public final void Yk1(boolean z) {
        setStateImmediate(new ALambdaS52S0010000_53(z, 10));
    }

    @Override // X.InterfaceC709170Rl2
    public final void of(int i) {
        setStateImmediate(new ALambdaS61S0001000_53(i, 3));
    }
}
