package com.bytedance.locallife.aweme.groupon.experiment;

import X.C987920bhr;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("groupon_new_tti_image_check_config")
/* loaded from: classes17.dex */
public final class GrouponNewTtiImageCheckConfig {

    @Group(isDefault = true, value = "对照组")
    public static final C987920bhr LIZ;
    public static final Lazy LIZIZ;

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new C987920bhr(bool, bool);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(102));
    }
}
