package com.ss.android.ugc.aweme.im.streak.settings;

import X.C0UTD;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_streak_switch_text_config")
/* loaded from: classes13.dex */
public final class ImStreakSwitchTextConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C0UTD LIZ = new C0UTD("连续聊天火花", "已设置隐藏火花", "显示连续聊天火花", "连续聊天火花", "已设置隐藏火花", "显示连续聊天火花");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(728));

    public static C0UTD LIZ() {
        return (C0UTD) LIZIZ.getValue();
    }
}
