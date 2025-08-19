package com.ss.android.ugc.campaign.coin.awardpendant.service;

import X.C1125720fI7;
import Y.ACallableS24S0110000_12;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.campaign.api.coin.awardpendant.IBigAwardService;
import com.ss.android.ugc.campaign.coin.awardpendant.repo.BigAwardTaskRepo;

/* loaded from: classes5.dex */
public final class BigAwardServiceImpl implements IBigAwardService {
    public static volatile BigAwardServiceImpl LIZ;

    public static BigAwardServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (BigAwardServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new BigAwardServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IBigAwardService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBigAwardService.class, false);
        if (serviceFromMap != null) {
            return (IBigAwardService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.awardpendant.IBigAwardService
    public final void LIZ() {
        if (((Boolean) BigAwardTaskRepo.LIZ.getValue()).booleanValue()) {
            try {
                C1125720fI7 c1125720fI7 = (C1125720fI7) GsonUtil.fromJson(BigAwardTaskRepo.LIZ().getString("key_increase_tfe_speed_conf", ""), C1125720fI7.class);
                if (c1125720fI7 != null) {
                    BigAwardTaskManger.LIZ.getClass();
                    BigAwardTaskManger.LJII(c1125720fI7, false);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.rep3.big9", "ginc2spe1con26", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.awardpendant.IBigAwardService
    public final void LIZIZ(C1125720fI7 c1125720fI7, boolean z) {
        Task.callInBackground(new ACallableS24S0110000_12(c1125720fI7, z, 2));
    }
}
