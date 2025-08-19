package com.bytedance.android.shopping.anchorv3.commentv2.base;

import X.C11KZ;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CommentApiCenter {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(181));

    public final List<C11KZ> LIZIZ() {
        return (List) this.LIZ.getValue();
    }

    public final void LIZ(C11KZ api) {
        Intrinsics.checkNotNullParameter(api, "api");
        if (LIZIZ().contains(api)) {
            return;
        }
        LIZIZ().add(api);
    }
}
