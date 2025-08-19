package com.ss.android.ugc.aweme.awemepaas_adapt.huoshan;

import X.C1256710ihO;
import X.C1256720ihP;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AppLinkHandlerServiceImplForHuoshan implements IAppLinkHandlerService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public String[] getShortUrlHosts() {
        String[] SHORT_URL_HOSTS_huoshan = C1256720ihP.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(SHORT_URL_HOSTS_huoshan, "SHORT_URL_HOSTS_huoshan");
        return SHORT_URL_HOSTS_huoshan;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public boolean containHost(String str) {
        return C1256710ihO.LIZ(str);
    }
}
