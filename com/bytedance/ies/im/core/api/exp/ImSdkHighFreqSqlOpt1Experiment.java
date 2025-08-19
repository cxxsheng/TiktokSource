package com.bytedance.ies.im.core.api.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_sdk_high_freq_sql_opt_1")
/* loaded from: classes31.dex */
public final class ImSdkHighFreqSqlOpt1Experiment {

    @Group(isDefault = true, value = "关闭")
    public static final boolean DISABLE = false;

    @Group("开启")
    public static final boolean ENABLE = true;
    public static final ImSdkHighFreqSqlOpt1Experiment INSTANCE = new ImSdkHighFreqSqlOpt1Experiment();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(224));

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
