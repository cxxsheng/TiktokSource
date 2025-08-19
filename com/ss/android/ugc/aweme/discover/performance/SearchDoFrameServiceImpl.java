package com.ss.android.ugc.aweme.discover.performance;

import X.C1289220jXp;
import X.C1289230jXq;
import X.C2377771Hvo;
import X.C667602cJ;
import com.ss.android.ugc.aweme.performance.ISearchDoFrameService;

/* loaded from: classes21.dex */
public final class SearchDoFrameServiceImpl implements ISearchDoFrameService {
    public static volatile SearchDoFrameServiceImpl LIZIZ;

    public static SearchDoFrameServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (SearchDoFrameServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchDoFrameServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.performance.ISearchDoFrameService
    public final void LIZIZ() {
        if (C2377771Hvo.LIZJ("scene_search_result") && C1289230jXq.LIZ.LIZ()) {
            C2377771Hvo.LIZIZ("scene_search_result");
        }
    }

    @Override // com.ss.android.ugc.aweme.performance.ISearchDoFrameService
    public final void LIZ() {
        if (C667602cJ.LIZ()) {
            C1289220jXp c1289220jXp = C1289230jXq.LIZ;
            if (c1289220jXp.LIZ()) {
                C2377771Hvo.LIZ("scene_search_result", c1289220jXp.LIZLLL(), 1, c1289220jXp.LJFF(), c1289220jXp.LJI(), c1289220jXp.LJII(), c1289220jXp.LJIIIIZZ(), c1289220jXp.LIZIZ(), c1289220jXp.LIZJ(), c1289220jXp.LJ());
            }
        }
    }
}
