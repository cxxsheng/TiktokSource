package com.ss.android.ugc.aweme.profile.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

@ABKey("profile_scrollable_layout_react_config")
/* loaded from: classes47.dex */
public final class ProfileNestedScrollOptExp {

    @Group(isDefault = true, value = "线上样式")
    public static final ProfileNestedScrollConfig LIZ = new ProfileNestedScrollConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(418));

    @JvmStatic
    public static final boolean LIZ() {
        return ((ProfileNestedScrollConfig) LIZIZ.getValue()).getEnabled();
    }
}
