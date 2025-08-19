package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("im_sdk_split_migrate_opt")
/* loaded from: classes17.dex */
public final class ImSdkSplitMigrateOpt {

    @Group(isDefault = true, value = "线上")
    public static final int DISABLE = 0;

    @Group("启用优化")
    public static final int ENABLE = 1;
    public static final ImSdkSplitMigrateOpt INSTANCE = new ImSdkSplitMigrateOpt();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(29));

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
