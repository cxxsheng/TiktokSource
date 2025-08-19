package com.ss.android.ugc.aweme.ad.base.exp;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("ad_alog_level_config")
/* loaded from: classes.dex */
public final class AdALogLevelExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdALogLevelExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ad.base.exp.AdALogLevelExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AdALogLevelExp.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(-1, "ad_alog_level_config", "com/ss/android/ugc/aweme/ad/base/exp/AdALogLevelExp", "ExpGroup1"));
        }
    });

    @JvmStatic
    public static final boolean LIZ(int i) {
        if (((Number) LIZ.getValue()).intValue() <= i) {
            return true;
        }
        return false;
    }
}
