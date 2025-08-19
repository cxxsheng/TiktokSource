package com.ss.android.ugc.aweme.im.streak.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.streak.constant.StreakLevel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("im_streak_text_color_config")
/* loaded from: classes36.dex */
public final class StreakTextColorSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(StreakLevel.LEVEL_NORMAL.getLevel(), "#FFFF4C13"), TuplesKt.to(StreakLevel.LEVEL_GREEN.getLevel(), "#FF4FD22A"), TuplesKt.to(StreakLevel.LEVEL_PURPLE.getLevel(), "#FF9662FF"), TuplesKt.to(StreakLevel.LEVEL_BLUE.getLevel(), "#FF2EBCC8"), TuplesKt.to(StreakLevel.LEVEL_CLOSE_FRIEND.getLevel(), "#FF9662FF"), TuplesKt.to(StreakLevel.LEVEL_NEW_FRIEND.getLevel(), "#FF51B154"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(581));
}
