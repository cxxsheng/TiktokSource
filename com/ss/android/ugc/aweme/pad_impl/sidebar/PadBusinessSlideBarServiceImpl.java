package com.ss.android.ugc.aweme.pad_impl.sidebar;

import X.C0WYS;
import X.C0WYU;
import X.C849530XEe;
import com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadSlideBarMultiAppsExperiment;

/* loaded from: classes14.dex */
public final class PadBusinessSlideBarServiceImpl implements IPadBusinessSlideBarService {
    public static volatile PadBusinessSlideBarServiceImpl LIZ;

    public static PadBusinessSlideBarServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (PadBusinessSlideBarServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessSlideBarServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService
    public final boolean LIZ() {
        if (!PadSlideBarMultiAppsExperiment.LIZ()) {
            return false;
        }
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService
    public final Class<?> LIZIZ() {
        if (!PadSlideBarMultiAppsExperiment.LIZ()) {
            return null;
        }
        return C849530XEe.class;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService
    public final int LIZJ() {
        if (!PadSlideBarMultiAppsExperiment.LIZ()) {
            return -1;
        }
        return 320;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService
    public final Class<?> LIZLLL() {
        if (!PadSlideBarMultiAppsExperiment.LIZ()) {
            return null;
        }
        return C0WYU.class;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService
    public final Class<?> LJ() {
        if (!PadSlideBarMultiAppsExperiment.LIZ()) {
            return null;
        }
        return C0WYS.class;
    }
}
