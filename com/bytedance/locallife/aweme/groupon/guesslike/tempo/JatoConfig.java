package com.bytedance.locallife.aweme.groupon.guesslike.tempo;

import X.C996050buy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class JatoConfig {
    public final String LIZ;
    public final Lazy LIZIZ;

    public final C996050buy LIZ() {
        return (C996050buy) this.LIZIZ.getValue();
    }

    public JatoConfig(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 144));
    }
}
