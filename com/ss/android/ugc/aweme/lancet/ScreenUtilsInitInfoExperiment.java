package com.ss.android.ugc.aweme.lancet;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("screen_utils_init_info_experiment")
/* loaded from: classes33.dex */
public final class ScreenUtilsInitInfoExperiment {

    @Group("默认关闭")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "默认打开")
    public static final boolean ENABLE = true;
    public static final ScreenUtilsInitInfoExperiment INSTANCE = new ScreenUtilsInitInfoExperiment();
    public static final Lazy isEnabled$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(407));

    public final boolean isEnabled() {
        return ((Boolean) isEnabled$delegate.getValue()).booleanValue();
    }
}
