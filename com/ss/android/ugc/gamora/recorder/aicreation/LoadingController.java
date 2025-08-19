package com.ss.android.ugc.gamora.recorder.aicreation;

import X.InterfaceC679930Qey;
import android.content.Context;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class LoadingController {
    public final Context LIZ;
    public final CoroutineScope LIZIZ;
    public InterfaceC679930Qey LIZJ;
    public Job LIZLLL;

    public final void LIZ() {
        Job job = this.LIZLLL;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        InterfaceC679930Qey interfaceC679930Qey = this.LIZJ;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        this.LIZJ = null;
    }

    public final void LIZIZ() {
        this.LIZLLL = BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new LoadingController$scheduleShow$1(this, null), 3, null);
    }

    public LoadingController(Context context, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.LIZ = context;
        this.LIZIZ = coroutineScope;
    }
}
