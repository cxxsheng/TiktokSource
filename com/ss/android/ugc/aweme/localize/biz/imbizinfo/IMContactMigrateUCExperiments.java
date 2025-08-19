package com.ss.android.ugc.aweme.localize.biz.imbizinfo;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@ABKey("enable_imuser_uc_migrate")
/* loaded from: classes54.dex */
public final class IMContactMigrateUCExperiments {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(256));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && ((Boolean) UcTableIMBizInfoEnableSettings.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
