package com.ss.android.ugc.aweme.effect.editeffect.timeEffect;

import X.AbstractC714940RuL;
import X.C0S1H;
import X.C714470Rta;
import X.C714970RuO;
import X.C715310Ruw;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class UpdateMusicParamAction extends AbstractC714940RuL {
    public final Function0<C0S1H> LIZIZ;
    public final Function0<C714470Rta> LIZJ;

    @Override // X.AbstractC714940RuL
    public final void LIZJ(C714970RuO c714970RuO) {
    }

    @Override // X.AbstractC714940RuL
    public final void LIZIZ(C714970RuO c714970RuO) {
        C715310Ruw.LIZLLL("", this.LIZIZ.invoke(), new ALambdaS901S0100000_17(this, 70));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UpdateMusicParamAction(Function0<? extends C0S1H> veEditorProvider, Function0<C714470Rta> musicParamProvider) {
        super(veEditorProvider);
        Intrinsics.checkNotNullParameter(veEditorProvider, "veEditorProvider");
        Intrinsics.checkNotNullParameter(musicParamProvider, "musicParamProvider");
        this.LIZIZ = veEditorProvider;
        this.LIZJ = musicParamProvider;
    }
}
