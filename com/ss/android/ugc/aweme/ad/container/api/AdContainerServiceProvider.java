package com.ss.android.ugc.aweme.ad.container.api;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdContainerServiceProvider {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(226));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(225));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(224));

    @JvmStatic
    public static final IAdContainerService LIZ() {
        IAdContainerService iAdContainerServiceLIZIZ = LIZIZ();
        Intrinsics.checkNotNull(iAdContainerServiceLIZIZ);
        return iAdContainerServiceLIZIZ;
    }

    public static final IAdContainerService LIZIZ() {
        return (IAdContainerService) LIZ.getValue();
    }
}
