package com.ss.android.ugc.aweme.ad.feed.lynx;

import X.C1558790qYc;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes26.dex */
public final class FeedLynxAdLightFeedbackServiceImpl implements IFeedLynxAdLightFeedbackService {
    public static volatile FeedLynxAdLightFeedbackServiceImpl LIZ;

    public static FeedLynxAdLightFeedbackServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (FeedLynxAdLightFeedbackServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedLynxAdLightFeedbackServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.lynx.IFeedLynxAdLightFeedbackService
    public final void LIZ() {
        C1558790qYc.LIZ.getClass();
        if (C1558790qYc.LIZIZ) {
            C1558790qYc.LIZJ = System.currentTimeMillis();
        }
    }

    public static IFeedLynxAdLightFeedbackService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedLynxAdLightFeedbackService.class, false);
        if (serviceFromMap != null) {
            return (IFeedLynxAdLightFeedbackService) serviceFromMap;
        }
        return LIZJ();
    }
}
