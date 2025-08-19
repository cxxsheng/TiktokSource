package com.ss.android.ugc.aweme.compliance.api.services.guide;

/* loaded from: classes22.dex */
public interface ITeenModeEnterOptService {
    int getCurrentAgeScope();

    boolean isNewUserGuideLaunch();

    boolean needAgeScopeV2PageShown();

    boolean needUmbrellaShown();

    void setAgeScopeV2PageHasShown();

    void setCurrentAgeScope(int i);

    void setUmbrellaNeedShown(boolean z);
}
