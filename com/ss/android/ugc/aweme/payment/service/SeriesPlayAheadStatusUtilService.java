package com.ss.android.ugc.aweme.payment.service;

import X.C1692480u2F;
import X.C1693080u3D;
import X.C1693090u3E;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService;

/* loaded from: classes28.dex */
public final class SeriesPlayAheadStatusUtilService implements ISeriesPlayAheadStatusUtilService {
    public static volatile SeriesPlayAheadStatusUtilService LIZ;

    public static SeriesPlayAheadStatusUtilService LIZ() {
        if (LIZ == null) {
            synchronized (SeriesPlayAheadStatusUtilService.class) {
                if (LIZ == null) {
                    LIZ = new SeriesPlayAheadStatusUtilService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LJII(Aweme aweme) {
        return C1692480u2F.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LJIIIIZZ(Aweme aweme) {
        return C1693090u3E.LJIJJLI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LJIIIZ(Aweme aweme) {
        return C1693080u3D.LJIILJJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LJIIJJI(Aweme aweme) {
        return C1693090u3E.LJIJJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LIZJ(Aweme aweme) {
        if (C1693080u3D.LJIILJJIL(aweme) && !C1693090u3E.LJIJJLI(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LJIIJ(Aweme aweme, Integer num) {
        return C1692480u2F.LIZ(aweme, num);
    }
}
