package com.ss.android.ugc.aweme.awemepaas_adapt.hubble;

import X.C03PS;
import X.C1256710ihO;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService;

/* loaded from: classes21.dex */
public final class AppLinkHandlerServiceImplForHubble implements IAppLinkHandlerService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public String[] getShortUrlHosts() {
        return C03PS.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public boolean containHost(String str) {
        return C1256710ihO.LIZ(str);
    }
}
