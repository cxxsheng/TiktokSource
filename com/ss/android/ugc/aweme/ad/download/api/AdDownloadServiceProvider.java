package com.ss.android.ugc.aweme.ad.download.api;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AdDownloadServiceProvider {
    public static final Lazy LIZ;

    public static final IAdDownloadService getIMPL() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAdDownloadService) value;
    }

    static {
        new AdDownloadServiceProvider();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(334));
    }
}
