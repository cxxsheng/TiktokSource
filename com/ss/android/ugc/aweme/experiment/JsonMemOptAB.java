package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("json_mem_opt_ab")
/* loaded from: classes.dex */
public final class JsonMemOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JsonMemOptAB$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.JsonMemOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "json_mem_opt_ab", 31744, 0));
        }
    });

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if ((LIZ() & 1) > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final float LIZIZ() {
        int iLIZ = (LIZ() & 384) >> 7;
        if (iLIZ == 0) {
            return 0.5f;
        }
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ != 3) {
                    return 0.5f;
                }
                return 0.8f;
            }
            return 0.7f;
        }
        return 0.6f;
    }
}
