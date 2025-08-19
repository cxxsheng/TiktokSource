package com.bytedance.im.core.utils;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TraceLogParams {
    public static final Companion LIZLLL = new Companion();
    public static final Lazy<ThreadLocal<TraceLogParams>> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(71));
    public final IIMModuleTag LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public static final class Companion {
        public static ThreadLocal LIZ() {
            return TraceLogParams.LJ.getValue();
        }

        public static TraceLogParams LIZIZ(IIMModuleTag tag, long j) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            TraceLogParams traceLogParams = (TraceLogParams) LIZ().get();
            if (traceLogParams == null) {
                TraceLogParams traceLogParams2 = new TraceLogParams(tag, -1L, j);
                TraceLogParams.LIZLLL.getClass();
                LIZ().set(traceLogParams2);
                return traceLogParams2;
            }
            TraceLogParams traceLogParams3 = new TraceLogParams(tag, traceLogParams.LIZJ, j);
            TraceLogParams.LIZLLL.getClass();
            LIZ().set(traceLogParams3);
            return traceLogParams3;
        }
    }

    public TraceLogParams(IIMModuleTag tag, long j, long j2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
