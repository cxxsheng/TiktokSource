package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("tool_aigc_prop_support_reload")
/* loaded from: classes9.dex */
public final class AIGCEffectSupportReload {

    @Group("DYEH ugc特效")
    public static final int[] LIZ = {19};
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z = false;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(191));
        LIZIZ = lazy;
        if (((int[]) lazy.getValue()).length == 0) {
            z = true;
        }
        LIZJ = true ^ z;
    }
}
