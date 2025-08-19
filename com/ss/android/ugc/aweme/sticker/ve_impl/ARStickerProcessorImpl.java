package com.ss.android.ugc.aweme.sticker.ve_impl;

import X.C1HRJ;
import X.InterfaceC699570RPk;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ARStickerProcessorImpl implements InterfaceC699570RPk {
    public final IEffectController LIZ;
    public final ICameraController LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC699570RPk
    public final int LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // X.InterfaceC699570RPk
    public final C1HRJ LJIIL() {
        return (C1HRJ) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC699570RPk
    public final void LJIIJJI(boolean z) {
        this.LIZ.LJIIJJI(z);
    }

    public ARStickerProcessorImpl(IEffectController effectController, ICameraController cameraController) {
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        this.LIZ = effectController;
        this.LIZIZ = cameraController;
        new HashMap();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 893));
    }
}
