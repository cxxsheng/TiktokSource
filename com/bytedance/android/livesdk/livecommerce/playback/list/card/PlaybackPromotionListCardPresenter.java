package com.bytedance.android.livesdk.livecommerce.playback.list.card;

import X.C0OGW;
import X.C0OP6;
import X.C620420OEz;
import com.bytedance.android.ec.common.api.IItemListHandler;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class PlaybackPromotionListCardPresenter extends QPresenter implements IItemListHandler {
    public final PlaybackPromotionListCardModule a;
    public final C620420OEz b;
    public ILivePromotionCard c;
    public final Lazy d;

    @Override // com.bytedance.android.ec.common.api.IItemListHandler
    public final void LLLZIIL(C0OP6 promotion) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
    }

    @Override // com.bytedance.android.ec.common.api.IItemListHandler
    public final void refreshItem(String promotionId) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ILivePromotionCard iLivePromotionCard = this.c;
        if (iLivePromotionCard != null) {
            iLivePromotionCard.release();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C0OGW c0ogw;
        ILivePromotionCard iLivePromotionCard;
        if (this.c == null) {
            ILivePromotionCard iLivePromotionCard2 = this.a.b;
            if (iLivePromotionCard2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promotionCard");
                iLivePromotionCard2 = null;
            }
            this.c = iLivePromotionCard2;
        }
        if ((qModel instanceof C0OGW) && (c0ogw = (C0OGW) qModel) != null && c0ogw.a != null && (iLivePromotionCard = this.c) != null) {
            iLivePromotionCard.LLLIL((PromotionParams) BaseParamsKt.orEmpty((AbsBaseParams) ((Function0) this.d.getValue()).invoke()).buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(c0ogw.a)), UpdateType.UPDATE_ALL);
        }
    }

    public PlaybackPromotionListCardPresenter(PlaybackPromotionListCardModule uiModule, C620420OEz params) {
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = uiModule;
        this.b = params;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 149));
    }

    @Override // com.bytedance.android.ec.common.api.IItemListHandler
    public final void getPromotionById(String str, int i, boolean z) {
        IItemListHandler.DefaultImpls.getPromotionById(this, str, i, z);
    }
}
