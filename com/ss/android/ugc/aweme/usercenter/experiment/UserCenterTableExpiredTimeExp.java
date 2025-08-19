package com.ss.android.ugc.aweme.usercenter.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@ABKey("user_center_table_expire_time")
/* loaded from: classes54.dex */
public final class UserCenterTableExpiredTimeExp {
    public static final Lazy LIZ;

    static {
        new TableExpiredTimeConfig(21600L);
        LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS304S0000000_8.get$arr$(368));
    }
}
