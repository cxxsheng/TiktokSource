package com.bytedance.android.shopping.mall.homepage.preload;

import X.C0NAF;
import android.content.Context;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PreInitCreateLynxViewTask4AnnieX implements C0NAF<Object> {
    public static volatile boolean LIZJ;
    public final Context LIZ;
    public final Lazy LIZIZ;

    @Override // X.C0NAF
    public final boolean LIZ() {
        return false;
    }

    @Override // X.C0NAF
    public final Object LIZIZ(Map<String, ? extends Object> map) {
        return null;
    }

    public PreInitCreateLynxViewTask4AnnieX(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(322));
    }
}
