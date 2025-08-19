package com.ss.android.ugc.aweme.im.streak.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@SettingsKey("im_streak_label_click_config")
/* loaded from: classes38.dex */
public final class StreakLabelClickSettings {

    @Group(isDefault = true, value = "不可点击默认配置")
    public static final String[] LIZ = {"chat_setting", "single_session_cell", "group_session_cell"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(197));
}
