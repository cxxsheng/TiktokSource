package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction;

import X.C776702tu;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("feed_interaction_button_category_map")
/* loaded from: classes12.dex */
public final class FeedInteractionButtonCategoryMap {

    @Group(isDefault = true, value = "默认值")
    public static final C776702tu LIZ = new C776702tu(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"video_abstract", "video_chapter", "video_summary", "video_ai_desc", "video_notes", "video_notes_v2", "video_full_summary"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"playlet_iaa", "playlet_iaa_next", "playlet_vip", "playlet_collect", "playlet_pre_access", "lvideo_iaa", "lvideo_selection"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(489));
}
