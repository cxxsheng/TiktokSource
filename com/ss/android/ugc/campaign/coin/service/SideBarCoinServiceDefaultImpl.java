package com.ss.android.ugc.campaign.coin.service;

import X.C852240XOp;
import X.C980070bVC;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.campaign.api.sidebar.ISideBarCoinService;
import com.ss.android.ugc.campaign.coin.sidebar.DefaultRedOpeningEntranceComponent;
import com.ss.android.ugc.campaign.coin.sidebar.DefaultRedSideBarUGComponent;

/* loaded from: classes14.dex */
public final class SideBarCoinServiceDefaultImpl implements ISideBarCoinService {
    public static volatile SideBarCoinServiceDefaultImpl LIZ;

    public static SideBarCoinServiceDefaultImpl LJFF() {
        if (LIZ == null) {
            synchronized (SideBarCoinServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new SideBarCoinServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.campaign.api.sidebar.ISideBarCoinService
    public final Class<? extends BaseSideBarEntranceComponent> LIZ() {
        return C980070bVC.class;
    }

    @Override // com.ss.android.ugc.campaign.api.sidebar.ISideBarCoinService
    public final Class<? extends BaseSideBarCellComponent> LIZIZ() {
        return DefaultRedSideBarUGComponent.class;
    }

    @Override // com.ss.android.ugc.campaign.api.sidebar.ISideBarCoinService
    public final Class<? extends BaseSideBarCellComponent> LIZJ() {
        return C852240XOp.class;
    }

    @Override // com.ss.android.ugc.campaign.api.sidebar.ISideBarCoinService
    public final Class<? extends BaseSideBarEntranceComponent> LIZLLL() {
        return DefaultRedOpeningEntranceComponent.class;
    }

    public static ISideBarCoinService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISideBarCoinService.class, false);
        if (serviceFromMap != null) {
            return (ISideBarCoinService) serviceFromMap;
        }
        return LJFF();
    }
}
