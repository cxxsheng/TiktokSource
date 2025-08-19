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
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@SettingsKey("im_streak_use_simplify_text_scene_config")
/* loaded from: classes19.dex */
public final class StreakLabelTextSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, ArrayList<String>> LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(StreakLevel.LEVEL_TO_RECOVER.getLevel(), CollectionsKt__CollectionsKt.arrayListOf("more_share", "more_share_contact_select", "more_long_press", "more_long_press_contact_select", "inner_push", "notification", "friend_list", "close_friends_moment", "homepage_familiar", "homepage_hot", "others_homepage", "profile_visit", "im_share", "im_share_contact_select", "create_group", "create_group_contact_select", "has_join_group", "edit_page_share", "chat_detail_setting", "message_search")));
    public static final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("more_share", "more_long_press");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(337));
}
