package com.ss.android.ugc.aweme.specact.pendant.view;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("enable_pendant_drag")
/* loaded from: classes44.dex */
public final class PendantCanDrag {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(651));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(652));
    public static final Lazy LIZJ;
    public static final boolean LIZLLL;

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(653));
        LIZJ = lazy;
        if (((Number) lazy.getValue()).intValue() != 3) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL = z;
    }
}
