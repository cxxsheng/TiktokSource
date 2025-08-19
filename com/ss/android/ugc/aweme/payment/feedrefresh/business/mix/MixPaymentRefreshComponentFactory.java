package com.ss.android.ugc.aweme.payment.feedrefresh.business.mix;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import X.InterfaceC1693780u4L;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixPaymentRefreshComponentFactory implements IBaseListFragmentComponentFactory {
    public static MixPaymentRefreshComponentFactory LJJIIJ() {
        return new MixPaymentRefreshComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0u3P] */
    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MixPaymentRefreshComponent(context, new InterfaceC1693780u4L() { // from class: X.0u3P
            @Override // X.InterfaceC1693780u4L
            public final boolean LIZIZ(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJFF(Aweme aweme, FeedParam feedParam) {
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final String LJI() {
                return "ent_bill_pay_status_change";
            }

            @Override // X.InterfaceC1693780u4L
            public final String LJIIIZ() {
                return "ent_bill_login_success";
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LIZ(FeedParam feedParam) {
                String eventType;
                if (feedParam != null) {
                    eventType = feedParam.getEventType();
                } else {
                    eventType = null;
                }
                return Intrinsics.areEqual(eventType, "compilation_play");
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LIZLLL(Aweme aweme) {
                if (aweme != null) {
                    return C1699130uCy.LJIIIIZZ(aweme);
                }
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LIZJ(Aweme aweme) {
                if (LIZLLL(aweme)) {
                    PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
                    if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(aweme) && !paymentStatusUtils.isAwemePreview(aweme)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJ(Aweme aweme) {
                if (LIZLLL(aweme)) {
                    PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
                    if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(aweme) && paymentStatusUtils.hasAwemePaid(aweme)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJII(Aweme aweme) {
                if (LIZLLL(aweme)) {
                    PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
                    if (paymentStatusUtils.isAwemeChargeContent(aweme) && paymentStatusUtils.isAwemeInLimitedFree(aweme)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJIIIIZZ(Aweme aweme) {
                if (LIZLLL(aweme)) {
                    PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
                    if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(aweme) && !paymentStatusUtils.hasAwemePaid(aweme)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJIIJJI(Aweme aweme) {
                if (LIZLLL(aweme)) {
                    PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
                    if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(aweme) && paymentStatusUtils.isAwemePreview(aweme)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJIIJ(Aweme aweme, FeedParam feedParam) {
                String eventType = null;
                if (feedParam != null) {
                    eventType = feedParam.getEventType();
                }
                if (Intrinsics.areEqual(eventType, "compilation_play")) {
                    MixStruct mixInfo = aweme.getMixInfo();
                    if (mixInfo != null && mixInfo.chargeInfo != null) {
                        return true;
                    }
                    return false;
                }
                PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
                if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(aweme) && !paymentStatusUtils.hasAwemePaid(aweme)) {
                    return true;
                }
                return false;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!Intrinsics.areEqual(feedParam.getEventType(), "playlet")) {
            return true;
        }
        return !PlayletPerfExp.LIZ().LJFF();
    }
}
