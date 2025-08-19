package com.ss.android.ugc.aweme.servicimpl.aigc;

import X.C1FEY;
import X.InterfaceC21600519Yq;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCDownloader {
    public static final String LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(521));

    static {
        String sAigcDir = C1FEY.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(sAigcDir, "sAigcDir");
        LIZIZ = sAigcDir;
    }

    public final InterfaceC21600519Yq LIZ() {
        return (InterfaceC21600519Yq) this.LIZ.getValue();
    }
}
