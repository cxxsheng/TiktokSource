package com.ss.android.ugc.aweme.search.components.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_filter_item_preload")
/* loaded from: classes20.dex */
public final class SearchFilterItemPreloadExperiment {
    public static final Lazy LIZ;

    static {
        FilterItemPreloadConfig filterItemPreloadConfig = new FilterItemPreloadConfig();
        TabFilterItemPreloadConfig tabFilterItemPreloadConfig = new TabFilterItemPreloadConfig();
        tabFilterItemPreloadConfig.setEnable(true);
        ArrayList<FilterItemConfig> arrayList = new ArrayList<>();
        FilterItemConfig filterItemConfig = new FilterItemConfig();
        filterItemConfig.setCount(3);
        filterItemConfig.setComponentId("c_dropdown_with_multiple_column");
        arrayList.add(filterItemConfig);
        FilterItemConfig filterItemConfig2 = new FilterItemConfig();
        filterItemConfig2.setCount(3);
        filterItemConfig2.setComponentId("c_vertical_line");
        arrayList.add(filterItemConfig2);
        FilterItemConfig filterItemConfig3 = new FilterItemConfig();
        filterItemConfig3.setCount(5);
        filterItemConfig3.setComponentId("c_default");
        arrayList.add(filterItemConfig3);
        FilterItemConfig filterItemConfig4 = new FilterItemConfig();
        filterItemConfig4.setCount(1);
        filterItemConfig4.setComponentId("c_dropdown_text_default");
        arrayList.add(filterItemConfig4);
        FilterItemConfig filterItemConfig5 = new FilterItemConfig();
        filterItemConfig5.setCount(1);
        filterItemConfig5.setComponentId("c_address_edit_board");
        arrayList.add(filterItemConfig5);
        FilterItemConfig filterItemConfig6 = new FilterItemConfig();
        filterItemConfig6.setCount(1);
        filterItemConfig6.setComponentId("c_calendar_select_board");
        arrayList.add(filterItemConfig6);
        FilterItemConfig filterItemConfig7 = new FilterItemConfig();
        filterItemConfig7.setCount(1);
        filterItemConfig7.setComponentId("c_city_select_board");
        arrayList.add(filterItemConfig7);
        FilterItemConfig filterItemConfig8 = new FilterItemConfig();
        filterItemConfig8.setCount(1);
        filterItemConfig8.setComponentId("c_dropdown_with_multiple_column_and_bar");
        arrayList.add(filterItemConfig8);
        FilterItemConfig filterItemConfig9 = new FilterItemConfig();
        filterItemConfig9.setCount(1);
        filterItemConfig9.setComponentId("c_select_board");
        arrayList.add(filterItemConfig9);
        tabFilterItemPreloadConfig.setConfig(arrayList);
        filterItemPreloadConfig.setPoi(tabFilterItemPreloadConfig);
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(708));
    }
}
