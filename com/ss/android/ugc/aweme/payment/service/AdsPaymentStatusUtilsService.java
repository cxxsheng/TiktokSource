package com.ss.android.ugc.aweme.payment.service;

import X.C1692470u2E;
import X.C1693080u3D;
import X.C1693090u3E;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService;

/* loaded from: classes28.dex */
public final class AdsPaymentStatusUtilsService implements IAdsPaymentStatusUtilsService {
    public static volatile AdsPaymentStatusUtilsService LIZ;

    public static AdsPaymentStatusUtilsService LIZIZ() {
        if (LIZ == null) {
            synchronized (AdsPaymentStatusUtilsService.class) {
                if (LIZ == null) {
                    LIZ = new AdsPaymentStatusUtilsService();
                }
            }
        }
        return LIZ;
    }

    public static IAdsPaymentStatusUtilsService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdsPaymentStatusUtilsService.class, false);
        if (serviceFromMap != null) {
            return (IAdsPaymentStatusUtilsService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJ(Aweme aweme) {
        return C1692470u2E.LJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJFF(Aweme aweme) {
        return C1692470u2E.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJI(Aweme aweme) {
        return C1693090u3E.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJIIIIZZ(Aweme aweme) {
        return C1693090u3E.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJIIIZ(Aweme aweme) {
        return C1692470u2E.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJIIJJI(Aweme aweme) {
        return C1692470u2E.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJIIL(Aweme aweme) {
        return C1692470u2E.LJII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJIIJ(Aweme aweme) {
        if (aweme != null && C1693080u3D.LJIIL(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJII(Aweme aweme, Integer num) {
        return C1692470u2E.LIZLLL(aweme, num);
    }
}
