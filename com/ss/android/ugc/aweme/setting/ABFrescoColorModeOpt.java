package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("fresco_color_mode_opt")
/* loaded from: classes22.dex */
public final class ABFrescoColorModeOpt {

    @Group(isDefault = true, value = "线上逻辑")
    public static final boolean disable = false;
    public static final ABFrescoColorModeOpt INSTANCE = new ABFrescoColorModeOpt();

    @Group("优化")
    public static final boolean enable = true;
    public static final Lazy opt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(495));

    public final boolean getDisable() {
        return disable;
    }

    public final boolean getEnable() {
        return enable;
    }

    public final boolean getOpt() {
        return ((Boolean) opt$delegate.getValue()).booleanValue();
    }
}
