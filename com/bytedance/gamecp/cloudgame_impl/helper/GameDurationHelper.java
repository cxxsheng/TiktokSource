package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C125C;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameDurationHelper extends AbstractC197420125v {
    public final Lazy c;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
    }

    @Override // X.AbstractC197420125v
    public final void LJ() {
        ((C125C) this.c.getValue()).LIZ();
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        ((C125C) this.c.getValue()).onPlaySuccess();
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        ((C125C) this.c.getValue()).restart();
    }

    @Override // X.AbstractC197420125v
    public final void LJI(boolean z) {
        if (!z) {
            ((C125C) this.c.getValue()).LIZIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameDurationHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(241));
    }
}
