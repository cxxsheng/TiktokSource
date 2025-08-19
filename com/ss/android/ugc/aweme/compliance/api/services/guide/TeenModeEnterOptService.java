package com.ss.android.ugc.aweme.compliance.api.services.guide;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.TeenModeEnterOptServiceImpl;

/* loaded from: classes22.dex */
public final class TeenModeEnterOptService implements ITeenModeEnterOptService {
    public static final TeenModeEnterOptService INSTANCE = new TeenModeEnterOptService();
    public final /* synthetic */ ITeenModeEnterOptService LIZ;

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public int getCurrentAgeScope() {
        return this.LIZ.getCurrentAgeScope();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public boolean isNewUserGuideLaunch() {
        return this.LIZ.isNewUserGuideLaunch();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public boolean needAgeScopeV2PageShown() {
        return this.LIZ.needAgeScopeV2PageShown();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public boolean needUmbrellaShown() {
        return this.LIZ.needUmbrellaShown();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public void setAgeScopeV2PageHasShown() {
        this.LIZ.setAgeScopeV2PageHasShown();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public void setCurrentAgeScope(int i) {
        this.LIZ.setCurrentAgeScope(i);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService
    public void setUmbrellaNeedShown(boolean z) {
        this.LIZ.setUmbrellaNeedShown(z);
    }

    public TeenModeEnterOptService() {
        ITeenModeEnterOptService iTeenModeEnterOptServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenModeEnterOptService.class, false);
        if (serviceFromMap != null) {
            iTeenModeEnterOptServiceLIZ = (ITeenModeEnterOptService) serviceFromMap;
        } else {
            iTeenModeEnterOptServiceLIZ = TeenModeEnterOptServiceImpl.LIZ();
        }
        this.LIZ = iTeenModeEnterOptServiceLIZ;
    }
}
