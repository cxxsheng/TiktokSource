package com.ss.android.ugc.aweme.im.sdk.core.registry;

import X.AbstractC20457614uZ;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class IMTemplateManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(530));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(531));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(532));

    public static void LIZ() {
        if (IMServiceInitOptAB.LJI()) {
            ((AbstractC20457614uZ) LIZIZ.getValue()).run();
            ((AbstractC20457614uZ) LIZ.getValue()).run();
            ((AbstractC20457614uZ) LIZJ.getValue()).run();
        }
    }
}
