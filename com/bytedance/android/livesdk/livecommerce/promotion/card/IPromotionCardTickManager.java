package com.bytedance.android.livesdk.livecommerce.promotion.card;

import com.bytedance.android.shopping.api.common.TickListener;

/* loaded from: classes7.dex */
public interface IPromotionCardTickManager {
    void registerTickListener(TickListener tickListener);

    void unRegisterTickListener(TickListener tickListener);
}
