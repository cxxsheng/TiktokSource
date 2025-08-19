package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("im_sdk_high_freq_sql_opt_2")
/* loaded from: classes.dex */
public final class ImSdkHighFreqSqlOpt2Experiment {

    @Group(isDefault = true, value = "关闭")
    public static final boolean DISABLE = false;

    @Group("开启")
    public static final boolean ENABLE = true;
    public static final ImSdkHighFreqSqlOpt2Experiment INSTANCE = new ImSdkHighFreqSqlOpt2Experiment();
}
