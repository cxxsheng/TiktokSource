package com.ss.android.ugc.aweme.memories.importpipeline;

import X.AbstractC1387760m6l;
import X.AbstractC1387800m6p;
import X.C1387340m65;
import X.C1387810m6q;
import X.C1387820m6r;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.performance.MaterialProcessPipeline;
import com.ss.android.ugc.aweme.memories.publish.MemoriesDownloader;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes24.dex */
public final class SingleVideo extends AbstractC1387800m6p {
    public final MaterialProcessPipeline LIZ;
    public Job LIZIZ;

    @Override // X.AbstractC1387800m6p
    public final void LIZJ(AbstractC1387760m6l event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1387820m6r) {
            if (MementoExtKt.LIZJ(event.LIZ)) {
                this.LIZIZ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SingleVideo$handleProcessEvent$1(event, this, null), 2, null);
                return;
            } else {
                AbstractC1387800m6p.LIZ(MementoExtKt.LJ(event.LIZ), 4, this.LIZ);
                return;
            }
        }
        if (event instanceof C1387340m65) {
            if (MementoExtKt.LIZJ(event.LIZ)) {
                Job job = this.LIZIZ;
                if (job != null && !job.isCompleted()) {
                    Job job2 = this.LIZIZ;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                    ReentrantLock reentrantLock = MemoriesDownloader.LIZJ;
                    MemoriesDownloader.Companion.LIZ(event.LIZ);
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SingleVideo$handleProcessEvent$2(event, this, null), 2, null);
                return;
            }
            this.LIZ.LIZLLL(MementoExtKt.LJ(event.LIZ));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public SingleVideo(C1387810m6q context, MaterialProcessPipeline pipeline) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        this.LIZ = pipeline;
    }
}
