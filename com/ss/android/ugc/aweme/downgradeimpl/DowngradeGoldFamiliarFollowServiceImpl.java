package com.ss.android.ugc.aweme.downgradeimpl;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DowngradeGoldFamiliarFollowServiceImpl implements IGoldFamiliarFollowService {
    public static volatile DowngradeGoldFamiliarFollowServiceImpl LIZJ;
    public String LIZ = "";
    public String LIZIZ = "";

    public static DowngradeGoldFamiliarFollowServiceImpl LJIJI() {
        if (LIZJ == null) {
            synchronized (DowngradeGoldFamiliarFollowServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new DowngradeGoldFamiliarFollowServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJ(String goldContent) {
        Intrinsics.checkNotNullParameter(goldContent, "goldContent");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJFF(String goldContent) {
        Intrinsics.checkNotNullParameter(goldContent, "goldContent");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJIILJJIL(String followUserId) {
        Intrinsics.checkNotNullParameter(followUserId, "followUserId");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJIILLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void LJJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final String getEnterFrom() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final String getScene() {
        return this.LIZIZ;
    }

    public static IGoldFamiliarFollowService LJIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGoldFamiliarFollowService.class, false);
        if (serviceFromMap != null) {
            return (IGoldFamiliarFollowService) serviceFromMap;
        }
        return LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void setEnterFrom(String str) {
        this.LIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService
    public final void setScene(String str) {
        this.LIZIZ = str;
    }
}
