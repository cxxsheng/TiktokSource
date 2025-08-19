package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.ss.android.ugc.aweme.lego.experiment.CpuScheduleInfo;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ThreadScheduleInfoImpl implements ThreadScheduleInfo {
    public final Lazy cpuInfo$delegate;
    public final Lazy cpuInfoAfter$delegate;
    public final String key;
    public final Lazy sessionStart$delegate;
    public final Lazy sessionStrategy$delegate;

    @Override // com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleInfo
    public CpuScheduleInfo cpuInfo() {
        return getCpuInfo();
    }

    @Override // com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleInfo
    public CpuScheduleInfo cpuInfoAfter() {
        return getCpuInfoAfter();
    }

    @Override // com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleInfo
    public boolean sessionStart() {
        return getSessionStart();
    }

    @Override // com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleInfo
    public SessionStrategy sessionStrategy() {
        return getSessionStrategy();
    }

    private final CpuScheduleInfo getCpuInfo() {
        return (CpuScheduleInfo) this.cpuInfo$delegate.getValue();
    }

    private final CpuScheduleInfo getCpuInfoAfter() {
        return (CpuScheduleInfo) this.cpuInfoAfter$delegate.getValue();
    }

    private final boolean getSessionStart() {
        return ((Boolean) this.sessionStart$delegate.getValue()).booleanValue();
    }

    private final SessionStrategy getSessionStrategy() {
        return (SessionStrategy) this.sessionStrategy$delegate.getValue();
    }

    public ThreadScheduleInfoImpl(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        this.cpuInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 173));
        this.cpuInfoAfter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 174));
        this.sessionStart$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 175));
        this.sessionStrategy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 176));
    }
}
