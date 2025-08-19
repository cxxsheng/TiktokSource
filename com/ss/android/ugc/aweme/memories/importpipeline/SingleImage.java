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
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes24.dex */
public final class SingleImage extends AbstractC1387800m6p {
    public final C1387810m6q LIZ;
    public final MaterialProcessPipeline LIZIZ;
    public Job LIZJ;

    @Override // X.AbstractC1387800m6p
    public final void LIZJ(AbstractC1387760m6l event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1387820m6r) {
            if (MementoExtKt.LIZJ(event.LIZ)) {
                this.LIZJ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SingleImage$handleProcessEvent$1(event, this, null), 2, null);
                return;
            } else {
                AbstractC1387800m6p.LIZ(MementoExtKt.LJ(event.LIZ), 1, this.LIZIZ);
                return;
            }
        }
        if (event instanceof C1387340m65) {
            C1387810m6q c1387810m6q = this.LIZ;
            AbstractC1387800m6p abstractC1387800m6p = c1387810m6q.LIZIZ;
            if (abstractC1387800m6p instanceof MultiImage) {
                LIZJ(new C1387820m6r((Memento) CollectionsKt___CollectionsKt.first((List) c1387810m6q.LIZ)));
                C0SDU.LIZIZ();
                return;
            }
            if (!(abstractC1387800m6p instanceof MixMediaType)) {
                return;
            }
            if (!MementoExtKt.LIZJ(event.LIZ)) {
                this.LIZIZ.LIZLLL(MementoExtKt.LJ(event.LIZ));
                return;
            }
            Job job = this.LIZJ;
            if (job == null || !job.isCompleted()) {
                Job job2 = this.LIZJ;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                ReentrantLock reentrantLock = MemoriesDownloader.LIZJ;
                MemoriesDownloader.Companion.LIZ(event.LIZ);
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SingleImage$handleProcessEvent$2(this, event, null), 2, null);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public SingleImage(C1387810m6q context, MaterialProcessPipeline pipeline) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        this.LIZ = context;
        this.LIZIZ = pipeline;
    }
}
