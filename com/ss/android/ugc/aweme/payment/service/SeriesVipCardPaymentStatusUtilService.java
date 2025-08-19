package com.ss.android.ugc.aweme.payment.service;

import X.C1690800tzX;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1694940u6D;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService;
import com.ss.ugc.aweme.SeriesStructV2;

/* loaded from: classes28.dex */
public final class SeriesVipCardPaymentStatusUtilService implements ISeriesVipCardPaymentStatusUtilService {
    public static volatile SeriesVipCardPaymentStatusUtilService LIZ;

    public static SeriesVipCardPaymentStatusUtilService LIZIZ() {
        if (LIZ == null) {
            synchronized (SeriesVipCardPaymentStatusUtilService.class) {
                if (LIZ == null) {
                    LIZ = new SeriesVipCardPaymentStatusUtilService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LIZ(Aweme aweme) {
        return C1690800tzX.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIIIIZZ(Aweme aweme) {
        return C1690800tzX.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIIIZ(Aweme aweme) {
        return C1693090u3E.LJJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIIJJI(Aweme aweme) {
        return C1690800tzX.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIIL(Aweme aweme) {
        return C1693090u3E.LJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIILIIL(Aweme aweme) {
        return C1693080u3D.LJIILL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIIJ(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && C1694940u6D.LJIIJ(seriesStructV2)) {
            return true;
        }
        return false;
    }
}
