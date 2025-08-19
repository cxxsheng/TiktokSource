package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

@SettingsKey("search_cards_with_divider")
/* loaded from: classes4.dex */
public final class SearchCardsWithDividerSettings {

    @Group(isDefault = true, value = "默认卡片列表")
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("100017");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(454));
}
