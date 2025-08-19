package com.ss.android.ugc.aweme.payment.feedrefresh.business.lvideo;

import X.C787702vg;
import X.C817540VvR;
import X.InterfaceC1659530tB6;
import X.InterfaceC1693780u4L;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesInnerFirstFrameOptimizeExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LVideoPaymentRefreshComponentFactory implements IBaseListFragmentComponentFactory {
    public static LVideoPaymentRefreshComponentFactory LJJIIJ() {
        return new LVideoPaymentRefreshComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0u3M] */
    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LVideoPaymentRefreshComponent(context, new InterfaceC1693780u4L() { // from class: X.0u3M
            @Override // X.InterfaceC1693780u4L
            public final boolean LIZ(FeedParam feedParam) {
                return false;
            }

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
            public final boolean LIZLLL(Aweme aweme) {
                if (aweme != null) {
                    return aweme.isCopyRightLongVideo();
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
            public final boolean LIZJ(Aweme aweme) {
                boolean zLJIJ;
                if (!LIZLLL(aweme)) {
                    return false;
                }
                PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
                if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(aweme)) {
                    zLJIJ = paymentStatusUtils.isAwemePreview(aweme);
                } else {
                    if (!C1693080u3D.LJIILIIL(aweme)) {
                        return false;
                    }
                    zLJIJ = C1693090u3E.LJIJ(aweme);
                }
                return !zLJIJ;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJ(Aweme aweme) {
                if (!LIZLLL(aweme)) {
                    return false;
                }
                PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
                if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(aweme)) {
                    return paymentStatusUtils.hasAwemePaid(aweme);
                }
                if (!C1693080u3D.LJIILIIL(aweme)) {
                    return false;
                }
                return C1693090u3E.LJIJI(aweme);
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJIIIIZZ(Aweme aweme) {
                boolean zLJIJI;
                if (!LIZLLL(aweme)) {
                    return false;
                }
                PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
                if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(aweme)) {
                    zLJIJI = paymentStatusUtils.hasAwemePaid(aweme);
                } else {
                    if (!C1693080u3D.LJIILIIL(aweme)) {
                        return false;
                    }
                    zLJIJI = C1693090u3E.LJIJI(aweme);
                }
                return !zLJIJI;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJIIJJI(Aweme aweme) {
                if (!LIZLLL(aweme)) {
                    return false;
                }
                PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
                if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(aweme)) {
                    return paymentStatusUtils.isAwemePreview(aweme);
                }
                if (!C1693080u3D.LJIILIIL(aweme)) {
                    return false;
                }
                return C1693090u3E.LJIJ(aweme);
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJIIJ(Aweme aweme, FeedParam feedParam) {
                if (C1693080u3D.LJIIJ(aweme) || C1693080u3D.LIZLLL(aweme) || C1693080u3D.LJIILIIL(aweme)) {
                    return true;
                }
                return false;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!Intrinsics.areEqual(feedParam.getEventType(), "selection_play")) {
            C817540VvR c817540VvR = SeriesInnerFirstFrameOptimizeExperiment.LIZ;
            if (SeriesInnerFirstFrameOptimizeExperiment.LIZIZ(feedParam.getEventType())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
