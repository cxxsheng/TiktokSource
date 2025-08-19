package com.bytedance.android.livesdk.livecommerce.livereplay.adapter.presenter;

import X.C0OEQ;
import X.C0OG0;
import X.C0OHC;
import X.C0OP6;
import X.C620830OGo;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.IItemListHandler;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.livesdk.livecommerce.livereplay.adapter.module.ECProductCardUIModule;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UIConfigFactory;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ECProductCardPresenter extends QPresenter implements IItemListHandler {
    public final ECProductCardUIModule a;
    public final C0OHC b;
    public ILivePromotionCard c;
    public final Lazy d;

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

    @Override // com.bytedance.android.ec.common.api.IItemListHandler
    public final void LLLZIIL(C0OP6 promotion) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        QContext qContext = getQContext();
        C0OHC c0ohc = this.b;
        AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModelLIZ = C0OEQ.LIZ(qContext, c0ohc.LJII, c0ohc.LJIIIZ);
        if (absECScrollProductCardBaseVideModelLIZ != null) {
            absECScrollProductCardBaseVideModelLIZ.Zk1();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C620830OGo c620830OGo;
        ILivePromotionCard iLivePromotionCard = null;
        if (this.c == null) {
            ILivePromotionCard iLivePromotionCard2 = this.a.b;
            if (iLivePromotionCard2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promotionCard");
                iLivePromotionCard2 = null;
            }
            this.c = iLivePromotionCard2;
        }
        if (!(qModel instanceof C620830OGo) || (c620830OGo = (C620830OGo) qModel) == null || c620830OGo.a == null) {
            return;
        }
        ILivePromotionCard iLivePromotionCard3 = this.c;
        if (iLivePromotionCard3 != null) {
            iLivePromotionCard3.updateUIConfig(new UIConfigFactory(iLivePromotionCard3.getUIConfig()).module(PromotionCardModuleName.ImageAreaIndex, new ALambdaS898S0100000_14(c620830OGo, 65)).build());
            ILivePromotionCard iLivePromotionCard4 = this.c;
            if (iLivePromotionCard4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promotionCard");
            } else {
                iLivePromotionCard = iLivePromotionCard4;
            }
            iLivePromotionCard.LLLIL((PromotionParams) BaseParamsKt.orEmpty((AbsBaseParams) ((Function0) this.d.getValue()).invoke()).buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(c620830OGo.a)), UpdateType.UPDATE_ALL);
        }
        if (C0OEQ.LIZIZ(this.b.LJII)) {
            C0OG0 c0og0 = C0OG0.LIZ;
            C0OG0.LJI(c620830OGo.k, ProfileManager.VERSION, c620830OGo.j, this.b.LIZLLL.getItemBtm(Integer.valueOf(c620830OGo.a.getIronIndex())), BtmSDK.INSTANCE.getPageId(PageFinder.via(getView())));
        }
    }

    public ECProductCardPresenter(ECProductCardUIModule uiModule, C0OHC params) {
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = uiModule;
        this.b = params;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 130));
    }

    @Override // com.bytedance.android.ec.common.api.IItemListHandler
    public final void getPromotionById(String str, int i, boolean z) {
        IItemListHandler.DefaultImpls.getPromotionById(this, str, i, z);
    }
}
