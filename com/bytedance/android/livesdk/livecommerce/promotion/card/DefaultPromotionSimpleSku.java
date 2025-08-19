package com.bytedance.android.livesdk.livecommerce.promotion.card;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DefaultPromotionSimpleSku implements IPromotionSimpleSku {
    public static final DefaultPromotionSimpleSku INSTANCE = new DefaultPromotionSimpleSku();

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionSimpleSku
    public final Pair<String[], Long> getSelectedSkuState(String promotionId) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        return null;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionSimpleSku
    public final void updateSkuRestoreStateMap(String promotionId, String[] selectedSkuIdList, long j) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(selectedSkuIdList, "selectedSkuIdList");
    }
}
