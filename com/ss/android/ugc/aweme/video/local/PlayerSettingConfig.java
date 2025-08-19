package com.ss.android.ugc.aweme.video.local;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PlayerSettingConfig {
    public static final Lazy LIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1415));
        LIZ = lazy;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).getBoolean("useSurfaceView", false);
    }
}
