package com.bytedance.android.window.shop.product.utils;

import X.AbstractC608550Nn8;
import X.C608610NnE;
import X.C608620NnF;
import android.view.View;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.utils.WindowBstReport;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowBstReport {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(Map input) {
        Intrinsics.checkNotNullParameter(input, "input");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : input.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key instanceof String) {
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }

    public static void LIZLLL(View view, String btm, WindowV2ProductItemVO item, C608610NnE reporter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
        bstItemBuilder.setBtm(btm);
        bstItemBuilder.setEvent("click_product");
        bstItemBuilder.setRuleKey("shopping");
        String str = item.b;
        if (str == null) {
            str = item.a;
        }
        bstItemBuilder.setUniqueKey(str);
        bstItemBuilder.setReporter(reporter);
        BstSDK.INSTANCE.clickTrack(bstItemBuilder.build());
    }

    public static void LJ(View view, String btm, WindowV2ProductItemVO item, C608620NnF reporter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
        bstItemBuilder.setBtm(btm);
        bstItemBuilder.setEvent("show_product");
        bstItemBuilder.setRuleKey("shopping");
        String str = item.b;
        if (str == null) {
            str = item.a;
        }
        bstItemBuilder.setUniqueKey(str);
        bstItemBuilder.setReporter(reporter);
        BstSDK.INSTANCE.autoShowTrack(bstItemBuilder.build());
    }

    public static void LIZJ(View view, String btm, BtmItemBuilder btmItemBuilder, WindowV2ProductItemVO item, AbstractC608550Nn8 reporter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(btmItemBuilder, "btmItemBuilder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
        bstItemBuilder.setBtm(btm);
        bstItemBuilder.setBtmItemBuilder(btmItemBuilder);
        bstItemBuilder.setEvent("click_product");
        bstItemBuilder.setRuleKey("shopping");
        String str = item.b;
        if (str == null) {
            str = item.a;
        }
        bstItemBuilder.setUniqueKey(str);
        bstItemBuilder.setReporter(reporter);
        BstSDK.INSTANCE.clickTrack(bstItemBuilder.build());
    }

    public static void LJFF(View view, String btm, WindowV2ProductItemVO item, WindowLayoutType windowLayoutType, Map eventParams, ECWindowViewModel viewModel, BaseWindowTabViewModel tabViewModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
        LIZIZ(view, "click_product", btm, item, windowLayoutType, eventParams, viewModel, tabViewModel, new WindowBstReport$reportWindowClickByBstV2$1(BstSDK.INSTANCE));
    }

    public static void LJI(View view, String btm, WindowV2ProductItemVO item, WindowLayoutType windowLayoutType, Map eventParams, ECWindowViewModel viewModel, BaseWindowTabViewModel tabViewModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
        LIZIZ(view, "show_product", btm, item, windowLayoutType, eventParams, viewModel, tabViewModel, new WindowBstReport$reportWindowShowByBstV2$1(BstSDK.INSTANCE));
    }

    public static void LIZIZ(View view, String str, String str2, final WindowV2ProductItemVO windowV2ProductItemVO, final WindowLayoutType windowLayoutType, final Map map, final ECWindowViewModel eCWindowViewModel, final BaseWindowTabViewModel baseWindowTabViewModel, Function1 function1) {
        BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
        bstItemBuilder.setBtm(str2);
        bstItemBuilder.setEvent(str);
        bstItemBuilder.setRuleKey("shopping");
        String str3 = windowV2ProductItemVO.b;
        if (str3 == null) {
            str3 = windowV2ProductItemVO.a;
        }
        bstItemBuilder.setUniqueKey(str3);
        bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0Nmz
            @Override // com.bytedance.android.bst.api.IBstReporter
            public final void report(String eventName, Map<Object, ? extends Object> params) {
                String str4;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                ECWindowViewModel eCWindowViewModel2 = eCWindowViewModel;
                BaseWindowTabViewModel baseWindowTabViewModel2 = baseWindowTabViewModel;
                WindowV2ProductItemVO windowV2ProductItemVO2 = windowV2ProductItemVO;
                WindowLayoutType windowLayoutType2 = windowLayoutType;
                if (!(baseWindowTabViewModel2 instanceof BaseWindowTabViewModel) || baseWindowTabViewModel2 == null || (str4 = baseWindowTabViewModel2.f) == null) {
                    str4 = "";
                }
                eCWindowViewModel2.doAnyEventAction(eventName, MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(C608410Nmu.LIZ(eCWindowViewModel2, baseWindowTabViewModel2, windowV2ProductItemVO2, windowLayoutType2, str4, null), map), WindowBstReport.LIZ(params)), TuplesKt.to("bst_group_type", "product"), TuplesKt.to("bst_tag", "bst_tag"), TuplesKt.to("use_bst_v2", Boolean.TRUE));
            }
        });
        function1.invoke(bstItemBuilder.build());
    }
}
