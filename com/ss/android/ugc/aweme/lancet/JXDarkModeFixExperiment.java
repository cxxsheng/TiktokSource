package com.ss.android.ugc.aweme.lancet;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("jx_dark_mode_fix")
/* loaded from: classes40.dex */
public final class JXDarkModeFixExperiment {

    @Group("关闭")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "默认打开")
    public static final boolean ENABLE = true;
    public static final JXDarkModeFixExperiment INSTANCE = new JXDarkModeFixExperiment();
    public static final Lazy isEnabled$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(700));

    public final boolean isEnabled() {
        return ((Boolean) isEnabled$delegate.getValue()).booleanValue();
    }
}
