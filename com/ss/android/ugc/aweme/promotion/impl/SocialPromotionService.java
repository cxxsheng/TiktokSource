package com.ss.android.ugc.aweme.promotion.impl;

import X.C634002Sp;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.promotion.api.spi.ISocialPromotionTaskService;
import com.ss.android.ugc.aweme.promotion.manager.SocialPromotionTaskManager;

/* loaded from: classes12.dex */
public final class SocialPromotionService implements ISocialPromotionTaskService {
    public static volatile SocialPromotionService LIZ;

    public static SocialPromotionService LIZJ() {
        if (LIZ == null) {
            synchronized (SocialPromotionService.class) {
                if (LIZ == null) {
                    LIZ = new SocialPromotionService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.spi.ISocialPromotionTaskService
    public final void LIZIZ() {
        SocialPromotionTaskManager.LIZ.getClass();
        SocialPromotionTaskManager.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.spi.ISocialPromotionTaskService
    public final void LIZ(C634002Sp c634002Sp) {
        SocialPromotionTaskManager.LIZ.getClass();
        ALog.i("PromotionTaskManager", "updateTasksWhenColdBoot");
        SocialPromotionTaskManager.LIZIZ();
        SocialPromotionTaskManager.LIZLLL(c634002Sp);
    }
}
