package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card;

import X.C0OTA;
import X.C0OTE;
import X.C0OTI;
import X.C0OUN;
import X.C0OUP;
import X.C0OUY;
import X.C0OWG;
import X.C623840OSd;
import X.C980220bVR;
import android.content.Context;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.model.ECV2AuctionInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2AuctionSuccess;
import com.bytedance.android.livesdk.livecommerce.model.ECV2RoomTagOfflineInfo;
import com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.CustomExplainCardShowStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.AFLambdaS427S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExplainCardLiveMessageListener implements C0OUY {
    public final C0OTA LIZ;
    public final String LIZIZ;
    public final C0OUN LIZJ;
    public final CustomExplainCardShowStrategy LIZLLL;

    public final boolean LJI() {
        C0OWG c0owgLIZIZ = C623840OSd.LIZIZ(this.LIZIZ, this.LIZJ.LJJIIZI());
        if (c0owgLIZIZ != null && c0owgLIZIZ.isDialogShowing()) {
            return true;
        }
        return false;
    }

    @Override // X.C0OUY
    public final void LIZ(ProductRefreshMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ExplainCardShowStrategy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Received refresh msg, isListShowing = ");
        sb.append(LJI());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        this.LIZLLL.LIZJ(message, LJI(), false, AFLambdaS427S0000000_14.get$arr$(6));
    }

    @Override // X.C0OUY
    public final void LIZJ(ProductUpdateMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ExplainCardShowStrategy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Received update msg, isListShowing = ");
        sb.append(LJI());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        this.LIZLLL.LJFF(message, LJI(), false, AFLambdaS368S0000000_14.get$arr$(96));
    }

    @Override // X.C0OUY
    public final void LIZLLL(ECV2RoomTagOfflineInfo roomTagOfflineInfo) {
        Intrinsics.checkNotNullParameter(roomTagOfflineInfo, "roomTagOfflineInfo");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ExplainCardShowStrategy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Received refresh msg, isListShowing = ");
        sb.append(LJI());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        this.LIZLLL.LJ(LJI());
    }

    @Override // X.C0OUY
    public final void LJ(C0OTI message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ExplainCardShowStrategy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Received appear msg, isListShowing = ");
        sb.append(LJI());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        this.LIZLLL.LIZ(message, LJI(), null);
    }

    @Override // X.C0OUY
    public final void LJFF(C0OTI message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ExplainCardShowStrategy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Received disappear msg, isListShowing = ");
        sb.append(LJI());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        this.LIZLLL.LJIILL(message, LJI());
    }

    @Override // X.C0OUY
    public final void LIZIZ(LiveMarketingMessage liveMarketingMessage) {
        ExplainCardViewModel explainCardViewModelLIZJ;
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion value;
        String productId;
        if (liveMarketingMessage != null) {
            ECV2AuctionInfo eCV2AuctionInfo = liveMarketingMessage.d;
            if (eCV2AuctionInfo != null && (explainCardViewModelLIZJ = this.LIZ.LIZJ()) != null && (qLiveData = explainCardViewModelLIZJ.j) != null && (value = qLiveData.getValue()) != null) {
                ECUICampaign eCUICampaign = value.campaign;
                if (eCUICampaign != null) {
                    ECPromotionAuctionInfo eCPromotionAuctionInfo = eCUICampaign.auctionInfo;
                    if (eCPromotionAuctionInfo != null) {
                        productId = eCPromotionAuctionInfo.getProductId();
                    } else {
                        productId = null;
                    }
                    if (Intrinsics.areEqual(productId, String.valueOf(eCV2AuctionInfo.productId))) {
                        value.setAuctionInfo(eCV2AuctionInfo.toECPromotionAuctionInfo());
                        value.campaign.auctionInfo = eCV2AuctionInfo.toECPromotionAuctionInfo();
                    }
                }
                this.LIZ.LJFF(value);
            }
            ECV2AuctionSuccess eCV2AuctionSuccess = liveMarketingMessage.c;
            if (eCV2AuctionSuccess != null) {
                C0OTE.LIZ(this.LIZ.LJ(), eCV2AuctionSuccess);
            }
        }
    }

    public ExplainCardLiveMessageListener(Context context, C0OTA bottomRightCardLiveManager, String str, C0OUN explainCardController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bottomRightCardLiveManager, "bottomRightCardLiveManager");
        Intrinsics.checkNotNullParameter(explainCardController, "explainCardController");
        this.LIZ = bottomRightCardLiveManager;
        this.LIZIZ = str;
        this.LIZJ = explainCardController;
        C980220bVR c980220bVR = new C980220bVR();
        C0OUP.LIZ.getClass();
        CustomExplainCardShowStrategy customExplainCardShowStrategy = new CustomExplainCardShowStrategy(context, bottomRightCardLiveManager, c980220bVR, str, explainCardController);
        explainCardController.LJJJLIIL(customExplainCardShowStrategy);
        this.LIZLLL = customExplainCardShowStrategy;
    }
}
