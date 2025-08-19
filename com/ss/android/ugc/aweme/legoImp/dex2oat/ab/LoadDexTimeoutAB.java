package com.ss.android.ugc.aweme.legoImp.dex2oat.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("load_dex_timeout_ab")
/* loaded from: classes.dex */
public final class LoadDexTimeoutAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LoadDexTimeoutAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.legoImp.dex2oat.ab.LoadDexTimeoutAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = LoadDexTimeoutAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "load_dex_timeout_ab", "com/ss/android/ugc/aweme/legoImp/dex2oat/ab/LoadDexTimeoutAB", "default"));
        }
    });

    public static long LIZ(long j) {
        int iIntValue = ((Number) LIZ.getValue()).intValue() % 10000;
        if (iIntValue > 0) {
            return iIntValue;
        }
        return j;
    }
}
