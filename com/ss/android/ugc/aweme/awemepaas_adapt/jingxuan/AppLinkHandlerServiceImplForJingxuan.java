package com.ss.android.ugc.aweme.awemepaas_adapt.jingxuan;

import X.C1256720ihP;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AppLinkHandlerServiceImplForJingxuan implements IAppLinkHandlerService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public String[] getShortUrlHosts() {
        String[] SHORT_URL_HOSTS_jingxuan = C1256720ihP.LJ;
        Intrinsics.checkNotNullExpressionValue(SHORT_URL_HOSTS_jingxuan, "SHORT_URL_HOSTS_jingxuan");
        return SHORT_URL_HOSTS_jingxuan;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public boolean containHost(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return ArraysKt___ArraysKt.contains(new String[]{"z1.nextvid.net", "z.nextvid.net", "n.nextvid.net"}, host);
    }
}
