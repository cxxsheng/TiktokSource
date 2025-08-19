package com.bytedance.android.shopping.buynow.slice;

import X.C351360DjH;
import X.C351380DjJ;
import X.C352810Dlc;
import X.C599240NVn;
import android.content.Context;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.buynow.BuyNowBizCode;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowTemplateMgr {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(BuyNowViewModel viewModel, BuyNowBizCode bizCode) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        C352810Dlc.LJ(viewModel.c, "runtime_error", "BuyNowTemplateMgr-registerCustomManagerPoolCreator", new ALambdaS838S0100000_7(bizCode, 506));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static void LIZ(Context context, BuyNowBizCode buynowBizCode, boolean z) {
        String str;
        SlcGeckoChannelPreloadInfo slcGeckoChannelPreloadInfo;
        List<C351380DjJ> list;
        ?? EmptyList;
        List<SlcTemplatePreloadInfo> list2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buynowBizCode, "buynowBizCode");
        if (BuyNowPerformanceOpt.LJIIIZ()) {
            if (!z) {
                BuyNowPerformanceOpt.LJIIJ(buynowBizCode);
                return;
            }
            return;
        }
        if (buynowBizCode == BuyNowBizCode.YATA_SKUBUY) {
            str = "ultimate_buynow";
        } else {
            str = "single_normal_product";
        }
        C351360DjH buy_now_slice_template_preload = ECSettingKeys.getBUY_NOW_SLICE_TEMPLATE_PRELOAD();
        List list3 = null;
        if (buy_now_slice_template_preload.LIZIZ()) {
            Map<String, List<C351380DjJ>> mapLIZJ = buy_now_slice_template_preload.LIZJ();
            if (mapLIZJ != null && (list = mapLIZJ.get(str)) != null) {
                ArrayList arrayList = new ArrayList();
                for (C351380DjJ c351380DjJ : list) {
                    int iLIZIZ = c351380DjJ.LIZIZ();
                    Map<String, List<SlcTemplatePreloadInfo>> mapLIZ = buy_now_slice_template_preload.LIZ();
                    if (mapLIZ != null && (list2 = mapLIZ.get(c351380DjJ.LIZ())) != null) {
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        for (SlcTemplatePreloadInfo slcTemplatePreloadInfo : list2) {
                            EmptyList.add(new SlcTemplatePreloadInfo(slcTemplatePreloadInfo.getName(), slcTemplatePreloadInfo.getUrl(), slcTemplatePreloadInfo.getNum() * iLIZIZ));
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) EmptyList);
                }
                list3 = CollectionsKt___CollectionsKt.toList(arrayList);
            }
            slcGeckoChannelPreloadInfo = new SlcGeckoChannelPreloadInfo(list3, null, false);
        } else {
            slcGeckoChannelPreloadInfo = new SlcGeckoChannelPreloadInfo(null, null, false);
        }
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, buynowBizCode.getValue(), "ecom_buynow_card_template", C599240NVn.LIZIZ(context), new ALambdaS838S0100000_7(slcGeckoChannelPreloadInfo, 505), null, 16, null);
    }
}
