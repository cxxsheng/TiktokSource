package com.ss.android.ugc.aweme;

import X.C02EA;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.service.IShareVideoAnalyticsService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShareVideoAnalyticsServiceImpl implements IShareVideoAnalyticsService {
    public static volatile ShareVideoAnalyticsServiceImpl LIZ;

    public static ShareVideoAnalyticsServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ShareVideoAnalyticsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareVideoAnalyticsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareVideoAnalyticsService
    public final boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C02EA.LIZ(aweme);
    }
}
