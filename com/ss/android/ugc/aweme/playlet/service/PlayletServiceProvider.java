package com.ss.android.ugc.aweme.playlet.service;

import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PlayletServiceProvider {
    public static final PlayletServiceProvider INSTANCE = new PlayletServiceProvider();

    public final IPlayletHelperService getPlayletHelper() {
        IPlayletHelperService iPlayletHelperServiceLJJJI = PlayletHelperService.LJJJI();
        Intrinsics.checkNotNullExpressionValue(iPlayletHelperServiceLJJJI, "getService(...)");
        return iPlayletHelperServiceLJJJI;
    }

    public final IPlayletActivityStartService activity() {
        IPlayletActivityStartService iPlayletActivityStartServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletActivityStartService.class, false);
        if (serviceFromMap != null) {
            iPlayletActivityStartServiceLIZLLL = (IPlayletActivityStartService) serviceFromMap;
        } else {
            iPlayletActivityStartServiceLIZLLL = ActivityStartService.LIZLLL();
        }
        Intrinsics.checkNotNullExpressionValue(iPlayletActivityStartServiceLIZLLL, "getService(...)");
        return iPlayletActivityStartServiceLIZLLL;
    }
}
