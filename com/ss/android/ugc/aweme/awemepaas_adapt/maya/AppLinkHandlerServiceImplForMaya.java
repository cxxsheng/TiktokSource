package com.ss.android.ugc.aweme.awemepaas_adapt.maya;

import X.C1256710ihO;
import X.C1256720ihP;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AppLinkHandlerServiceImplForMaya implements IAppLinkHandlerService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public String[] getShortUrlHosts() {
        String[] SHORT_URL_HOSTS_duoshan = C1256720ihP.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(SHORT_URL_HOSTS_duoshan, "SHORT_URL_HOSTS_duoshan");
        return SHORT_URL_HOSTS_duoshan;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public boolean containHost(String str) {
        return C1256710ihO.LIZ(str);
    }
}
