package com.ss.android.ugc.aweme.payment.service;

import X.C1693090u3E;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService;
import com.ss.android.ugc.aweme.payment.experiment.SeriesMixAwemeNoPreview;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.ugc.aweme.ContentChargeStruct;

/* loaded from: classes28.dex */
public final class PaymentStatusUtilsService implements IPaymentStatusUtilsService {
    public static volatile PaymentStatusUtilsService LIZ;

    public static PaymentStatusUtilsService LIZ() {
        if (LIZ == null) {
            synchronized (PaymentStatusUtilsService.class) {
                if (LIZ == null) {
                    LIZ = new PaymentStatusUtilsService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJI(Aweme aweme) {
        return PaymentStatusUtils.INSTANCE.isAwemePreview(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIIIZ(Aweme aweme) {
        return PaymentStatusUtils.INSTANCE.isAwemeInLimitedFree(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIIL(Aweme aweme) {
        return PaymentStatusUtils.INSTANCE.isAwemeChargeContent(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIILIIL(Aweme aweme) {
        return PaymentStatusUtils.INSTANCE.isPaymentDisable(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIILJJIL(Aweme aweme) {
        return PaymentStatusUtils.INSTANCE.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIILLIIL(Aweme aweme) {
        return PaymentStatusUtils.INSTANCE.hasAwemePaid(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIIZILJ(Aweme aweme) {
        return PaymentStatusUtils.INSTANCE.isChargeAwemeAndNotLimitedFree(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIILL(Aweme aweme) {
        PaymentStatusUtils.INSTANCE.getClass();
        return C1693090u3E.LJIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIJI(Aweme aweme) {
        PaymentStatusUtils.INSTANCE.getClass();
        return PaymentStatusUtils.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LIZIZ(Aweme aweme) {
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        if (paymentStatusUtils.LJ(aweme) && !paymentStatusUtils.hasAwemePaid(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIIJ(Aweme aweme) {
        ContentChargeStruct contentChargeStruct;
        PaymentStatusUtils.INSTANCE.getClass();
        if (aweme != null && (contentChargeStruct = aweme.chargeInfo) != null && contentChargeStruct.useDemotion) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIJ(Aweme aweme) {
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        paymentStatusUtils.getClass();
        if (((Boolean) SeriesMixAwemeNoPreview.LIZ.getValue()).booleanValue() && paymentStatusUtils.isChargeAwemeAndNotLimitedFree(aweme) && !paymentStatusUtils.hasAwemePaid(aweme) && paymentStatusUtils.isAwemePreview(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIIJJI(Aweme aweme, Integer num) {
        return PaymentStatusUtils.INSTANCE.LIZLLL(aweme, num);
    }
}
