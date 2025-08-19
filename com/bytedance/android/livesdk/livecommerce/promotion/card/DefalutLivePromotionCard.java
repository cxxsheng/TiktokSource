package com.bytedance.android.livesdk.livecommerce.promotion.card;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DefalutLivePromotionCard implements ILivePromotionCard {
    public final Context a;

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final void LLLIL(PromotionParams promotionParams, UpdateType updateType) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(updateType, "updateType");
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final PromotionParams getPromotion() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final void release() {
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final void updateUIConfig(Map<PromotionCardModuleName, IPromotionUIConfig.Style> config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final Map<PromotionCardModuleName, IPromotionUIConfig.Style> getUIConfig() {
        return MapsKt__MapsKt.emptyMap();
    }

    public DefalutLivePromotionCard(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final View getView(PromotionCardModuleName module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return new View(this.a);
    }
}
