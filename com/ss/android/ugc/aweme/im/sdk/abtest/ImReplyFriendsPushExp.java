package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1747370vSm;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_after_reply_push_guide")
/* loaded from: classes29.dex */
public final class ImReplyFriendsPushExp {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "im_after_reply_push_guide", 31744, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(579));

    public static C1747370vSm LIZ() {
        return (C1747370vSm) LIZIZ.getValue();
    }
}
