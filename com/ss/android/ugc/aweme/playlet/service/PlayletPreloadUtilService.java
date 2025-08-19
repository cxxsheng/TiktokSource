package com.ss.android.ugc.aweme.playlet.service;

import X.C1697810uAq;
import android.view.Surface;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.PlayRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletPreloadUtilService implements IPlayletPreloadUtilService {
    public static volatile PlayletPreloadUtilService LIZ;

    public static PlayletPreloadUtilService LJ() {
        if (LIZ == null) {
            synchronized (PlayletPreloadUtilService.class) {
                if (LIZ == null) {
                    LIZ = new PlayletPreloadUtilService();
                }
            }
        }
        return LIZ;
    }

    public static IPlayletPreloadUtilService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletPreloadUtilService.class, false);
        if (serviceFromMap != null) {
            return (IPlayletPreloadUtilService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletPreloadUtilService
    public final void LIZJ(Aweme aweme, long j, Boolean bool) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1697810uAq.LIZIZ(aweme, j, bool);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletPreloadUtilService
    public final PlayRequest LIZ(Aweme aweme, boolean z, int i, Surface surface, Boolean bool) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C1697810uAq.LIZ(aweme, z, true, i, surface, bool);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletPreloadUtilService
    public final void LIZIZ(Aweme aweme, boolean z, boolean z2, int i, Boolean bool) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1697810uAq.LIZJ(aweme, z, z2, i, bool);
    }
}
