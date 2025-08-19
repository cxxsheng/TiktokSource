package com.bytedance.android.livesdk.livecommerce.promotion.card;

import com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LivePromotionCardArgumentKt {
    public static final LivePromotionCardArgument.BtmInfo toBtmInfo(IPromotionListItemBtmHandler iPromotionListItemBtmHandler, boolean z) {
        Intrinsics.checkNotNullParameter(iPromotionListItemBtmHandler, "<this>");
        return new LivePromotionCardArgument.BtmInfo(IPromotionListItemBtmHandler.DefaultImpls.getItemBtm$default(iPromotionListItemBtmHandler, null, 1, null), iPromotionListItemBtmHandler.getAddCartBtm(null), iPromotionListItemBtmHandler.getStepperBtm(null), IPromotionListItemBtmHandler.DefaultImpls.getButtonBtm$default(iPromotionListItemBtmHandler, null, 1, null), iPromotionListItemBtmHandler.getMatchingBtm(null), iPromotionListItemBtmHandler.getSimpleSkuBtm(null), iPromotionListItemBtmHandler.getGivenProductBtm(null), iPromotionListItemBtmHandler.getPlayBackBtm(null), iPromotionListItemBtmHandler.get3DBtm(null), null, null, z, 1536, null);
    }
}
