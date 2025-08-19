package com.ss.android.ugc.aweme.pinch.util;

import X.C21629519e6;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.IVideoPinchScaleService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pinch.experiment.PinchVideoScaleSettings;
import kotlin.Lazy;

/* loaded from: classes28.dex */
public final class VideoPinchScaleServiceImpl implements IVideoPinchScaleService {
    public static volatile VideoPinchScaleServiceImpl LIZ;

    public static VideoPinchScaleServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (VideoPinchScaleServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new VideoPinchScaleServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.pinch.IVideoPinchScaleService
    public final boolean LIZJ() {
        Lazy lazy = PinchVideoScaleSettings.LIZ;
        return ((Boolean) PinchVideoScaleSettings.LIZ.getValue()).booleanValue();
    }

    public static IVideoPinchScaleService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVideoPinchScaleService.class, false);
        if (serviceFromMap != null) {
            return (IVideoPinchScaleService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.pinch.IVideoPinchScaleService
    public final boolean LIZIZ(Aweme aweme) {
        if (LIZJ() && LIZ(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.pinch.IVideoPinchScaleService
    public final boolean LIZ(Aweme aweme) {
        if (aweme == null || C21629519e6.LJJJIL(aweme) || C21629519e6.LJIJI(aweme) || C21629519e6.LJJIFFI(aweme) || !C21629519e6.LJJLIL(aweme)) {
            return false;
        }
        return true;
    }
}
