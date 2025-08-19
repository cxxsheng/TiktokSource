package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("search_idapt_card_enter_from_setting")
/* loaded from: classes13.dex */
public final class SearchIdaptCardEnterFromSetting {
    public static final ArrayList<String> LIZ;

    @Group(isDefault = true, value = "默认")
    public static final ArrayList<String> LIZIZ;
    public static final Lazy LIZJ;

    static {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("multi_poi_search_card", "multi_product_search_card");
        LIZ = arrayListArrayListOf;
        LIZIZ = arrayListArrayListOf;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(461));
    }

    public static boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return ((ArrayList) LIZJ.getValue()).contains(str);
    }
}
