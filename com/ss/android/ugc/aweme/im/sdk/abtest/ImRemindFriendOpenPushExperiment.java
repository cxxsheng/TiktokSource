package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("AWEIMRemindFriendOpenPushSender")
/* loaded from: classes29.dex */
public final class ImRemindFriendOpenPushExperiment {

    @Group(isDefault = true, value = "线上样式")
    public static final RemindFriendOpenPushConfig LIZ = new RemindFriendOpenPushConfig(0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(578));
}
