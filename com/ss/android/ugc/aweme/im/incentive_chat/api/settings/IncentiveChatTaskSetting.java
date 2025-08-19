package com.ss.android.ugc.aweme.im.incentive_chat.api.settings;

import X.C1849330y7E;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_incentive_task_settings")
/* loaded from: classes31.dex */
public final class IncentiveChatTaskSetting {

    @Group(isDefault = true, value = "默认")
    public static final C1849330y7E LIZ = new C1849330y7E(Boolean.TRUE, Boolean.TRUE, "捎句话", "获得分享奖励", 3, 600, "开启聊天通知，及时收到对方消息", "开启得现金", "暂不");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(386));

    public static boolean LIZ() {
        if (Intrinsics.areEqual(((C1849330y7E) LIZIZ.getValue()).LIZ(), Boolean.TRUE) && IncentiveChatEntranceSetting.LIZIZ()) {
            return true;
        }
        return false;
    }
}
