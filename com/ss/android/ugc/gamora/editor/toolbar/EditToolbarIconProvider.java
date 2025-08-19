package com.ss.android.ugc.gamora.editor.toolbar;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class EditToolbarIconProvider {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(942));

    @JvmStatic
    public static final int LIZ(int i, int i2) {
        Function1<Integer, Integer> function1 = ((LightEditToolIconHolder) LIZ.getValue()).LIZ.get(Integer.valueOf(i));
        if (function1 != null) {
            return function1.invoke(Integer.valueOf(i2)).intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No IconProvider registered for given type ");
        sb.append(i);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
