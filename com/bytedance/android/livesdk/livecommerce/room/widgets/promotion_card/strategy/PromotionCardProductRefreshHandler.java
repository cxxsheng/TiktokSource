package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy;

import X.C0OP6;
import X.C0OTA;
import X.C0OV6;
import X.C622230OLy;
import X.C624460OUn;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionCardProductRefreshHandler extends ProductRefreshMessageHandler {
    public final C0OTA LIZJ;
    public final String LIZLLL;
    public final Function0<String> LJ;

    @Override // com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler
    public final int LIZ() {
        return 2;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler
    public final int LIZIZ() {
        QLiveData<ECUIPromotion> qLiveData;
        if (this.LIZJ.LJII().LJIL()) {
            return 2;
        }
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_ENABLE_CARD_POP_RECV_REFRESH() == 1) {
            ExplainCardViewModel explainCardViewModelLIZJ = this.LIZJ.LIZJ();
            if (explainCardViewModelLIZJ == null || (qLiveData = explainCardViewModelLIZJ.j) == null || qLiveData.getValue() == null) {
                return 3;
            }
            return 1;
        }
        return 1;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler
    public final boolean LIZJ(int i) {
        if (i != 3 || LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler
    public final void LIZLLL(int i, String promotionId) {
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion value;
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        ExplainCardViewModel explainCardViewModelLIZJ = this.LIZJ.LIZJ();
        if (explainCardViewModelLIZJ != null && (qLiveData = explainCardViewModelLIZJ.j) != null && (value = qLiveData.getValue()) != null) {
            this.LIZJ.LJFF(value);
            C622230OLy c622230OLy = new C622230OLy("livesdk_hot_atmosphere_message_received", BaseParams.INSTANCE);
            c622230OLy.LIZJ("promotion_id", promotionId);
            c622230OLy.LIZJ("use_new_message", ProfileManager.VERSION);
            c622230OLy.LIZJ(Scene.SCENE_SERVICE, "promotion_card");
            c622230OLy.LIZJ("handled", ProfileManager.VERSION);
            c622230OLy.LJII(null);
        }
    }

    public PromotionCardProductRefreshHandler(C0OTA bottomRightCardLiveManager, String str, Function0<String> lastExplainPromotionId) {
        Intrinsics.checkNotNullParameter(bottomRightCardLiveManager, "bottomRightCardLiveManager");
        Intrinsics.checkNotNullParameter(lastExplainPromotionId, "lastExplainPromotionId");
        this.LIZJ = bottomRightCardLiveManager;
        this.LIZLLL = str;
        this.LJ = lastExplainPromotionId;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler
    public final void LJFF(String path, Map<String, String> extraParams, List<String> promotionIds, Function1<? super C0OP6, Unit> function1, C0OV6 c0ov6) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(promotionIds, "promotionIds");
        C624460OUn.LIZIZ(this.LIZLLL, path, extraParams, c0ov6, new ALambdaS487S0200000_14(this, (PromotionCardProductRefreshHandler) function1, (Function1<? super C0OP6, Unit>) 47));
    }
}
