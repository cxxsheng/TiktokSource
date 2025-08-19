package com.ss.android.ugc.dynamic.commerce.core;

import X.C0RBT;
import X.C706280RgN;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import X.InterfaceC697230RGk;
import Y.AConsumerS103S0100000_16;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EffectMessageController {
    public final InterfaceC697230RGk LIZ;
    public final InterfaceC687550QrG LIZIZ;
    public final InterfaceC692890Qzs LIZJ;
    public final C706280RgN LIZLLL;
    public final IEffectController LJ;
    public final C0RBT LJFF;
    public int LJI;

    public EffectMessageController(InterfaceC697230RGk stickerApiComponent, InterfaceC687550QrG cameraApiComponent, InterfaceC692890Qzs recordApiComponent, C706280RgN bulletViewProvider) {
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(recordApiComponent, "recordApiComponent");
        Intrinsics.checkNotNullParameter(bulletViewProvider, "bulletViewProvider");
        this.LIZ = stickerApiComponent;
        this.LIZIZ = cameraApiComponent;
        this.LIZJ = recordApiComponent;
        this.LIZLLL = bulletViewProvider;
        this.LJ = cameraApiComponent.l0().getEffectController();
        this.LJFF = stickerApiComponent.De();
        this.LJI = -1;
        stickerApiComponent.J5().subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 1181), 73));
    }
}
