package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("life_search_force_display_light_mode_ui_enter_from_list")
/* loaded from: classes20.dex */
public final class LifeForceLightModeSetting {
    public static final ArrayList<String> LIZ;

    @Group(isDefault = true, value = "默认")
    public static final ArrayList<String> LIZIZ;
    public static final Lazy LIZJ;

    static {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("homepage_life", "life_mall_channel", "life_dual_idpt", "poi_page", "product_page", "multi_poi_search_card", "search_life_toufang", "checkin_page");
        LIZ = arrayListArrayListOf;
        LIZIZ = arrayListArrayListOf;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(74));
    }
}
