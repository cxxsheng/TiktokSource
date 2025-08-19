package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_sdk_slow_db_op_cost_limit")
/* loaded from: classes6.dex */
public final class ImSdkSlowDbOpCostLimitSettings {

    @Group(isDefault = true, value = "默认10s")
    public static final long DEFAULT = 10000;
    public static final ImSdkSlowDbOpCostLimitSettings INSTANCE = new ImSdkSlowDbOpCostLimitSettings();
    public static final Lazy limit$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(31));

    public final long getLimit() {
        return ((Number) limit$delegate.getValue()).longValue();
    }
}
