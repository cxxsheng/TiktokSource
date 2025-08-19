package com.ss.android.ugc.aweme.pad_impl.icon_modify;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class PadIconModifyLocalCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(448));

    public static void LIZ(int i) {
        ((Keva) LIZ.getValue()).storeInt("pad_modify_stage", i);
    }
}
