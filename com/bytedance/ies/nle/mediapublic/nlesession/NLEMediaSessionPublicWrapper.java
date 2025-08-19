package com.bytedance.ies.nle.mediapublic.nlesession;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NLEMediaSessionPublicWrapper {
    public final NLEMediaConfig LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;

    public final NLEPlayerPublic LIZ() {
        return (NLEPlayerPublic) this.LIZJ.getValue();
    }

    public final NLEMediaSessionWrapper LIZIZ() {
        return (NLEMediaSessionWrapper) this.LIZIZ.getValue();
    }

    public final void LIZJ(NLEModel nLEModel) {
        if (this.LIZ.LIZLLL()) {
            synchronized (LIZIZ()) {
                LIZIZ().LJ(nLEModel);
            }
            return;
        }
        LIZIZ().LJ(nLEModel);
    }

    public NLEMediaSessionPublicWrapper(NLEMediaConfig mediaConfig, NLEEditor nLEEditor) {
        Intrinsics.checkNotNullParameter(mediaConfig, "mediaConfig");
        this.LIZ = mediaConfig;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 45));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS550S0200000_25(this, nLEEditor, 14));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 41));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 42));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 39));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 44));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 38));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS550S0200000_25(this, nLEEditor, 13));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 46));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 36));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 37));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 43));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 40));
    }
}
