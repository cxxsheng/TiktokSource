package com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice;

import X.C599240NVn;
import android.content.Context;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.slice.api.ISliceInitService;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;

/* loaded from: classes7.dex */
public final class ECLiveSliceHelper {
    public static boolean LIZ;
    public static final SlcGeckoChannelPreloadInfo LIZIZ;

    public static void LIZ() {
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        ISliceInitService iSliceInitService = (ISliceInitService) ECSdk.INSTANCE.getService(ISliceInitService.class);
        if (iSliceInitService != null) {
            iSliceInitService.initSlice();
        }
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "ec_live", "ecom_live_slice", C599240NVn.LIZIZ(applicationContext), AFLambdaS311S0000000_14.get$arr$(189), null, 16, null);
    }

    public static void LIZIZ() {
        if (LIZ) {
            return;
        }
        SliceRender sliceRender = SliceRender.INSTANCE;
        sliceRender.registerCustomElement("IESECLiveAtmosphere", AFLambdaS368S0000000_14.get$arr$(92));
        sliceRender.registerCustomElement("IESECLiveAuctionBidAtmosphere", AFLambdaS368S0000000_14.get$arr$(93));
        sliceRender.registerCustomElement("IESECLiveAuctionBidAtmosphereV2", AFLambdaS368S0000000_14.get$arr$(94));
        sliceRender.registerCustomElement("IESECLivePriceLabel", AFLambdaS368S0000000_14.get$arr$(95));
        LIZ = true;
    }

    static {
        List<String> ec_live_pop_card_slice_template = ECLiveABUtils.INSTANCE.getEC_LIVE_POP_CARD_SLICE_TEMPLATE();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ec_live_pop_card_slice_template, 10));
        for (String str : ec_live_pop_card_slice_template) {
            arrayList.add(new SlcTemplatePreloadInfo(str, str, 1));
        }
        ArrayList arrayList2 = new ArrayList();
        CollectionsKt.toCollection(arrayList, arrayList2);
        LIZIZ = new SlcGeckoChannelPreloadInfo(arrayList2, null, false);
    }
}
