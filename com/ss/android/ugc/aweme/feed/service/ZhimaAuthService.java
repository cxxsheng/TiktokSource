package com.ss.android.ugc.aweme.feed.service;

import X.C1279010jHM;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ZhimaAuthService implements IZhimaAuthService {
    public static volatile ZhimaAuthService LIZ;

    public static ZhimaAuthService LIZIZ() {
        if (LIZ == null) {
            synchronized (ZhimaAuthService.class) {
                if (LIZ == null) {
                    LIZ = new ZhimaAuthService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IZhimaAuthService
    public final String LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = C1279010jHM.LIZ(context);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getUrl(...)");
        return strLIZ;
    }
}
