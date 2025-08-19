package com.ss.android.ugc.aweme.im.business.chat.msgcell;

import X.C574430MYc;
import X.C574440MYd;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MsgResolveOpt {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(371));

    public static SplitDataEx LIZ(Message msg, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (traceLog != null) {
            TraceLog.Companion companion = TraceLog.LJI;
            traceLog.LIZIZ("resolveOpt-1", false);
        }
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        SplitDataEx splitDataExLIZJ = ImPreloadHelper.LIZJ(msg);
        if (splitDataExLIZJ == null) {
            SplitDataEx<?> splitDataExLIZJ2 = C574440MYd.LIZJ(msg);
            if (splitDataExLIZJ2 == null) {
                return new C574430MYc(msg);
            }
            return splitDataExLIZJ2;
        }
        return splitDataExLIZJ;
    }
}
