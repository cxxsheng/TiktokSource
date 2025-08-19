package com.bytedance.android.shopping.mall.homepage.tools;

import X.C284590Ays;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallLoginController {
    public final Context LIZ;
    public final Lazy LIZIZ;

    public final C284590Ays LIZ() {
        return (C284590Ays) this.LIZIZ.getValue();
    }

    public ECMallLoginController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 345));
    }
}
