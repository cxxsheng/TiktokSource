package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy;

import X.AnonymousClass0321;
import X.C0OSP;
import X.C0OTA;
import X.C0OTC;
import X.C0OTI;
import X.C0OUP;
import X.C0OUR;
import X.C0OUU;
import X.C0OUW;
import X.C0OVG;
import X.C2236301CXx;
import X.C2345331Gka;
import X.C2346411GmK;
import X.InterfaceC1162704Zy;
import X.InterfaceC2236281CXv;
import X.InterfaceC624390OUg;
import X.InterfaceC624420OUj;
import android.content.Context;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.QueryWithMsgCacheCardShowStrategy;
import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionSchedulerDsl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class QueryWithMsgCacheCardShowStrategy implements C0OUP {
    public static final String LJIILL = QueryWithMsgCacheCardShowStrategy.class.getSimpleName();
    public final Context LIZIZ;
    public final C0OUP LIZJ;
    public final C0OTA LIZLLL;
    public final InterfaceC624420OUj LJ;
    public final boolean LJFF;
    public volatile boolean LJI;
    public long LJII;
    public C0OUW LJIIIIZZ;
    public final Lazy LJIIIZ;
    public C0OUU LJIIJ;
    public long LJIIJJI;
    public C0OTI LJIIL;
    public InterfaceC624390OUg LJIILIIL;
    public Runnable LJIILJJIL;

    @Override // X.C0OUP
    public final void LJI() {
    }

    @Override // X.C0OUP
    public final void LJII(ECHotAtmosphere eCHotAtmosphere, String str) {
    }

    @Override // X.C0OUP
    public final void LJIIIZ(ECUIPromotion eCUIPromotion) {
    }

    public final Handler LJIIL() {
        return (Handler) this.LJIIIZ.getValue();
    }

    @Override // X.C0OUP
    public final void LJIILJJIL() {
        LJIIIIZZ("LiveEnd");
        QmiHandler.removeCallbacksAndMessages2(LJIIL(), null);
    }

    public final void LIZIZ() {
        ECLogService eCLogService = ECLogService.INSTANCE;
        String TAG = LJIILL;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        eCLogService.tag(TAG).d("clearDelayedTask");
        C0OUU c0ouu = this.LJIIJ;
        if (c0ouu != null) {
            QmiHandler.removeCallbacks2(LJIIL(), c0ouu);
        }
        this.LJIIJ = null;
        this.LJIIJJI = 0L;
        this.LJIIL = null;
    }

    @Override // X.C0OUP
    public final void LJ(boolean z) {
        this.LIZJ.LJ(z);
    }

    @Override // X.C0OUP
    public final void LJIIJ(ECLiveCardPanelType panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
    }

    @Override // X.C0OUP
    public final void LJIIJJI(boolean z) {
        C0OTC.LIZ(z);
        this.LIZJ.LJIIJJI(z);
    }

    @Override // X.C0OUP
    public final void LJIILIIL(boolean z) {
        C0OTC.LIZIZ(z);
        this.LIZJ.LJIILIIL(z);
    }

    @Override // X.C0OUP
    public final void LIZLLL(ECUIPromotion uiPromotion) {
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        if (!this.LJI) {
            return;
        }
        this.LIZJ.LIZLLL(uiPromotion);
        ECLogService eCLogService = ECLogService.INSTANCE;
        String TAG = LJIILL;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(TAG);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("START scheduler, enter room, promotionId=");
        sb.append(uiPromotion.getPromotionId());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        LJIIIIZZ("EnterRoom");
        LJIILLIIL(uiPromotion);
    }

    public final void LJIIIIZZ(String str) {
        ECLogService eCLogService = ECLogService.INSTANCE;
        String TAG = LJIILL;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(TAG);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startClearAllTasks, reason=");
        sb.append(str);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        LIZIZ();
        eCLogService.tag(TAG).d("cancelDelayStart");
        Runnable runnable = this.LJIILJJIL;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(LJIIL(), runnable);
        }
        Runnable runnable2 = this.LJIILJJIL;
        if (runnable2 != null) {
            QmiHandler.removeCallbacks2(LJIIL(), runnable2);
        }
        this.LJIILJJIL = null;
        eCLogService.tag(TAG).d("cancelScheduler");
        InterfaceC624390OUg interfaceC624390OUg = this.LJIILIIL;
        if (interfaceC624390OUg != null) {
            interfaceC624390OUg.cancel();
        }
        InterfaceC624390OUg interfaceC624390OUg2 = this.LJIILIIL;
        if (interfaceC624390OUg2 != null) {
            interfaceC624390OUg2.cancel();
        }
        this.LJIILIIL = null;
        eCLogService.tag(TAG).d("endClearAllTasks");
    }

    public final void LJIILLIIL(final ECUIPromotion eCUIPromotion) {
        C0OUW c0ouw;
        boolean z;
        String strLIZ;
        InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl1;
        if (eCUIPromotion == null || (c0ouw = this.LJIIIIZZ) == null) {
            return;
        }
        boolean zIsAuction = eCUIPromotion.isAuction();
        String TAG = LJIILL;
        if (zIsAuction) {
            ECLogService eCLogService = ECLogService.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            eCLogService.tag(TAG).d("auction card cannot auto schedule, skipped.");
            LJIIIIZZ("AuctionCard");
            return;
        }
        LigoDecisionSchedulerDsl ligoDecisionSchedulerDslLIZJ = c0ouw.LIZJ();
        int iHashCode = 0;
        if (ligoDecisionSchedulerDslLIZJ != null && ligoDecisionSchedulerDslLIZJ.getStartDelay() != 0) {
            z = false;
        } else {
            z = true;
        }
        String strLIZLLL = c0ouw.LIZLLL();
        if (strLIZLLL != null && (strLIZ = c0ouw.LIZ()) != null) {
            final C0OSP c0osp = new C0OSP(strLIZLLL, strLIZ, C2345331Gka.LIZ(strLIZ, c0ouw.LIZIZ()));
            ECLogService eCLogService2 = ECLogService.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ECLogService.ECLogger eCLoggerTag = eCLogService2.tag(TAG);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(">>> [");
            sb.append(System.currentTimeMillis() / 1000);
            sb.append("] start scheduler, promotionId=");
            sb.append(eCUIPromotion.getPromotionId());
            sb.append(", title=");
            sb.append(eCUIPromotion.title);
            sb.append(", skip_first=");
            sb.append(z);
            eCLoggerTag.d(StringBuilderCache.release(sb));
            C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
            if (c2346411GmKLJIILLIIL != null && (interfaceC1162704ZyHl1 = c2346411GmKLJIILLIIL.hl1()) != null) {
                interfaceC1162704ZyHl1.setValue(eCUIPromotion);
            }
            final InterfaceC624390OUg interfaceC624390OUgLIZ = C2236301CXx.LIZ(c0ouw.LIZJ(), z, new InterfaceC2236281CXv() { // from class: X.0OUX
                @Override // X.InterfaceC2236281CXv
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC2236281CXv
                public final void LIZ() {
                    Handler handlerLJIIL = this.LJIIL();
                    final ECUIPromotion eCUIPromotion2 = eCUIPromotion;
                    final QueryWithMsgCacheCardShowStrategy queryWithMsgCacheCardShowStrategy = this;
                    handlerLJIIL.post(new Runnable() { // from class: X.0OUV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ECLogService eCLogService3 = ECLogService.INSTANCE;
                            String str = QueryWithMsgCacheCardShowStrategy.LJIILL;
                            Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
                            ECLogService.ECLogger eCLoggerTag2 = eCLogService3.tag(str);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(">>> [");
                            sb2.append(System.currentTimeMillis() / 1000);
                            sb2.append("] card ");
                            sb2.append(eCUIPromotion2.getPromotionId());
                            sb2.append(" show by auto host");
                            eCLoggerTag2.d(StringBuilderCache.release(sb2));
                            queryWithMsgCacheCardShowStrategy.LJ.LIZIZ(eCUIPromotion2.getPromotionId());
                            if (!queryWithMsgCacheCardShowStrategy.LJ.LIZ(eCUIPromotion2.getPromotionId())) {
                                eCLogService3.tag(str).d("times of auto display exceeds threshold of show times, stop task.");
                                queryWithMsgCacheCardShowStrategy.LJIIIIZZ("ShowTimesThreshold");
                                InterfaceC624390OUg interfaceC624390OUg = queryWithMsgCacheCardShowStrategy.LJIILIIL;
                                if (interfaceC624390OUg != null) {
                                    interfaceC624390OUg.cancel();
                                }
                            }
                        }
                    });
                }
            });
            ECLogService.ECLogger eCLoggerTag2 = eCLogService2.tag(TAG);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("new scheduler [");
            if (interfaceC624390OUgLIZ != null) {
                iHashCode = interfaceC624390OUgLIZ.hashCode();
            }
            sb2.append(iHashCode);
            sb2.append(']');
            eCLoggerTag2.d(StringBuilderCache.release(sb2));
            Runnable runnable = new Runnable() { // from class: X.0OUT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECLogService eCLogService3 = ECLogService.INSTANCE;
                    String str = QueryWithMsgCacheCardShowStrategy.LJIILL;
                    Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
                    ECLogService.ECLogger eCLoggerTag3 = eCLogService3.tag(str);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(">>> start show card runnable, promotionId=");
                    sb3.append(eCUIPromotion.getPromotionId());
                    eCLoggerTag3.d(StringBuilderCache.release(sb3));
                    Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
                    C623880OSh.LIZ().LIZ().LIZLLL(this.LIZIZ, c0osp, interfaceC624390OUgLIZ);
                }
            };
            Runnable runnable2 = this.LJIILJJIL;
            if (runnable2 != null) {
                QmiHandler.removeCallbacks2(LJIIL(), runnable2);
            }
            this.LJIILJJIL = runnable;
            LJIIL().post(runnable);
            InterfaceC624390OUg interfaceC624390OUg = this.LJIILIIL;
            if (interfaceC624390OUg != null) {
                interfaceC624390OUg.cancel();
            }
            this.LJIILIIL = interfaceC624390OUgLIZ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0OUU, java.lang.Runnable] */
    @Override // X.C0OUP
    public final void LJIILL(final C0OTI message, final boolean z) {
        ExplainCardViewModel explainCardViewModelLIZJ;
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion value;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.LJI) {
            this.LIZJ.LJIILL(message, z);
            C0OVG c0ovgLIZIZ = this.LIZLLL.LIZIZ();
            if (c0ovgLIZIZ != null) {
                c0ovgLIZIZ.LIZ(message, false);
                return;
            }
            return;
        }
        ECLogService eCLogService = ECLogService.INSTANCE;
        String TAG = LJIILL;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(TAG);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recv cancel msg, promotionId=");
        sb.append(message.d);
        sb.append(", bubbleType=");
        sb.append(message.c);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (message.c != 0 || z || (((explainCardViewModelLIZJ = this.LIZLLL.LIZJ()) != null && (qLiveData = explainCardViewModelLIZJ.j) != null && (value = qLiveData.getValue()) != null && value.isAuction()) || this.LJFF)) {
            LJIIIIZZ("FromMsg");
            this.LIZJ.LJIILL(message, z);
            C0OVG c0ovgLIZIZ2 = this.LIZLLL.LIZIZ();
            if (c0ovgLIZIZ2 != null) {
                c0ovgLIZIZ2.LIZ(message, false);
                return;
            }
            return;
        }
        LIZIZ();
        ?? r3 = new Runnable() { // from class: X.0OUU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECLogService eCLogService2 = ECLogService.INSTANCE;
                String str = QueryWithMsgCacheCardShowStrategy.LJIILL;
                Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
                ECLogService.ECLogger eCLoggerTag2 = eCLogService2.tag(str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("real exec cancel msg, promotionId=");
                sb2.append(message.d);
                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                this.LIZJ.LJIILL(message, z);
                this.LJIIIIZZ("FromMsg");
                C0OVG c0ovgLIZIZ3 = this.LIZLLL.LIZIZ();
                if (c0ovgLIZIZ3 != null) {
                    c0ovgLIZIZ3.LIZ(message, false);
                }
            }
        };
        this.LJIIJ = r3;
        this.LJIIJJI = message.d;
        this.LJIIL = message;
        LJIIL().postDelayed(r3, this.LJII);
    }

    @Override // X.C0OUP
    public final void LIZ(C0OTI msg, boolean z, Function1<? super ECUIPromotion, Unit> function1) {
        boolean z2;
        InterfaceC624390OUg interfaceC624390OUg;
        C0OVG c0ovgLIZIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        boolean z3 = false;
        if (!this.LJI) {
            this.LIZJ.LIZ(msg, z, function1);
            C0OVG c0ovgLIZIZ2 = this.LIZLLL.LIZIZ();
            if (c0ovgLIZIZ2 != null) {
                c0ovgLIZIZ2.LIZ(msg, false);
                return;
            }
            return;
        }
        ECLogService eCLogService = ECLogService.INSTANCE;
        String TAG = LJIILL;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(TAG);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recv show msg, promotionId=");
        sb.append(msg.d);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (msg.c == 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (msg.d == this.LJIIJJI && (interfaceC624390OUg = this.LJIILIIL) != null && !interfaceC624390OUg.isCompleted()) {
                C0OTI c0oti = this.LJIIL;
                if (c0oti != null && (c0ovgLIZIZ = this.LIZLLL.LIZIZ()) != null) {
                    c0ovgLIZIZ.LIZ(c0oti, true);
                }
                LIZIZ();
                ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag(TAG);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("HIT popcard cache, scheduler started, discard this msg, promotionId=");
                sb2.append(msg.d);
                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                z3 = true;
            } else {
                ECLogService.ECLogger eCLoggerTag3 = eCLogService.tag(TAG);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("NOT hit popcard cache or schedulerNOTstarted, start scheduler, promotionId=");
                sb3.append(msg.d);
                eCLoggerTag3.d(StringBuilderCache.release(sb3));
                LJIIIIZZ("FromMsg");
                this.LIZJ.LIZ(msg, z, new ALambdaS487S0200000_14(this, (QueryWithMsgCacheCardShowStrategy) function1, (Function1<? super ECUIPromotion, Unit>) 48));
            }
        } else {
            ECLogService.ECLogger eCLoggerTag4 = eCLogService.tag(TAG);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("NOT hit popcard cache, show new promotion, promotionId=");
            sb4.append(msg.d);
            eCLoggerTag4.d(StringBuilderCache.release(sb4));
            LJIIIIZZ("FromMsg");
            this.LIZJ.LIZ(msg, z, function1);
        }
        C0OVG c0ovgLIZIZ3 = this.LIZLLL.LIZIZ();
        if (c0ovgLIZIZ3 != null) {
            c0ovgLIZIZ3.LIZ(msg, z3);
        }
    }

    @Override // X.C0OUP
    public final void LIZJ(ProductRefreshMessage message, boolean z, boolean z2, Function2<? super ECUIPromotion, ? super Integer, Unit> callback) {
        boolean z3;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0OUP c0oup = this.LIZJ;
        InterfaceC624390OUg interfaceC624390OUg = this.LJIILIIL;
        if (interfaceC624390OUg != null && !interfaceC624390OUg.isCompleted()) {
            z3 = true;
        } else {
            z3 = false;
        }
        c0oup.LIZJ(message, z, z3, callback);
    }

    @Override // X.C0OUP
    public final void LJFF(ProductUpdateMessage message, boolean z, boolean z2, Function1<? super ECUIPromotion, Unit> callback) {
        boolean z3;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0OUP c0oup = this.LIZJ;
        InterfaceC624390OUg interfaceC624390OUg = this.LJIILIIL;
        if (interfaceC624390OUg != null && !interfaceC624390OUg.isCompleted()) {
            z3 = true;
        } else {
            z3 = false;
        }
        c0oup.LJFF(message, z, z3, callback);
    }

    public QueryWithMsgCacheCardShowStrategy(Context context, DefaultCardShowStrategy defaultStrategy, C0OTA bottomRightCardLiveManager, AnonymousClass0321 autoPopConfig, C0OUR cardFreqManager, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultStrategy, "defaultStrategy");
        Intrinsics.checkNotNullParameter(bottomRightCardLiveManager, "bottomRightCardLiveManager");
        Intrinsics.checkNotNullParameter(autoPopConfig, "autoPopConfig");
        Intrinsics.checkNotNullParameter(cardFreqManager, "cardFreqManager");
        this.LIZIZ = context;
        this.LIZJ = defaultStrategy;
        this.LIZLLL = bottomRightCardLiveManager;
        this.LJ = cardFreqManager;
        this.LJFF = z;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy((QueryWithMsgCacheCardShowStrategy$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.QueryWithMsgCacheCardShowStrategy$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "QueryWithMsgCacheCardShowStrategy$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        if (autoPopConfig.LIZ() != null) {
            this.LJII = autoPopConfig.LIZIZ();
            this.LJIIIIZZ = autoPopConfig.LIZ();
            this.LJI = true;
        }
        ECLogService eCLogService = ECLogService.INSTANCE;
        String TAG = LJIILL;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(TAG);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config initialized=");
        sb.append(this.LJI);
        sb.append(", cacheWaitTime=");
        sb.append(this.LJII);
        eCLoggerTag.d(StringBuilderCache.release(sb));
    }
}
