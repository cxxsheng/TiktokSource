package com.bytedance.locallife.aweme.groupon.guesslike.perf.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("life_recommend_card_channel_list")
/* loaded from: classes17.dex */
public final class LifeMallRecommendChannelListSetting {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("nearby_dual");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(114));
}
