package com.ss.android.ugc.aweme.rewarded_ad.draw;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.draw.api.IDrawRewardAdBaseService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* loaded from: classes12.dex */
public final class DrawRewardAdBaseServiceImpl implements IDrawRewardAdBaseService {
    public static volatile DrawRewardAdBaseServiceImpl LIZ;

    public static DrawRewardAdBaseServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DrawRewardAdBaseServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DrawRewardAdBaseServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IDrawRewardAdBaseService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDrawRewardAdBaseService.class, false);
        if (serviceFromMap != null) {
            return (IDrawRewardAdBaseService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.draw.api.IDrawRewardAdBaseService
    public final void LIZJ(String str) {
        CrashlyticsWrapper.log(4, "draw_reward_ad", str);
    }
}
