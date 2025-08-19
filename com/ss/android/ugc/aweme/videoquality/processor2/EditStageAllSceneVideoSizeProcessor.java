package com.ss.android.ugc.aweme.videoquality.processor2;

import X.C0SFV;
import X.C1I2A;
import X.C1IAV;
import X.C1IAW;
import X.C756540TfF;
import kotlin.jvm.internal.ALambdaS116S0110000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class EditStageAllSceneVideoSizeProcessor implements C0SFV {
    public final C756540TfF LIZ;
    public final String LIZIZ;

    @Override // X.C0SFV
    public final int getCanvasVideoHeight() {
        C1I2A c1i2a = new C1I2A(new C1IAW(this.LIZIZ));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 178));
        C1IAV c1iav = (C1IAV) c1i2a.LIZ();
        return c1iav.LJFF.getValue(c1iav, C1IAV.LJIIIIZZ[3]).intValue();
    }

    @Override // X.C0SFV
    public final int getCanvasVideoWidth() {
        C1I2A c1i2a = new C1I2A(new C1IAW(this.LIZIZ));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 179));
        C1IAV c1iav = (C1IAV) c1i2a.LIZ();
        return c1iav.LJ.getValue(c1iav, C1IAV.LJIIIIZZ[2]).intValue();
    }

    @Override // X.C0SFV
    public final int getCompileVideoHeight() {
        C1I2A c1i2a = new C1I2A(new C1IAW(this.LIZIZ));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 180));
        C1IAV c1iav = (C1IAV) c1i2a.LIZ();
        return c1iav.LJII.getValue(c1iav, C1IAV.LJIIIIZZ[5]).intValue();
    }

    @Override // X.C0SFV
    public final int getCompileVideoWidth() {
        C1I2A c1i2a = new C1I2A(new C1IAW(this.LIZIZ));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 181));
        C1IAV c1iav = (C1IAV) c1i2a.LIZ();
        return c1iav.LJI.getValue(c1iav, C1IAV.LJIIIIZZ[4]).intValue();
    }

    public EditStageAllSceneVideoSizeProcessor(C756540TfF initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LIZIZ = "EditStage:VideoSize";
    }

    @Override // X.C0SFV
    public final int getSourceVideoHeight(boolean z) {
        C1I2A c1i2a = new C1I2A(new C1IAW(this.LIZIZ));
        c1i2a.LIZIZ(new ALambdaS116S0110000_52(this, z, 4));
        C1IAV c1iav = (C1IAV) c1i2a.LIZ();
        return c1iav.LIZLLL.getValue(c1iav, C1IAV.LJIIIIZZ[1]).intValue();
    }

    @Override // X.C0SFV
    public final int getSourceVideoWidth(boolean z) {
        C1I2A c1i2a = new C1I2A(new C1IAW(this.LIZIZ));
        c1i2a.LIZIZ(new ALambdaS116S0110000_52(this, z, 5));
        C1IAV c1iav = (C1IAV) c1i2a.LIZ();
        return c1iav.LIZJ.getValue(c1iav, C1IAV.LJIIIIZZ[0]).intValue();
    }

    @Override // X.C0SFV
    public final void updateCompiledSize(boolean z, boolean z2) {
        this.LIZ.LIZ.updateCompiledSize(z, z2);
    }
}
