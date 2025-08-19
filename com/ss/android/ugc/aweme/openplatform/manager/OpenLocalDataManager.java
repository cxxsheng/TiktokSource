package com.ss.android.ugc.aweme.openplatform.manager;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OpenLocalDataManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(181));

    public static Keva LIZ() {
        Keva keva = (Keva) LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(keva, "<get-repo>(...)");
        return keva;
    }
}
