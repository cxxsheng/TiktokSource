package com.ss.android.ugc.aweme.aicreation;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

/* loaded from: classes9.dex */
public final class AICreationAlbumLegalHintKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(53));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(54));

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static void LIZIZ() {
        ((Keva) LIZ.getValue()).storeBoolean("should_show_legal_hint", false);
    }
}
