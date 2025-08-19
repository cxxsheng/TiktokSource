package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy;

import X.AnonymousClass0321;
import X.C0OTA;
import X.C0OTC;
import X.C0OTI;
import X.C0OUN;
import X.C0OUP;
import X.C0OUR;
import X.C0OUS;
import X.C624460OUn;
import X.C624490OUq;
import X.C980220bVR;
import X.InterfaceC624530OUu;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.ECPopProductInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.model.ECV2PopMsgProductInfo;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.data.ExplainCardPopStrategyConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS42S0100100_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CustomExplainCardShowStrategy implements C0OUP, InterfaceC624530OUu {
    public final /* synthetic */ C0OUS LIZIZ;
    public final C0OTA LIZJ;
    public final String LIZLLL;
    public final C0OUN LJ;
    public final DefaultCardShowStrategy LJFF;
    public final C624490OUq LJI;
    public final C0OUR LJII;
    public String LJIIIIZZ;
    public final QueryWithMsgCacheCardShowStrategy LJIIIZ;
    public String LJIIJ;
    public int LJIIJJI;
    public final boolean LJIIL;
    public boolean LJIILIIL;
    public Long LJIILJJIL;
    public int LJIILL;
    public Long LJIILLIIL;
    public ECV2PopMsgProductInfo LJIIZILJ;

    public final C0OUP LJIILLIIL() {
        QueryWithMsgCacheCardShowStrategy queryWithMsgCacheCardShowStrategy = this.LJIIIZ;
        if (queryWithMsgCacheCardShowStrategy == null) {
            return this.LJFF;
        }
        return queryWithMsgCacheCardShowStrategy;
    }

    public final boolean LJIJI() {
        return this.LJ.LJJIIJ().LJJJJIZL();
    }

    @Override // X.C0OUP
    public final void LJI() {
        IECLocalService eCLocalService;
        if (LJIIZILJ() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null) {
            eCLocalService.LJ();
        }
    }

    public final boolean LJIJ() {
        QLiveData<ECUIPromotion> qLiveData;
        ExplainCardViewModel explainCardViewModelLIZJ = this.LIZJ.LIZJ();
        if (explainCardViewModelLIZJ != null && (qLiveData = explainCardViewModelLIZJ.j) != null && qLiveData.getValue() != null) {
            return true;
        }
        return false;
    }

    public static boolean LJIIZILJ() {
        IECHostAppInfo iECHostAppInfo;
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null && (iECHostAppInfo = iECHostService.getIECHostAppInfo()) != null) {
            if (iECHostAppInfo.isDebug() || iECHostAppInfo.isLocalTest()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0OUP
    public final void LJIILJJIL() {
        IECLocalService eCLocalService;
        LJIJJ("clear live context.");
        QueryWithMsgCacheCardShowStrategy queryWithMsgCacheCardShowStrategy = this.LJIIIZ;
        if (queryWithMsgCacheCardShowStrategy != null) {
            queryWithMsgCacheCardShowStrategy.LJIILJJIL();
        }
        this.LJFF.getClass();
        if (LJIIZILJ() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null) {
            eCLocalService.LJ();
        }
    }

    @Override // X.C0OUP
    public final void LIZLLL(ECUIPromotion uiPromotion) {
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        LJIILLIIL().LIZLLL(uiPromotion);
        this.LJII.LIZIZ(uiPromotion.getPromotionId());
    }

    @Override // X.C0OUP
    public final void LJ(boolean z) {
        if (this.LJIIL && z && !LJIJ()) {
            return;
        }
        LJIILLIIL().LJ(z);
    }

    @Override // X.C0OUP
    public final void LJIIJ(ECLiveCardPanelType panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("explain card open panel ");
        sb.append(panelType);
        LJIJJ(StringBuilderCache.release(sb));
    }

    @Override // X.C0OUP
    public final void LJIILIIL(boolean z) {
        C0OTC.LIZIZ(z);
        if (this.LJIIL) {
            this.LJIILL = 0;
            this.LJIILIIL = false;
            this.LJIILJJIL = null;
            this.LJIILLIIL = Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    public final void LJIJJ(String str) {
        C0OUS c0ous = this.LIZIZ;
        c0ous.getClass();
        ECLogService.INSTANCE.tag(c0ous.LIZ).i(str);
    }

    @Override // X.InterfaceC624530OUu
    public final void LJIIIIZZ(ECLiveCardPanelType firstPanel) {
        QLiveData<ECUIPromotion> qLiveData;
        QLiveData<ECUIPromotion> qLiveData2;
        ECUIPromotion value;
        Intrinsics.checkNotNullParameter(firstPanel, "firstPanel");
        LJIJJ("onHoverShow");
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_CARD_OBSCURED_EXTEND_TIME() > 0 && !LJIJI()) {
            ExplainCardViewModel explainCardViewModelLIZJ = this.LIZJ.LIZJ();
            String promotionId = null;
            if (explainCardViewModelLIZJ != null && (qLiveData = explainCardViewModelLIZJ.j) != null && qLiveData.getValue() != null) {
                ExplainCardViewModel explainCardViewModelLIZJ2 = this.LIZJ.LIZJ();
                if (explainCardViewModelLIZJ2 != null && (qLiveData2 = explainCardViewModelLIZJ2.j) != null && (value = qLiveData2.getValue()) != null) {
                    promotionId = value.getPromotionId();
                }
                this.LJIIIIZZ = promotionId;
            }
        }
    }

    @Override // X.C0OUP
    public final void LJIIIZ(ECUIPromotion eCUIPromotion) {
        String promotionId;
        IECLocalService eCLocalService;
        String promotionId2 = null;
        if (eCUIPromotion != null) {
            promotionId = eCUIPromotion.getPromotionId();
        } else {
            promotionId = null;
        }
        if (Intrinsics.areEqual(promotionId, this.LJIIJ)) {
            this.LJIIJJI++;
        } else {
            if (eCUIPromotion != null) {
                promotionId2 = eCUIPromotion.getPromotionId();
            }
            this.LJIIJ = promotionId2;
            this.LJIIJJI = 1;
        }
        if (eCUIPromotion != null) {
            eCUIPromotion.appendExtraEventParams("card_pop_times", String.valueOf(this.LJIIJJI));
        }
        if (LJIIZILJ() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null) {
            eCLocalService.LJ();
        }
    }

    @Override // X.C0OUP
    public final void LJIIJJI(boolean z) {
        ECPopProductInfo eCPopProductInfo;
        QLiveData<ECUIPromotion> qLiveData;
        C0OTC.LIZ(z);
        if (this.LJIIL) {
            ExplainCardViewModel explainCardViewModelLIZJ = this.LIZJ.LIZJ();
            if (explainCardViewModelLIZJ != null && (qLiveData = explainCardViewModelLIZJ.j) != null && qLiveData.getValue() != null) {
                C624460OUn.LIZ().i("onFullDialogHoverHide, exist card showing, skipped.");
                LJIJJLI(0L, true);
                this.LJIILIIL = false;
                this.LJIILJJIL = null;
                return;
            }
            ECLogService.ECLogger eCLoggerLIZ = C624460OUn.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFullDialogHoverHide, no cached data and query, needPopRequest=");
            sb.append(this.LJIILIIL);
            eCLoggerLIZ.i(StringBuilderCache.release(sb));
            if (this.LJIILIIL) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C0OTA c0ota = this.LIZJ;
                ECV2PopMsgProductInfo eCV2PopMsgProductInfo = this.LJIIZILJ;
                if (eCV2PopMsgProductInfo != null) {
                    eCPopProductInfo = new ECPopProductInfo(eCV2PopMsgProductInfo.promotionId, eCV2PopMsgProductInfo.productId, eCV2PopMsgProductInfo.explainTime);
                } else {
                    eCPopProductInfo = null;
                }
                c0ota.LJI(null, true, null, eCPopProductInfo, null, null, new ALambdaS42S0100100_14(this, jElapsedRealtime, 1));
            }
            this.LJIILIIL = false;
            this.LJIILJJIL = null;
        }
    }

    @Override // X.InterfaceC624530OUu
    public final void LIZIZ(ECLiveCardPanelType lastPanel) {
        ECUIPromotion value;
        String promotionId;
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion value2;
        QLiveData<ECUIPromotion> qLiveData2;
        Intrinsics.checkNotNullParameter(lastPanel, "lastPanel");
        LJIJJ("onHoverHide");
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getEC_LIVE_CARD_OBSCURED_EXTEND_TIME() > 0 && !LJIJI()) {
            ExplainCardViewModel explainCardViewModelLIZJ = this.LIZJ.LIZJ();
            if (explainCardViewModelLIZJ != null && (qLiveData2 = explainCardViewModelLIZJ.j) != null) {
                value = qLiveData2.getValue();
            } else {
                value = null;
            }
            if (value != null) {
                ExplainCardViewModel explainCardViewModelLIZJ2 = this.LIZJ.LIZJ();
                if (explainCardViewModelLIZJ2 != null && (qLiveData = explainCardViewModelLIZJ2.j) != null && (value2 = qLiveData.getValue()) != null) {
                    promotionId = value2.getPromotionId();
                } else {
                    promotionId = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onHoverHide, card ");
                sb.append(promotionId);
                sb.append(" is displaying, extend exposure time to 10s.");
                LJIJJ(StringBuilderCache.release(sb));
                this.LIZJ.LIZLLL(eCLiveABUtils.getEC_LIVE_CARD_OBSCURED_EXTEND_TIME(), promotionId);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onHoverHide, card is not displaying, request a new card, obscured id=");
                sb2.append(this.LJIIIIZZ);
                LJIJJ(StringBuilderCache.release(sb2));
                String str = this.LJIIIIZZ;
                if (str != null && str.length() > 0) {
                    C624460OUn.LIZIZ(this.LIZLLL, null, null, null, new ALambdaS898S0100000_14(this, 228));
                }
            }
        }
        this.LJIIIIZZ = null;
    }

    @Override // X.C0OUP
    public final void LJII(ECHotAtmosphere eCHotAtmosphere, String str) {
        IECLocalService eCLocalService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHotSaleChanged, id=");
        sb.append(str);
        sb.append(", type=");
        sb.append(Integer.valueOf(eCHotAtmosphere.type));
        sb.append(", num=");
        sb.append(eCHotAtmosphere.num);
        LJIJJ(StringBuilderCache.release(sb));
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getEC_LIVE_CARD_OBSCURED_EXTEND_TIME() > 0 && !LJIJI()) {
            this.LIZJ.LIZ(eCLiveABUtils.getEC_LIVE_CARD_HOT_ATMOSPHERE_EXTEND_TIME(), str);
        }
        if (LJIIZILJ() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null) {
            eCLocalService.LJ();
        }
    }

    @Override // X.C0OUP
    public final void LJIILL(C0OTI message, boolean z) {
        C624490OUq c624490OUq;
        Intrinsics.checkNotNullParameter(message, "message");
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_CARD_OBSCURED_EXTEND_TIME() > 0 && (c624490OUq = this.LJI) != null && ((ArrayList) c624490OUq.LIZIZ).size() > 0 && !LJIJI()) {
            this.LJIIIIZZ = null;
        }
        LJIILLIIL().LJIILL(message, z);
        if (this.LJIIL && z && this.LJIILIIL) {
            long j = message.d;
            Long l = this.LJIILJJIL;
            if (l != null && j == l.longValue()) {
                this.LJIILIIL = false;
                this.LJIILJJIL = null;
            }
        }
    }

    public final void LJIJJLI(long j, boolean z) {
        Long l = this.LJIILLIIL;
        if (l != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
            int i = this.LJIILL;
            ECLogService.ECLogger eCLoggerLIZ = C624460OUn.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listShowDuration=");
            sb.append(jElapsedRealtime);
            sb.append(", isCardShowing=");
            sb.append(z);
            sb.append(", appearCount=");
            sb.append(i);
            sb.append(", showDuration=");
            sb.append(j);
            eCLoggerLIZ.d(StringBuilderCache.release(sb));
            ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.0OLJ
                {
                    String strLJIIJJI = C622130OLo.LJIIJJI("room_id");
                    LIZLLL("enter_method", C622130OLo.LJI());
                    LIZLLL("anchor_id", C622130OLo.LJIIJJI("anchor_id"));
                    LIZLLL("room_id", strLJIIJJI);
                }
            };
            eCEventV3.LIZJ(jElapsedRealtime, "list_show_duration");
            eCEventV3.LIZLLL("is_existed_card_showing", String.valueOf(z));
            eCEventV3.LIZIZ(i, "count_msg_appear");
            eCEventV3.LIZJ(j, "show_duration");
            eCEventV3.LJII();
        }
        this.LJIILLIIL = null;
    }

    @Override // X.InterfaceC624530OUu
    public final void LJIIL(int i, int i2, ECLiveCardPanelType panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDialogCountChanged from ");
        sb.append(i);
        sb.append(" to ");
        sb.append(i2);
        LJIJJ(StringBuilderCache.release(sb));
    }

    @Override // X.C0OUP
    public final void LIZ(C0OTI msg, boolean z, Function1<? super ECUIPromotion, Unit> function1) {
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion value;
        long j;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ECV2PopMsgProductInfo eCV2PopMsgProductInfo = msg.f;
        if (eCV2PopMsgProductInfo != null) {
            long j2 = eCV2PopMsgProductInfo.explainTime;
            ECV2PopMsgProductInfo eCV2PopMsgProductInfo2 = this.LJIIZILJ;
            if (eCV2PopMsgProductInfo2 != null) {
                j = eCV2PopMsgProductInfo2.explainTime;
            } else {
                j = 0;
            }
            if (j2 >= j) {
                this.LJIIZILJ = eCV2PopMsgProductInfo;
            }
        }
        if (z && this.LJIIL) {
            ExplainCardViewModel explainCardViewModelLIZJ = this.LIZJ.LIZJ();
            if (explainCardViewModelLIZJ != null && (qLiveData = explainCardViewModelLIZJ.j) != null && (value = qLiveData.getValue()) != null) {
                ECLogService.ECLogger eCLoggerLIZ = C624460OUn.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Recv appear msg while card showing, ");
                sb.append(value.getPromotionId());
                sb.append(" / ");
                sb.append(msg.d);
                sb.append(", try hide card.");
                eCLoggerLIZ.i(StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(value.getPromotionId(), String.valueOf(msg.d))) {
                    this.LIZJ.LJIIIIZZ(null, value.getPromotionId(), true);
                }
            }
            this.LJIILL++;
            this.LJIILIIL = true;
            this.LJIILJJIL = Long.valueOf(msg.d);
            return;
        }
        if (!this.LJII.LIZ(String.valueOf(msg.d)) && !LJIJI()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("card ");
            sb2.append(msg.d);
            sb2.append(" cannot be displayed, because of the control of display frequency.");
            LJIJJ(StringBuilderCache.release(sb2));
            return;
        }
        LJIILLIIL().LIZ(msg, z, new ALambdaS898S0100000_14(this, 229));
    }

    @Override // X.C0OUP
    public final void LJFF(ProductUpdateMessage message, boolean z, boolean z2, Function1<? super ECUIPromotion, Unit> callback) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJIIL && z && !LJIJ()) {
            return;
        }
        LJIILLIIL().LJFF(message, z, z2, callback);
    }

    @Override // X.C0OUP
    public final void LIZJ(ProductRefreshMessage message, boolean z, boolean z2, Function2<? super ECUIPromotion, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJIIL && z && !LJIJ()) {
            return;
        }
        LJIILLIIL().LIZJ(message, z, z2, new ALambdaS951S0100000_14(this, 28));
    }

    public CustomExplainCardShowStrategy(Context context, C0OTA bottomRightCardLiveManager, C980220bVR c980220bVR, String str, C0OUN explainCardController) {
        int cardContinuousControl;
        boolean z;
        Integer numValueOf;
        ExplainCardPopStrategyConfig ec_live_card_popup_strategy;
        AnonymousClass0321 autoPopConfig;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bottomRightCardLiveManager, "bottomRightCardLiveManager");
        Intrinsics.checkNotNullParameter(explainCardController, "explainCardController");
        this.LIZIZ = new C0OUS("Show");
        this.LIZJ = bottomRightCardLiveManager;
        this.LIZLLL = str;
        this.LJ = explainCardController;
        DefaultCardShowStrategy defaultCardShowStrategy = new DefaultCardShowStrategy(bottomRightCardLiveManager, c980220bVR, str, explainCardController);
        this.LJFF = defaultCardShowStrategy;
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        ExplainCardPopStrategyConfig ec_live_card_popup_strategy2 = eCLiveABUtils.getEC_LIVE_CARD_POPUP_STRATEGY();
        if (ec_live_card_popup_strategy2 != null) {
            cardContinuousControl = ec_live_card_popup_strategy2.getCardContinuousControl();
        } else {
            cardContinuousControl = 0;
        }
        C0OUR c0our = new C0OUR(cardContinuousControl);
        this.LJII = c0our;
        if (eCLiveABUtils.getLIVE_CARD_SHOW_OPT_TYPE() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIL = z;
        ExplainCardPopStrategyConfig ec_live_card_popup_strategy3 = eCLiveABUtils.getEC_LIVE_CARD_POPUP_STRATEGY();
        if (ec_live_card_popup_strategy3 != null && (numValueOf = Integer.valueOf(ec_live_card_popup_strategy3.getCardPopupType())) != null && ((numValueOf.intValue() == 1 || numValueOf.intValue() == 2 || numValueOf.intValue() == 5) && !LJIJI() && (ec_live_card_popup_strategy = eCLiveABUtils.getEC_LIVE_CARD_POPUP_STRATEGY()) != null && (autoPopConfig = ec_live_card_popup_strategy.getAutoPopConfig()) != null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start auto host strategy, cardPopupType = ");
            sb.append(numValueOf);
            LJIJJ(StringBuilderCache.release(sb));
            if (numValueOf.intValue() != 2 && numValueOf.intValue() != 5) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.LJIIIZ = new QueryWithMsgCacheCardShowStrategy(context, defaultCardShowStrategy, bottomRightCardLiveManager, autoPopConfig, c0our, z2);
        }
        if (!LJIJI() && eCLiveABUtils.getEC_LIVE_CARD_OBSCURED_EXTEND_TIME() > 0) {
            C624490OUq c624490OUq = new C624490OUq(context);
            explainCardController.LJJJJZI(c624490OUq);
            c624490OUq.LIZJ.add(this);
            this.LJI = c624490OUq;
        }
    }
}
