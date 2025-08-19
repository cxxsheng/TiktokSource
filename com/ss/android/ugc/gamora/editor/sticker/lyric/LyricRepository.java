package com.ss.android.ugc.gamora.editor.sticker.lyric;

import X.C0GU1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LyricRepository {
    public final Function0<C0GU1> LIZ;
    public final Lazy LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public LyricRepository(Function0<? extends C0GU1> effectPlatformCreator) {
        Intrinsics.checkNotNullParameter(effectPlatformCreator, "effectPlatformCreator");
        this.LIZ = effectPlatformCreator;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 508));
    }
}
