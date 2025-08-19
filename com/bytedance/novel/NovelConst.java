package com.bytedance.novel;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class NovelConst {
    public static final NovelConst INSTANCE = new NovelConst();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(142));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(141));

    public final String getHOST() {
        return (String) LIZ.getValue();
    }
}
