package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("search_vs_video_card_type_name")
/* loaded from: classes17.dex */
public final class SearchVsCardNameSettings {

    @Group(isDefault = true, value = "默认列表")
    public static final String[] LIZ = {"douyin_vs_video_card", "dyhuodong_barrage_live", "dyhuodong_blank_card", "dyhuodong_barrage_replay"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(841));
}
