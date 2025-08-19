package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("pull_extend_overdraw_opt")
/* loaded from: classes35.dex */
public final class ABPullExtendOverdrawOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(630));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
