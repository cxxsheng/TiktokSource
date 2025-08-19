package com.ss.android.ugc.aweme.feed.ui.bottom.constants;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

@ABKey("reading_bar_scenes")
/* loaded from: classes.dex */
public final class ReadingBarSceneSwitchAB {
    public static final ReadingBarSceneSwitchAB LIZ = new ReadingBarSceneSwitchAB();

    @Group(isDefault = true, value = "对照组,只打开推荐feed开关")
    public static final int[] ONLY_RECOMMEND = {1};
    public static final Map<String, Integer> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_hot", 1), TuplesKt.to("homepage_follow", 2), TuplesKt.to("nearby", 3), TuplesKt.to("homepage_fresh", 3), TuplesKt.to("general_search", 4), TuplesKt.to("personal_homepage", 5), TuplesKt.to("others_homepage", 6), TuplesKt.to("homepage_familiar", 7));
}
