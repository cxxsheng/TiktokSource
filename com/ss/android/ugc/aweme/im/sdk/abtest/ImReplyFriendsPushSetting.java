package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1747370vSm;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_after_reply_push_guide_setting")
/* loaded from: classes29.dex */
public final class ImReplyFriendsPushSetting {

    @Group(isDefault = true, value = "默认")
    public static final C1747370vSm LIZ = new C1747370vSm(10800, 3, 2592000, 5, "开启朋友通知，及时查看回复", "开启", "开启朋友通知", "不错过朋友的消息", "开启");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(580));
}
