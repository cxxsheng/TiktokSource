package com.ss.android.ugc.gamora.editor.filter.indicator;

import X.C693740R2z;
import X.InterfaceC720500S7x;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS7S0120000_16;

/* loaded from: classes9.dex */
public final class EditFilterIndicatorViewModel extends JediViewModel<EditFilterIndicatorState> implements InterfaceC720500S7x {
    public boolean a;
    public boolean b = true;
    public boolean c = true;

    @Override // X.InterfaceC720500S7x
    public final void dd1() {
        setStateImmediate(AFLambdaS371S0000000_16.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditFilterIndicatorState(true, true, null, new C693740R2z());
    }

    @Override // X.InterfaceC720500S7x
    public final void tf1() {
        setStateImmediate(AFLambdaS371S0000000_16.get$arr$(509));
    }

    @Override // X.InterfaceC720500S7x
    public final void IJ0(FilterBean filterBean, boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        setState(new ALambdaS7S0120000_16(z, z2, filterBean, 3));
    }
}
