package com.bytedance.ies.im.core.api.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.PullConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("pull_user_msg_opt")
/* loaded from: classes37.dex */
public final class PullConfigAb {

    @Group(isDefault = true, value = "线上,无优化")
    public static final PullConfig LIZ = new PullConfig(true, 200, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(38));
}
