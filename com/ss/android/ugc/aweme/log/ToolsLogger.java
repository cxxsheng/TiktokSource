package com.ss.android.ugc.aweme.log;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ToolsLogger implements ToolsLogService {
    public static final ToolsLogger LIZ = new ToolsLogger();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(377));

    public static ToolsLogService LJIIJ() {
        return (ToolsLogService) LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ToolsLogService toolsLogServiceLJIIJ = LJIIJ();
        if (toolsLogServiceLJIIJ != null) {
            toolsLogServiceLJIIJ.LIZ(tag, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZIZ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ToolsLogService toolsLogServiceLJIIJ = LJIIJ();
        if (toolsLogServiceLJIIJ != null) {
            toolsLogServiceLJIIJ.LIZIZ(tag, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZJ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ToolsLogService toolsLogServiceLJIIJ = LJIIJ();
        if (toolsLogServiceLJIIJ != null) {
            toolsLogServiceLJIIJ.LIZJ(tag, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZLLL(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ToolsLogService toolsLogServiceLJIIJ = LJIIJ();
        if (toolsLogServiceLJIIJ != null) {
            toolsLogServiceLJIIJ.LIZLLL(tag, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJIIIZ(ToolsLogBusiness tag, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ToolsLogService toolsLogServiceLJIIJ = LJIIJ();
        if (toolsLogServiceLJIIJ != null) {
            toolsLogServiceLJIIJ.LJIIIZ(tag, th);
        }
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJ(ToolsLogBusiness tag, String subTag, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        ToolsLogService toolsLogServiceLJIIJ = LJIIJ();
        if (toolsLogServiceLJIIJ != null) {
            toolsLogServiceLJIIJ.LJ(tag, subTag, th);
        }
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJFF(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        ToolsLogService toolsLogServiceLJIIJ = LJIIJ();
        if (toolsLogServiceLJIIJ != null) {
            toolsLogServiceLJIIJ.LJFF(tag, subTag, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJI(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        ToolsLogService toolsLogServiceLJIIJ = LJIIJ();
        if (toolsLogServiceLJIIJ != null) {
            toolsLogServiceLJIIJ.LJI(tag, subTag, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJII(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        ToolsLogService toolsLogServiceLJIIJ = LJIIJ();
        if (toolsLogServiceLJIIJ != null) {
            toolsLogServiceLJIIJ.LJII(tag, subTag, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJIIIIZZ(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        ToolsLogService toolsLogServiceLJIIJ = LJIIJ();
        if (toolsLogServiceLJIIJ != null) {
            toolsLogServiceLJIIJ.LJIIIIZZ(tag, subTag, str);
        }
    }
}
