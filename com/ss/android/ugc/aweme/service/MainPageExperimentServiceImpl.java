package com.ss.android.ugc.aweme.service;

import X.C1BTA;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.tool.impl.defaultimpl.ToolABDefaultImpl;

/* loaded from: classes12.dex */
public final class MainPageExperimentServiceImpl implements MainPageExperimentService {
    public static volatile MainPageExperimentServiceImpl LIZ;

    public static MainPageExperimentServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (MainPageExperimentServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MainPageExperimentServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.MainPageExperimentService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.service.MainPageExperimentService
    public final boolean LJ() {
        return BaseMainPageExperimentHelper.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.service.MainPageExperimentService
    public final boolean LJFF() {
        return BaseMainPageExperimentHelper.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.service.MainPageExperimentService
    public final boolean LIZIZ() {
        return C1BTA.LIZIZ.LJIIJ("homepage_nearby", "homepage_home");
    }

    public static MainPageExperimentService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(MainPageExperimentService.class, false);
        if (serviceFromMap != null) {
            return (MainPageExperimentService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.service.MainPageExperimentService
    public final boolean LIZ() {
        C1BTA c1bta = C1BTA.LIZIZ;
        if (c1bta.LJIJJLI("homepage_familiar") == "homepage_bottom" && c1bta.LJIJJ("homepage_nearby")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.MainPageExperimentService
    public final boolean LIZLLL() {
        IToolAB iToolABLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IToolAB.class, false);
        if (serviceFromMap != null) {
            iToolABLIZ = (IToolAB) serviceFromMap;
        } else {
            iToolABLIZ = ToolABDefaultImpl.LIZ();
        }
        iToolABLIZ.showEntrance();
        return false;
    }
}
