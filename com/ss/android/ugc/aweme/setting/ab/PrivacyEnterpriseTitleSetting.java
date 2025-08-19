package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_b2c_operating_status_configuration")
/* loaded from: classes13.dex */
public final class PrivacyEnterpriseTitleSetting {

    @Group(isDefault = true, value = "默认值")
    public static final EnterPriseTitleConfig LIZ = new EnterPriseTitleConfig(new TitleConfig("对非朋友展示在线状态", "关闭后，非互关好友无法在私信页看到企业号的在线状态。此功能可体现当前企业号的活跃度，提升用户开口留资意愿"), new TitleConfig("展示近期咨询人数", "关闭后，用户无法在私信页看到过去 7 天咨询的新用户数，此功能可体现当前企业号的咨询热度，提升用户开口留资意愿"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(884));
}
