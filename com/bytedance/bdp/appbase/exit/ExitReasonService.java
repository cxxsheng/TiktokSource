package com.bytedance.bdp.appbase.exit;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ExitReasonService extends ContextService<BdpAppContext> {
    public final String a;
    public ExitReasonEntity b;

    public final ExitReasonEntity getExitReason() {
        ExitReasonEntity exitReasonEntity = this.b;
        if (exitReasonEntity != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - exitReasonEntity.LIZJ;
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(this.a, "last exit reason time diff", Long.valueOf(jElapsedRealtime));
            }
            if (jElapsedRealtime >= 2000) {
                this.b = null;
                return new ExitReasonEntity(ExitReason.OTHERS, "unknown");
            }
            return exitReasonEntity;
        }
        return new ExitReasonEntity(ExitReason.OTHERS, "unknown");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExitReasonService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "ExitReasonService";
    }

    public final void setExitReason(ExitReason exitReason, String str) {
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        this.b = new ExitReasonEntity(exitReason, str);
    }
}
