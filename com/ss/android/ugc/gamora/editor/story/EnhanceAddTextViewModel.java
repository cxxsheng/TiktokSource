package com.ss.android.ugc.gamora.editor.story;

import X.C0R30;
import X.C0REH;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;

/* loaded from: classes9.dex */
public final class EnhanceAddTextViewModel extends JediViewModel<EnhanceAddTextState> implements C0REH {
    public final void Yk1() {
        setState(AFLambdaS371S0000000_16.get$arr$(515));
    }

    public final void Zk1() {
        setState(AFLambdaS371S0000000_16.get$arr$(516));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EnhanceAddTextState(new C0R30(), new JediBooleanEvent(false));
    }
}
