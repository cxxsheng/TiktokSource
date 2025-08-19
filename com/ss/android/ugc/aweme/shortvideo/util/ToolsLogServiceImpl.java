package com.ss.android.ugc.aweme.shortvideo.util;

import X.C1G59;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.log.ToolsLogService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ToolsLogServiceImpl implements ToolsLogService {
    public static volatile ToolsLogServiceImpl LIZ;

    public static ToolsLogServiceImpl LJIIJ() {
        if (LIZ == null) {
            synchronized (ToolsLogServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ToolsLogServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZ(ToolsLogBusiness logBusiness, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        C1G59.LIZJ(logBusiness, str);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZIZ(ToolsLogBusiness logBusiness, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        C1G59.LJI(logBusiness, str);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZJ(ToolsLogBusiness logBusiness, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        C1G59.LJIILIIL(logBusiness, str);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZLLL(ToolsLogBusiness logBusiness, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        C1G59.LJIJ(logBusiness, str);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJIIIZ(ToolsLogBusiness logBusiness, Throwable th) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        C1G59.LJIIIZ(logBusiness, th);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJ(ToolsLogBusiness logBusiness, String subTag, Throwable th) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C1G59.LJIIIIZZ(logBusiness, subTag, th);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJFF(ToolsLogBusiness logBusiness, String subTag, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C1G59.LIZLLL(logBusiness, subTag, str);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJI(ToolsLogBusiness logBusiness, String subTag, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C1G59.LJII(logBusiness, subTag, str);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJII(ToolsLogBusiness logBusiness, String subTag, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C1G59.LJIILJJIL(logBusiness, subTag, str);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJIIIIZZ(ToolsLogBusiness logBusiness, String subTag, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C1G59.LJIJI(logBusiness, subTag, str);
    }
}
