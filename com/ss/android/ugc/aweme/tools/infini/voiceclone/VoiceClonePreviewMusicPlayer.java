package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.C1DQ2;
import X.InterfaceC2237951Cbm;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class VoiceClonePreviewMusicPlayer {
    public final String LIZ;
    public final Lazy LIZIZ;
    public InterfaceC2237951Cbm LIZJ;
    public boolean LIZLLL;

    public final C1DQ2 LIZ() {
        return (C1DQ2) this.LIZIZ.getValue();
    }

    public final void LIZIZ() {
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            if (LIZ() == null) {
                return;
            }
            if (LIZ().isPlaying()) {
                LIZ().pause();
            }
            LIZ().release();
        }
    }

    public final void LIZJ(InfiniVoiceCloneComponent$initPreviewAudioPlayer$3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
    }

    public VoiceClonePreviewMusicPlayer(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(795));
    }
}
