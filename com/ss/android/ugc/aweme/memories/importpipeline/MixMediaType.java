package com.ss.android.ugc.aweme.memories.importpipeline;

import X.AbstractC1387760m6l;
import X.AbstractC1387800m6p;
import X.C0SDU;
import X.C1387340m65;
import X.C1387810m6q;
import X.C1387820m6r;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.performance.MaterialProcessPipeline;
import com.ss.android.ugc.aweme.memories.publish.MemoriesDownloader;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes24.dex */
public final class MixMediaType extends AbstractC1387800m6p {
    public final C1387810m6q LIZ;
    public final MaterialProcessPipeline LIZIZ;
    public Job LIZJ;

    @Override // X.AbstractC1387800m6p
    public final void LIZIZ() {
        C0SDU.LIZIZ();
        C1387810m6q c1387810m6q = this.LIZ;
        if (c1387810m6q.LIZIZ instanceof MultiImage) {
            Iterator<Memento> it = c1387810m6q.LIZ.iterator();
            while (it.hasNext()) {
                LIZJ(new C1387820m6r(it.next()));
            }
        }
    }

    @Override // X.AbstractC1387800m6p
    public final void LIZJ(AbstractC1387760m6l event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = 1;
        if (event instanceof C1387820m6r) {
            if (MementoExtKt.LIZIZ(event.LIZ)) {
                i = 4;
            }
            if (MementoExtKt.LIZJ(event.LIZ)) {
                this.LIZJ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MixMediaType$handleProcessEvent$1(event, this, i, null), 2, null);
                return;
            } else {
                AbstractC1387800m6p.LIZ(MementoExtKt.LJ(event.LIZ), i, this.LIZIZ);
                return;
            }
        }
        if (event instanceof C1387340m65) {
            if (MementoExtKt.LIZJ(event.LIZ)) {
                Job job = this.LIZJ;
                if (job != null && !job.isCompleted()) {
                    Job job2 = this.LIZJ;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                    ReentrantLock reentrantLock = MemoriesDownloader.LIZJ;
                    MemoriesDownloader.Companion.LIZ(event.LIZ);
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MixMediaType$handleProcessEvent$2(event, this, null), 2, null);
                return;
            }
            this.LIZIZ.LIZLLL(MementoExtKt.LJ(event.LIZ));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public MixMediaType(C1387810m6q context, MaterialProcessPipeline pipeline) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        this.LIZ = context;
        this.LIZIZ = pipeline;
    }
}
