package com.ss.android.ugc.aweme.familiar.utils;

import X.C383700EuL;
import X.C986103ma;
import com.GlobalProxyLancet;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes54.dex */
public final class FamiliarDelayTask {
    public final long LIZ;
    public final CoroutineScope LIZIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(new C383700EuL(CoroutineExceptionHandler.Key, this)));
    public volatile Job LIZJ;

    public FamiliarDelayTask(long j) {
        this.LIZ = j;
    }

    public final void LIZ(Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C986103ma.LIZ("FamiliarDelayTask", "addNewTask: start");
        Job job = this.LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FamiliarDelayTask$addNewTask$1(this, task, null), 2, null);
        jobLaunch$default.invokeOnCompletion(new ALambdaS892S0100000_8(this, 142));
        this.LIZJ = jobLaunch$default;
    }
}
