package com.ss.android.ugc.aweme.im.abtest;

import X.C1846110y22;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_ban_floating_setting")
/* loaded from: classes31.dex */
public final class IMBanFloatingTipSetting {

    @Group(isDefault = true, value = "默认值")
    public static final C1846110y22 LIZ = new C1846110y22(true, "账号状态异常，消息发送失败", "查看详情");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(274));
}
