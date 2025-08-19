package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy;

import X.C0OTA;
import X.C0OTC;
import X.C0OTI;
import X.C0OUN;
import X.C0OUP;
import X.C2335311GMs;
import X.C2335321GMt;
import X.C2344151Gig;
import X.C2346411GmK;
import X.C624460OUn;
import X.C625210OXk;
import X.C980220bVR;
import X.InterfaceC1162704Zy;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.ECPopProductInfo;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.model.ECV2DelayParam;
import com.bytedance.android.livesdk.livecommerce.model.ECV2PopMsgProductInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2UpdatedProductInfo;
import com.bytedance.android.livesdk.livecommerce.model.ProductUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DefaultCardShowStrategy implements C0OUP {
    public final C0OTA LIZIZ;
    public final C980220bVR LIZJ;
    public final String LIZLLL;
    public final PromotionCardProductRefreshHandler LJ;
    public final Map<Integer, Long> LJFF;
    public long LJI;
    public String LJII;

    @Override // X.C0OUP
    public final void LJI() {
    }

    @Override // X.C0OUP
    public final void LJII(ECHotAtmosphere eCHotAtmosphere, String str) {
    }

    @Override // X.C0OUP
    public final void LJIIIZ(ECUIPromotion eCUIPromotion) {
    }

    @Override // X.C0OUP
    public final void LJIILJJIL() {
    }

    @Override // X.C0OUP
    public final void LJIIJJI(boolean z) {
        C0OTC.LIZ(z);
    }

    @Override // X.C0OUP
    public final void LJIILIIL(boolean z) {
        C0OTC.LIZIZ(z);
    }

    @Override // X.C0OUP
    public final void LJ(boolean z) {
        this.LIZIZ.LJIIJJI();
    }

    @Override // X.C0OUP
    public final void LJIIJ(ECLiveCardPanelType panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
    }

    @Override // X.C0OUP
    public final void LIZLLL(ECUIPromotion uiPromotion) {
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        this.LJII = uiPromotion.getPromotionId();
    }

    public static void LJIIIIZZ(ECUIPromotion eCUIPromotion, ECV2UpdatedProductInfo eCV2UpdatedProductInfo) {
        if (eCV2UpdatedProductInfo == null) {
            return;
        }
        String str = eCV2UpdatedProductInfo.title;
        if (str != null) {
            eCUIPromotion.title = str;
        }
        String str2 = eCV2UpdatedProductInfo.cover;
        if (str2 != null) {
            eCUIPromotion.imageUrl = str2;
        }
        long j = eCV2UpdatedProductInfo.status;
        if (j > 0) {
            eCUIPromotion.setStatus(ECUIPromotion.getECUIPromotionStatus((int) j, eCUIPromotion.inStock, eCUIPromotion.canSold));
        }
        if (StringUtilsKt.isNonNullOrEmpty(eCV2UpdatedProductInfo.popUpIcon)) {
            eCUIPromotion.qIvIcon = eCV2UpdatedProductInfo.popUpIcon;
        }
    }

    @Override // X.C0OUP
    public final void LJIILL(C0OTI message, boolean z) {
        long j;
        ECUIPromotion value;
        InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl1;
        InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl12;
        QLiveData<ECUIPromotion> qLiveData;
        Intrinsics.checkNotNullParameter(message, "message");
        C2335311GMs c2335311GMs = message.a;
        long j2 = message.d;
        if (c2335311GMs != null) {
            j = c2335311GMs.LIZJ;
        } else {
            j = 0;
        }
        ExplainCardViewModel explainCardViewModelLIZJ = this.LIZIZ.LIZJ();
        if (explainCardViewModelLIZJ != null && (qLiveData = explainCardViewModelLIZJ.j) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        if (value != null && j > 0 && value.logicalClock > j) {
            ILogger.DefaultImpls.w$default(C624460OUn.LIZ(), "Promotion data verification failed.", null, 2, null);
            return;
        }
        if (this.LIZIZ.LJII().LJIL()) {
            C2346411GmK c2346411GmKLJIILLIIL = this.LIZIZ.LJII().LJIILLIIL();
            if (c2346411GmKLJIILLIIL != null && (interfaceC1162704ZyHl12 = c2346411GmKLJIILLIIL.hl1()) != null) {
                interfaceC1162704ZyHl12.setValue(null);
            }
        } else {
            C2346411GmK c2346411GmKLJIILLIIL2 = C2344151Gig.LIZJ(this.LIZIZ.LJII(), this.LIZLLL).LJIILLIIL();
            if (c2346411GmKLJIILLIIL2 != null && (interfaceC1162704ZyHl1 = c2346411GmKLJIILLIIL2.hl1()) != null) {
                interfaceC1162704ZyHl1.setValue(null);
            }
        }
        this.LJII = null;
        if (j2 > 0 && value != null) {
            C980220bVR c980220bVR = this.LIZJ;
            if (c980220bVR != null) {
                c980220bVR.LIZ();
            }
            this.LIZIZ.LJIIIIZZ(null, String.valueOf(j2), true);
        }
    }

    public final boolean LIZIZ(ProductUpdateMessage productUpdateMessage, ECUIPromotion eCUIPromotion, int i) throws NumberFormatException {
        long jLongValue;
        Long l = (Long) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
        long j = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue >= productUpdateMessage.i) {
            return true;
        }
        this.LJFF.put(Integer.valueOf(i), Long.valueOf(productUpdateMessage.i));
        List<Long> list = productUpdateMessage.b;
        if (list == null) {
            return true;
        }
        String productId = eCUIPromotion.getProductId();
        if (productId != null) {
            j = Long.parseLong(productId);
        }
        if (!list.contains(Long.valueOf(j)) || productUpdateMessage.c != i) {
            return true;
        }
        return false;
    }

    @Override // X.C0OUP
    public final void LIZ(C0OTI msg, boolean z, Function1<? super ECUIPromotion, Unit> function1) {
        long j;
        ECUIPromotion value;
        ECV2DelayParam eCV2DelayParam;
        Pair pair;
        String str;
        QLiveData<ECUIPromotion> qLiveData;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ExplainCardViewModel explainCardViewModelLIZJ = this.LIZIZ.LIZJ();
        C625210OXk c625210OXkLIZ = C2335321GMt.LIZ(msg.a);
        C2335311GMs c2335311GMs = msg.a;
        if (c2335311GMs != null) {
            j = c2335311GMs.LIZJ;
        } else {
            j = 0;
        }
        ECPopProductInfo eCPopProductInfo = null;
        if (explainCardViewModelLIZJ != null && (qLiveData = explainCardViewModelLIZJ.j) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        if (value != null && j > 0 && value.logicalClock > j) {
            ILogger.DefaultImpls.w$default(C624460OUn.LIZ(), "Promotion data verification failed.", null, 2, null);
            return;
        }
        if (c625210OXkLIZ != null) {
            if (msg.c == 0) {
                str = "explain_card";
            } else {
                str = "pop_up";
            }
            c625210OXkLIZ.LIZIZ(str);
        }
        ECV2DelayParam eCV2DelayParam2 = msg.e;
        if ((eCV2DelayParam2 != null && eCV2DelayParam2.delayStrategy == 0) || (eCV2DelayParam = msg.e) == null) {
            pair = null;
        } else {
            pair = new Pair(Long.valueOf(eCV2DelayParam.minDelayMs), Long.valueOf(eCV2DelayParam.maxDelayMs));
        }
        ECV2PopMsgProductInfo eCV2PopMsgProductInfo = msg.f;
        if (eCV2PopMsgProductInfo != null && eCV2PopMsgProductInfo.explainTime >= this.LJI) {
            long j2 = eCV2PopMsgProductInfo.explainTime;
            this.LJI = j2;
            eCPopProductInfo = new ECPopProductInfo(eCV2PopMsgProductInfo.promotionId, eCV2PopMsgProductInfo.productId, j2);
        }
        this.LJII = String.valueOf(msg.d);
        this.LIZIZ.LJI(null, true, pair, eCPopProductInfo, null, null, new ALambdaS487S0200000_14((Function1) function1, (Function1<? super ECUIPromotion, Unit>) c625210OXkLIZ, (C625210OXk) 46));
    }

    public DefaultCardShowStrategy(C0OTA bottomRightCardLiveManager, C980220bVR c980220bVR, String str, C0OUN explainCardController) {
        Intrinsics.checkNotNullParameter(bottomRightCardLiveManager, "bottomRightCardLiveManager");
        Intrinsics.checkNotNullParameter(explainCardController, "explainCardController");
        this.LIZIZ = bottomRightCardLiveManager;
        this.LIZJ = c980220bVR;
        this.LIZLLL = str;
        this.LJ = new PromotionCardProductRefreshHandler(bottomRightCardLiveManager, str, new ALambdaS845S0100000_14(this, 216));
        this.LJFF = new LinkedHashMap();
    }

    @Override // X.C0OUP
    public final void LJFF(ProductUpdateMessage message, boolean z, boolean z2, Function1<? super ECUIPromotion, Unit> callback) {
        QLiveData<ECUIPromotion> qLiveData;
        InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl1;
        InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl12;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            ExplainCardViewModel explainCardViewModelLIZJ = this.LIZIZ.LIZJ();
            ECUIPromotion value = null;
            if (z2) {
                if (this.LIZIZ.LJII().LJIL()) {
                    C2346411GmK c2346411GmKLJIILLIIL = this.LIZIZ.LJII().LJIILLIIL();
                    if (c2346411GmKLJIILLIIL != null && (interfaceC1162704ZyHl12 = c2346411GmKLJIILLIIL.hl1()) != null) {
                        value = interfaceC1162704ZyHl12.getValue();
                    }
                } else {
                    C2346411GmK c2346411GmKLJIILLIIL2 = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
                    if (c2346411GmKLJIILLIIL2 != null && (interfaceC1162704ZyHl1 = c2346411GmKLJIILLIIL2.hl1()) != null) {
                        value = interfaceC1162704ZyHl1.getValue();
                    }
                }
            } else if (explainCardViewModelLIZJ != null && (qLiveData = explainCardViewModelLIZJ.j) != null) {
                value = qLiveData.getValue();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.str.def34", "orec1carums", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    @Override // X.C0OUP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage r7, boolean r8, boolean r9, kotlin.jvm.functions.Function2<? super com.bytedance.android.ec.model.promotion.ECUIPromotion, ? super java.lang.Integer, kotlin.Unit> r10) {
        /*
            r6 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.PromotionCardProductRefreshHandler r3 = r6.LJ
            r3.getClass()
            X.0OTA r0 = r3.LIZJ
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel r0 = r0.LIZJ()
            r2 = 0
            if (r0 == 0) goto Lf5
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.model.promotion.ECUIPromotion> r0 = r0.j
            if (r0 == 0) goto Lf5
            java.lang.Object r5 = r0.getValue()
            X.0OP6 r5 = (X.C0OP6) r5
        L22:
            r4 = 1
            if (r5 != 0) goto L91
            if (r9 == 0) goto L99
            X.0OTA r0 = r3.LIZJ
            X.0OV6 r0 = r0.LJII()
            boolean r0 = r0.LJIL()
            if (r0 == 0) goto L7a
            X.0OTA r0 = r3.LIZJ
            X.0OV6 r0 = r0.LJII()
            X.1GmK r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L99
            X.04Zy r0 = r0.hl1()
            if (r0 == 0) goto L99
            java.lang.Object r5 = r0.getValue()
            X.0OP6 r5 = (X.C0OP6) r5
        L4b:
            if (r5 == 0) goto L99
            kotlin.jvm.internal.ALambdaS590S0200000_14 r1 = new kotlin.jvm.internal.ALambdaS590S0200000_14
            r0 = 12
            r1.<init>(r3, r10, r0)
            r10 = r1
        L55:
            long r0 = r7.b
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r5.getPromotionId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L99
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r5)
            kotlin.jvm.internal.ALambdaS951S0100000_14 r1 = new kotlin.jvm.internal.ALambdaS951S0100000_14
            r0 = 29
            r1.<init>(r10, r0)
            X.0OTA r0 = r3.LIZJ
            X.0OV6 r0 = r0.LJII()
            r3.LJ(r7, r2, r1, r0)
        L79:
            return
        L7a:
            X.0OV6 r0 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LIZLLL(r2, r2)
            X.1GmK r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L99
            X.04Zy r0 = r0.hl1()
            if (r0 == 0) goto L99
            java.lang.Object r5 = r0.getValue()
            X.0OP6 r5 = (X.C0OP6) r5
            goto L4b
        L91:
            r0 = 0
            if (r9 != 0) goto L4b
            if (r0 != 0) goto L4b
            if (r5 == 0) goto L99
            goto L55
        L99:
            long r0 = r7.b
            java.lang.String r1 = java.lang.String.valueOf(r0)
            kotlin.jvm.functions.Function0<java.lang.String> r0 = r3.LJ
            java.lang.Object r0 = r0.invoke()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L79
            X.0OTA r0 = r3.LIZJ
            X.0OV6 r0 = r0.LJII()
            boolean r0 = r0.LJIL()
            if (r0 != 0) goto L79
            X.0OTA r0 = r3.LIZJ
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel r0 = r0.LIZJ()
            if (r0 == 0) goto Lc9
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.model.promotion.ECUIPromotion> r0 = r0.j
            if (r0 == 0) goto Lc9
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L79
        Lc9:
            com.bytedance.android.livesdk.livecommerce.model.RequestInfo r0 = r7.f
            if (r0 == 0) goto L79
            java.util.Map<java.lang.Integer, com.bytedance.android.livesdk.livecommerce.model.Request> r1 = r0.pop
            if (r1 == 0) goto L79
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L79
            com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils r0 = com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils.INSTANCE
            int r0 = r0.getEC_LIVE_ENABLE_CARD_POP_RECV_REFRESH()
            if (r0 != r4) goto L79
            kotlin.jvm.internal.ALambdaS951S0100000_14 r1 = new kotlin.jvm.internal.ALambdaS951S0100000_14
            r0 = 30
            r1.<init>(r10, r0)
            X.0OTA r0 = r3.LIZJ
            X.0OV6 r0 = r0.LJII()
            r3.LJ(r7, r2, r1, r0)
            return
        Lf5:
            r5 = r2
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.DefaultCardShowStrategy.LIZJ(com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage, boolean, boolean, kotlin.jvm.functions.Function2):void");
    }
}
