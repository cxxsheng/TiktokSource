package com.bytedance.ies.im.core.api.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.PullMsgConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("pull_user_msg_opt_v2")
/* loaded from: classes37.dex */
public final class PullMsgConfigAb {

    @Group(isDefault = true, value = "线上,无优化")
    public static final PullMsgConfig LIZ = new PullMsgConfig(false, false, 0, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(39));
}
