package com.ss.android.ugc.aweme.im.streak.pet.settings;

import X.C0URS;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_streak_achieve_page_matcher")
/* loaded from: classes13.dex */
public final class IMStreakAchievePageMatcher {

    @Group(isDefault = true, value = "默认配置")
    public static final C0URS LIZ = new C0URS(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"im_commerce_reactlynx", "im_flame_reactlynx"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"react_popup_fire_achievement/template.js", "popup_pet_space_achievement/template.js"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(724));
}
