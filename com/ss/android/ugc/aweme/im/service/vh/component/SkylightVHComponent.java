package com.ss.android.ugc.aweme.im.service.vh.component;

import X.AbstractC1852350yC6;
import X.InterfaceC1852260yBx;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class SkylightVHComponent<S extends InterfaceC1852260yBx> extends AbstractC1852350yC6<S> {
    public boolean LJIIJ = true;

    public void LJJZZI(int i) {
    }

    @Override // X.AbstractC1852350yC6
    public void LJJLIIIJILLIZJL(UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LJIIJ = true;
    }

    @Override // X.AbstractC1852350yC6
    public void LJJZZIII(S state, UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJZZIII(state, from);
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 802);
        if (this.LJIIJ) {
            aLambdaS867S0100000_36.invoke();
            this.LJIIJ = false;
        }
    }
}
