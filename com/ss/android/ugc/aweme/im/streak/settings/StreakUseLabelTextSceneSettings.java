package com.ss.android.ugc.aweme.im.streak.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.streak.constant.StreakLevel;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@SettingsKey("im_streak_use_label_text_scene_config")
/* loaded from: classes19.dex */
public final class StreakUseLabelTextSceneSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, ArrayList<String>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(StreakLevel.LEVEL_TO_RECOVER.getLevel(), CollectionsKt__CollectionsKt.arrayListOf("single_title_bar", "group_title_bar", "chat_half", "single_session_cell", "group_session_cell")), TuplesKt.to(StreakLevel.LEVEL_GRAY.getLevel(), CollectionsKt__CollectionsKt.arrayListOf("single_title_bar", "group_title_bar", "chat_half", "single_session_cell", "group_session_cell")), TuplesKt.to(StreakLevel.LEVEL_RECOVER_NORMAL.getLevel(), CollectionsKt__CollectionsKt.arrayListOf("single_title_bar", "group_title_bar", "chat_half", "single_session_cell", "group_session_cell")));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(338));
}
