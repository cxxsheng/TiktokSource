package com.ss.android.ugc.aweme.sticker.root;

import X.C0RHL;
import X.InterfaceC696300RCv;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickerFeatureChallengeManager implements InterfaceC696300RCv {
    public final C0RHL LIZ;

    @Override // X.InterfaceC696300RCv
    public final String LIZ() {
        return this.LIZ.fc0().LIZ();
    }

    public StickerFeatureChallengeManager(C0RHL stickerApi) {
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        this.LIZ = stickerApi;
    }

    @Override // X.InterfaceC696300RCv
    public final void LIZIZ(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.fc0().LIZIZ(new ALambdaS847S0100000_16(listener, (Function0<Unit>) 844));
    }
}
