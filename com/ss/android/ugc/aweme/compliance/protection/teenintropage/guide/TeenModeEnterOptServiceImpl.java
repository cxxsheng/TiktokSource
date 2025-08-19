package com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide;

import X.C1307480k1H;
import com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService;

/* loaded from: classes22.dex */
public final class TeenModeEnterOptServiceImpl implements ITeenModeEnterOptService {
    public static volatile TeenModeEnterOptServiceImpl LIZ;

    public static TeenModeEnterOptServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TeenModeEnterOptServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenModeEnterOptServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public final void setAgeScopeV2PageHasShown() {
        C1307480k1H.LIZIZ = false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public final int getCurrentAgeScope() {
        return C1307480k1H.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public final boolean isNewUserGuideLaunch() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public final boolean needAgeScopeV2PageShown() {
        return C1307480k1H.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public final boolean needUmbrellaShown() {
        return C1307480k1H.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public final void setCurrentAgeScope(int i) {
        C1307480k1H.LIZ = i;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public final void setUmbrellaNeedShown(boolean z) {
        C1307480k1H.LIZJ = z;
    }
}
