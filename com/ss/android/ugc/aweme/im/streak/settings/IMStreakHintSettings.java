package com.ss.android.ugc.aweme.im.streak.settings;

import X.C776160UPz;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_streak_hint_config")
/* loaded from: classes13.dex */
public final class IMStreakHintSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C776160UPz LIZ = new C776160UPz("再连续聊{NEED_DAYS}天，恢复{DAYS}天火花", "火花即将消失，去聊天点亮");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(726));
}
