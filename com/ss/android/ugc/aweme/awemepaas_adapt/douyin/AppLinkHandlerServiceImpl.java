package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import X.C1256710ihO;
import X.C1256720ihP;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AppLinkHandlerServiceImpl implements IAppLinkHandlerService {
    public static volatile AppLinkHandlerServiceImpl LIZ;

    public static AppLinkHandlerServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (AppLinkHandlerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AppLinkHandlerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public final String[] getShortUrlHosts() {
        String[] SHORT_URL_HOSTS_douyin = C1256720ihP.LIZ;
        Intrinsics.checkNotNullExpressionValue(SHORT_URL_HOSTS_douyin, "SHORT_URL_HOSTS_douyin");
        return SHORT_URL_HOSTS_douyin;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public final boolean containHost(String str) {
        return C1256710ihO.LIZ(str);
    }
}
