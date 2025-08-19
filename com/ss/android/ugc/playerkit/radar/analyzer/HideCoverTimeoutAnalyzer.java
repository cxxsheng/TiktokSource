package com.ss.android.ugc.playerkit.radar.analyzer;

import X.C13Y1;
import X.C13Y4;
import X.C13Y9;
import X.C20059413Tx;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HideCoverTimeoutAnalyzer extends C13Y4 {
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public final Function0<Unit> LJIIIIZZ;

    @Override // X.C13Y4, X.C13Y2
    public final void LJFF() {
        this.LJI = true;
    }

    @Override // X.C13Y4, X.C13Y2
    public final void hideCover() {
        this.LJ = false;
    }

    @Override // X.C13Y4, X.C13Y2
    public final void showCover() {
        this.LJ = true;
    }

    @Override // X.C13Y4, X.C13Y2
    public final void LJI() {
        this.LJI = false;
        this.LJII = false;
    }

    @Override // X.C13Y4, X.C13Y2
    public final void LIZJ() {
        QmiHandler.removeCallbacks2(C20059413Tx.LJ, new C13Y9(this.LJIIIIZZ));
        this.LJFF = false;
    }

    @Override // X.C13Y2
    public final void LJ() {
        this.LJII = true;
        QmiHandler.removeCallbacks2(C20059413Tx.LJ, new C13Y9(this.LJIIIIZZ));
    }

    @Override // X.C13Y4, X.C13Y2
    public final void onRenderFirstFrame() {
        if (this.LJ && this.LJFF) {
            C20059413Tx.LJ.postDelayed(new C13Y9(this.LJIIIIZZ), 300L);
        }
    }

    @Override // X.C13Y4, X.C13Y2
    public final void LIZ(String str) {
        this.LJFF = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HideCoverTimeoutAnalyzer(C13Y1 playEvent) {
        super(playEvent);
        Intrinsics.checkNotNullParameter(playEvent, "playEvent");
        this.LJIIIIZZ = new ALambdaS871S0100000_40(this, 284);
    }
}
