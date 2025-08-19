package com.ss.android.ugc.aweme.goldbooster_api;

import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes19.dex */
public final class DefaultAdCommentServiceImpl implements IRewardedAdCommentService {
    public static volatile DefaultAdCommentServiceImpl LIZ;

    public static DefaultAdCommentServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (DefaultAdCommentServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultAdCommentServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService
    public final void LJI() {
    }

    public static IRewardedAdCommentService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRewardedAdCommentService.class, false);
        if (serviceFromMap != null) {
            return (IRewardedAdCommentService) serviceFromMap;
        }
        return LJIIIIZZ();
    }
}
