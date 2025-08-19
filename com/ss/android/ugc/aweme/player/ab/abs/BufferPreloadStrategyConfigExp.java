package com.ss.android.ugc.aweme.player.ab.abs;

import X.C01HC;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("buffer_preload_strategy_config")
/* loaded from: classes.dex */
public final class BufferPreloadStrategyConfigExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<C01HC>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.BufferPreloadStrategyConfigExp$bufferPreloadStrategyConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01HC invoke() {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = BufferPreloadStrategyConfigExp.LIZ;
            return (C01HC) aBManager.getValueSafely(true, "buffer_preload_strategy_config", 31744, C01HC.class, null);
        }
    });
}
