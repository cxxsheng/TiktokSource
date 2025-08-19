package com.ss.android.ugc.aweme.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("image_load_opt")
/* loaded from: classes32.dex */
public final class ImageOptAB {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "image_load_opt", 31744, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(391));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(392));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(393));

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
