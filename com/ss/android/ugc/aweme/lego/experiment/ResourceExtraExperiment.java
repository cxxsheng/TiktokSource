package com.ss.android.ugc.aweme.lego.experiment;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class ResourceExtraExperiment {
    public static final ResourceExtraExperiment INSTANCE = new ResourceExtraExperiment();
    public static final Lazy threadInfo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1185));
    public static final Lazy mainThreadInfo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1184));
    public static final Lazy mainThreadAfterInfo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1183));

    public final CpuScheduleInfo getMainThreadAfterInfo() {
        return (CpuScheduleInfo) mainThreadAfterInfo$delegate.getValue();
    }

    public final CpuScheduleInfo getMainThreadInfo() {
        return (CpuScheduleInfo) mainThreadInfo$delegate.getValue();
    }

    public final CpuScheduleInfo getThreadInfo() {
        return (CpuScheduleInfo) threadInfo$delegate.getValue();
    }

    public final void update() {
        ResourceExtraThreadInfo.INSTANCE.update();
        ResourceExtraMainThreadInfo.INSTANCE.update();
        ResourceExtraMainThreadAfterInfo.INSTANCE.update();
    }
}
