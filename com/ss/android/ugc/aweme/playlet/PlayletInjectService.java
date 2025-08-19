package com.ss.android.ugc.aweme.playlet;

import X.C21620319cc;
import X.C2173108Wo;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.playlet.inject.FontMode;
import com.ss.android.ugc.aweme.playlet.inject.IPlayletInjectService;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes45.dex */
public final class PlayletInjectService implements IPlayletInjectService {
    public static volatile PlayletInjectService LIZ;

    public static PlayletInjectService LIZLLL() {
        if (LIZ == null) {
            synchronized (PlayletInjectService.class) {
                if (LIZ == null) {
                    LIZ = new PlayletInjectService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.inject.IPlayletInjectService
    public final boolean LIZ() {
        return C21620319cc.LIZIZ.LIZ();
    }

    public static IPlayletInjectService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletInjectService.class, false);
        if (serviceFromMap != null) {
            return (IPlayletInjectService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.playlet.inject.IPlayletInjectService
    public final FontMode LIZIZ() {
        int i = C2173108Wo.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return FontMode.SCALE_130;
                }
                throw new NoWhenBranchMatchedException();
            }
            return FontMode.SCALE_115;
        }
        return FontMode.SCALE_100;
    }
}
