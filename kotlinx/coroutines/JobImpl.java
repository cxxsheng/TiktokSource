package kotlinx.coroutines;

import kotlin.Unit;

/* loaded from: classes6.dex */
public class JobImpl extends JobSupport implements CompletableJob {
    public final boolean handlesException;

    @Override // kotlinx.coroutines.JobSupport
    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return true;
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean getHandlesException$kotlinx_coroutines_core() {
        return this.handlesException;
    }

    @Override // kotlinx.coroutines.CompletableJob
    public boolean complete() {
        return makeCompleting$kotlinx_coroutines_core(Unit.INSTANCE);
    }

    private final boolean handlesException() {
        JobNode jobNode;
        JobSupport job;
        JobNode jobNode2;
        DisposableHandle parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core instanceof ChildHandleNode) {
            jobNode = (JobNode) parentHandle$kotlinx_coroutines_core;
        } else {
            jobNode = null;
        }
        if (jobNode != null && (job = jobNode.getJob()) != null) {
            while (!job.getHandlesException$kotlinx_coroutines_core()) {
                DisposableHandle parentHandle$kotlinx_coroutines_core2 = job.getParentHandle$kotlinx_coroutines_core();
                if (!(parentHandle$kotlinx_coroutines_core2 instanceof ChildHandleNode) || (jobNode2 = (JobNode) parentHandle$kotlinx_coroutines_core2) == null || (job = jobNode2.getJob()) == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public JobImpl(Job job) {
        super(true);
        initParentJob(job);
        this.handlesException = handlesException();
    }

    @Override // kotlinx.coroutines.CompletableJob
    public boolean completeExceptionally(Throwable th) {
        return makeCompleting$kotlinx_coroutines_core(new CompletedExceptionally(th, false, 2, null));
    }
}
