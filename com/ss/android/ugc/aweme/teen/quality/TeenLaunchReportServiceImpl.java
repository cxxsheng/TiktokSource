package com.ss.android.ugc.aweme.teen.quality;

import com.ss.android.ugc.aweme.teen.api.quality.ITeenLaunchReportService;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager;

/* loaded from: classes22.dex */
public final class TeenLaunchReportServiceImpl implements ITeenLaunchReportService {
    public static volatile TeenLaunchReportServiceImpl LIZ;

    public static TeenLaunchReportServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (TeenLaunchReportServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenLaunchReportServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.quality.ITeenLaunchReportService
    public final long LIZ() {
        TeenLaunchSessionManager.LIZ.getClass();
        return TeenLaunchSessionManager.LJI(true).LIZIZ;
    }
}
