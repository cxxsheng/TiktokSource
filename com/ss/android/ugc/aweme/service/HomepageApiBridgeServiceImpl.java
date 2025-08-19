package com.ss.android.ugc.aweme.service;

import X.C1226210huC;
import X.C1BSG;
import X.C1ILF;
import X.C20517915Ag;
import X.C853730XUi;
import com.ss.android.ugc.aweme.homepage.cta.entrance.CameraEntrance;
import com.ss.android.ugc.aweme.homepage.cta.entrance.ScanEntrance;

/* loaded from: classes49.dex */
public final class HomepageApiBridgeServiceImpl implements IHomepageApiBridgeService {
    public static volatile HomepageApiBridgeServiceImpl LIZ;

    public static HomepageApiBridgeServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (HomepageApiBridgeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomepageApiBridgeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomepageApiBridgeService
    public final Class<? extends C20517915Ag> LIZ() {
        return C853730XUi.class;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomepageApiBridgeService
    public final Class<? extends C20517915Ag> LIZIZ() {
        return ScanEntrance.class;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomepageApiBridgeService
    public final Class<? extends C20517915Ag> LIZJ() {
        return C1226210huC.class;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomepageApiBridgeService
    public final Class<? extends C20517915Ag> LIZLLL() {
        return CameraEntrance.class;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomepageApiBridgeService
    public final C1BSG LJ() {
        return new C1ILF();
    }
}
