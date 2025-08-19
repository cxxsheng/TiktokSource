package com.ss.android.ugc.aweme.memories.importpipeline;

import X.AbstractC1387760m6l;
import X.AbstractC1387800m6p;
import X.C0SDU;
import X.C1387340m65;
import X.C1387810m6q;
import X.C1387820m6r;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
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
public final class MultiImage extends AbstractC1387800m6p {
    public final C1387810m6q LIZ;
    public Job LIZIZ;

    @Override // X.AbstractC1387800m6p
    public final void LIZIZ() {
        C1387810m6q c1387810m6q = this.LIZ;
        if (c1387810m6q.LIZIZ instanceof SingleImage) {
            Iterator<Memento> it = c1387810m6q.LIZ.iterator();
            while (it.hasNext()) {
                LIZJ(new C1387820m6r(it.next()));
            }
        }
    }

    public MultiImage(C1387810m6q context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.AbstractC1387800m6p
    public final void LIZJ(AbstractC1387760m6l event) {
        Job job;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1387820m6r) {
            if (MementoExtKt.LIZJ(event.LIZ)) {
                this.LIZIZ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MultiImage$handleProcessEvent$1(event, this, null), 2, null);
                return;
            }
            String strLJ = MementoExtKt.LJ(event.LIZ);
            if (strLJ == null) {
                strLJ = "";
            }
            C0SDU.LJIIJJI(null, strLJ, MemoriesDataCenter.LIZJ(), false, true);
            return;
        }
        if (event instanceof C1387340m65) {
            if (MementoExtKt.LIZJ(event.LIZ) && (job = this.LIZIZ) != null && !job.isCompleted()) {
                Job job2 = this.LIZIZ;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                ReentrantLock reentrantLock = MemoriesDownloader.LIZJ;
                MemoriesDownloader.Companion.LIZ(event.LIZ);
            }
            C1387810m6q c1387810m6q = this.LIZ;
            if (!(c1387810m6q.LIZIZ instanceof MixMediaType)) {
                return;
            }
            Iterator<Memento> it = c1387810m6q.LIZ.iterator();
            while (it.hasNext()) {
                LIZJ(new C1387820m6r(it.next()));
            }
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}
