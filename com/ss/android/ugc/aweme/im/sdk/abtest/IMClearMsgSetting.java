package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C396230FYs;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@ABKey("im_clear_msg_setting")
/* loaded from: classes54.dex */
public final class IMClearMsgSetting {

    @Group(isDefault = true, value = "默认")
    public static final C396230FYs LIZ = new C396230FYs("该聊天记录将在你的所有登录设备上同步清空，无法恢复", "确认清空聊天记录", "取消", "已清空聊天记录", "清空失败，请重试");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(221));
}
