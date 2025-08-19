package com.bytedance.im.core.rollback;

import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RollbackMonitor {
    public static final RollbackMonitor LIZ = new RollbackMonitor();
    public static final String LIZIZ = "roll_back_event";
    public static final String LIZJ = "version";
    public static final String LIZLLL = "conv_count";
    public static final String LJ = "msg_count";
    public static final String LJFF = "from";
    public static final String LJI = "handle_times";
    public static final String LJII = "is_success";
    public static final String LJIIIIZZ = "get_msg_by_time";
    public static final String LJIIIZ = "time_cost_server";
    public static final String LJIIJ = "time_cost_local";
    public static final String LJIIJJI = "status_code";
    public static final String LJIIL = "log_id";

    public static void LIZ(IMSdkContext imSdkContext, String from, RollBackInfoWrapper rollBackInfoWrapper, boolean z) {
        Long lLJIIIIZZ;
        Integer numValueOf;
        Integer numValueOf2;
        RollbackInfo rollbackInfoLIZLLL;
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(from, "from");
        Integer numValueOf3 = null;
        if (rollBackInfoWrapper != null && (rollbackInfoLIZLLL = rollBackInfoWrapper.LIZLLL()) != null) {
            lLJIIIIZZ = rollbackInfoLIZLLL.LJIIIIZZ();
        } else {
            lLJIIIIZZ = null;
            if (rollBackInfoWrapper == null) {
                numValueOf = null;
                numValueOf2 = null;
            }
            IMLogInternal iMLogInternal = imSdkContext.getIMLogInternal();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("from:");
            sb.append(from);
            sb.append(" rollVersion:");
            sb.append(lLJIIIIZZ);
            sb.append(" convCount:");
            sb.append(numValueOf);
            sb.append(" msgCount:");
            sb.append(numValueOf2);
            sb.append(" handleTimes:");
            sb.append(numValueOf3);
            sb.append(" isSuccess:");
            sb.append(z);
            iMLogInternal.i(StringBuilderCache.release(sb));
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(imSdkContext);
            teaEventMonitorBuilder.LIZ = LIZIZ;
            teaEventMonitorBuilder.LIZ(from, LJFF);
            teaEventMonitorBuilder.LIZ(lLJIIIIZZ, LIZJ);
            teaEventMonitorBuilder.LIZ(numValueOf, LIZLLL);
            teaEventMonitorBuilder.LIZ(numValueOf2, LJ);
            teaEventMonitorBuilder.LIZ(numValueOf3, LJI);
            teaEventMonitorBuilder.LIZ(Integer.valueOf(z ? 1 : 0), LJII);
            teaEventMonitorBuilder.LJ(1.0f);
        }
        numValueOf = Integer.valueOf(rollBackInfoWrapper.LIZ());
        numValueOf2 = Integer.valueOf(rollBackInfoWrapper.LIZJ());
        numValueOf3 = Integer.valueOf(rollBackInfoWrapper.LIZIZ());
        IMLogInternal iMLogInternal2 = imSdkContext.getIMLogInternal();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("from:");
        sb2.append(from);
        sb2.append(" rollVersion:");
        sb2.append(lLJIIIIZZ);
        sb2.append(" convCount:");
        sb2.append(numValueOf);
        sb2.append(" msgCount:");
        sb2.append(numValueOf2);
        sb2.append(" handleTimes:");
        sb2.append(numValueOf3);
        sb2.append(" isSuccess:");
        sb2.append(z);
        iMLogInternal2.i(StringBuilderCache.release(sb2));
        TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(imSdkContext);
        teaEventMonitorBuilder2.LIZ = LIZIZ;
        teaEventMonitorBuilder2.LIZ(from, LJFF);
        teaEventMonitorBuilder2.LIZ(lLJIIIIZZ, LIZJ);
        teaEventMonitorBuilder2.LIZ(numValueOf, LIZLLL);
        teaEventMonitorBuilder2.LIZ(numValueOf2, LJ);
        teaEventMonitorBuilder2.LIZ(numValueOf3, LJI);
        teaEventMonitorBuilder2.LIZ(Integer.valueOf(z ? 1 : 0), LJII);
        teaEventMonitorBuilder2.LJ(1.0f);
    }
}
