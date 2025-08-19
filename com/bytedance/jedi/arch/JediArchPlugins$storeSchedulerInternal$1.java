package com.bytedance.jedi.arch;

import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class JediArchPlugins$storeSchedulerInternal$1 extends Lambda implements Function0<Scheduler> {
    public JediArchPlugins$storeSchedulerInternal$1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Scheduler invoke() {
        Scheduler schedulerFrom = Schedulers.from(JediArchPlugins.INSTANCE.getStoreExecutorFactory().invoke());
        Intrinsics.checkNotNullExpressionValue(schedulerFrom, "from(storeExecutorFactory())");
        return schedulerFrom;
    }
}
