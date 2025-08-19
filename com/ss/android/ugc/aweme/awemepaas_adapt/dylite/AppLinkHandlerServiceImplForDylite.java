package com.ss.android.ugc.aweme.awemepaas_adapt.dylite;

import X.C1256710ihO;
import X.C1256720ihP;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AppLinkHandlerServiceImplForDylite implements IAppLinkHandlerService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public String[] getShortUrlHosts() {
        String[] SHORT_URL_HOSTS_dylite = C1256720ihP.LIZJ;
        Intrinsics.checkNotNullExpressionValue(SHORT_URL_HOSTS_dylite, "SHORT_URL_HOSTS_dylite");
        return SHORT_URL_HOSTS_dylite;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public boolean containHost(String str) {
        return C1256710ihO.LIZ(str);
    }
}
