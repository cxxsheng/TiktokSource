package kotlinx.coroutines.scheduling;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public final class WorkQueue {
    public volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    public final AtomicReferenceArray<Task> buffer = new AtomicReferenceArray<>(128);
    public volatile /* synthetic */ int consumerIndex$volatile;
    public volatile /* synthetic */ Object lastScheduledTask$volatile;
    public volatile /* synthetic */ int producerIndex$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater lastScheduledTask$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(WorkQueue.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater producerIndex$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "producerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater consumerIndex$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "consumerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater blockingTasksInBuffer$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "blockingTasksInBuffer$volatile");

    public final Task pollBlocking() {
        return pollWithExclusiveMode(true);
    }

    private final int getBufferSize() {
        return producerIndex$volatile$FU.get(this) - consumerIndex$volatile$FU.get(this);
    }

    public final int getSize$kotlinx_coroutines_core() {
        if (lastScheduledTask$volatile$FU.get(this) != null) {
            return getBufferSize() + 1;
        }
        return getBufferSize();
    }

    public final Task poll() {
        Task task = (Task) lastScheduledTask$volatile$FU.getAndSet(this, null);
        if (task == null) {
            return pollBuffer();
        }
        return task;
    }

    private final Task pollBuffer() {
        Task andSet;
        while (true) {
            int i = consumerIndex$volatile$FU.get(this);
            if (i - producerIndex$volatile$FU.get(this) == 0) {
                return null;
            }
            int i2 = i & NitaOptAB.OPEN_ALL;
            if (consumerIndex$volatile$FU.compareAndSet(this, i, i + 1) && (andSet = this.buffer.getAndSet(i2, null)) != null) {
                decrementIfBlocking(andSet);
                return andSet;
            }
        }
    }

    private final boolean pollTo(GlobalQueue globalQueue) {
        Task taskPollBuffer = pollBuffer();
        if (taskPollBuffer == null) {
            return false;
        }
        globalQueue.addLast(taskPollBuffer);
        return true;
    }

    private final void decrementIfBlocking(Task task) {
        if (task != null && task.taskContext.getTaskMode() == 1) {
            blockingTasksInBuffer$volatile$FU.decrementAndGet(this);
        }
    }

    public final void offloadAllWorkTo(GlobalQueue globalQueue) {
        Object andSet = lastScheduledTask$volatile$FU.getAndSet(this, null);
        if (andSet != null) {
            globalQueue.addLast(andSet);
        }
        while (pollTo(globalQueue)) {
        }
    }

    private final Task addLast(Task task) {
        if (getBufferSize() == 127) {
            return task;
        }
        if (task.taskContext.getTaskMode() == 1) {
            blockingTasksInBuffer$volatile$FU.incrementAndGet(this);
        }
        int i = producerIndex$volatile$FU.get(this) & NitaOptAB.OPEN_ALL;
        while (this.buffer.get(i) != null) {
            Thread.yield();
        }
        this.buffer.lazySet(i, task);
        producerIndex$volatile$FU.incrementAndGet(this);
        return null;
    }

    private final Task stealWithExclusiveMode(int i) {
        int i2 = consumerIndex$volatile$FU.get(this);
        int i3 = producerIndex$volatile$FU.get(this);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        while (i2 != i3) {
            if (z && blockingTasksInBuffer$volatile$FU.get(this) == 0) {
                return null;
            }
            int i4 = i2 + 1;
            Task taskTryExtractFromTheMiddle = tryExtractFromTheMiddle(i2, z);
            if (taskTryExtractFromTheMiddle == null) {
                i2 = i4;
            } else {
                return taskTryExtractFromTheMiddle;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        r2 = kotlinx.coroutines.scheduling.WorkQueue.consumerIndex$volatile$FU.get(r4);
        r1 = kotlinx.coroutines.scheduling.WorkQueue.producerIndex$volatile$FU.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r2 == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (r5 == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (kotlinx.coroutines.scheduling.WorkQueue.blockingTasksInBuffer$volatile$FU.get(r4) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        r1 = r1 - 1;
        r0 = tryExtractFromTheMiddle(r1, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (r0 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlinx.coroutines.scheduling.Task pollWithExclusiveMode(boolean r5) {
        /*
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = getLastScheduledTask$volatile$FU()
            java.lang.Object r2 = r0.get(r4)
            kotlinx.coroutines.scheduling.Task r2 = (kotlinx.coroutines.scheduling.Task) r2
            r3 = 0
            if (r2 == 0) goto L2d
            kotlinx.coroutines.scheduling.TaskContext r0 = r2.taskContext
            int r1 = r0.getTaskMode()
            r0 = 1
            if (r1 != r0) goto L2b
            r0 = 1
        L17:
            if (r0 != r5) goto L2d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = getLastScheduledTask$volatile$FU()
        L1d:
            boolean r0 = r1.compareAndSet(r4, r2, r3)
            if (r0 == 0) goto L24
            return r2
        L24:
            java.lang.Object r0 = r1.get(r4)
            if (r0 == r2) goto L1d
            goto L0
        L2b:
            r0 = 0
            goto L17
        L2d:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = getConsumerIndex$volatile$FU()
            int r2 = r0.get(r4)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = getProducerIndex$volatile$FU()
            int r1 = r0.get(r4)
        L3d:
            if (r2 == r1) goto L55
            if (r5 == 0) goto L4c
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = getBlockingTasksInBuffer$volatile$FU()
            int r0 = r0.get(r4)
            if (r0 != 0) goto L4c
            return r3
        L4c:
            int r1 = r1 + (-1)
            kotlinx.coroutines.scheduling.Task r0 = r4.tryExtractFromTheMiddle(r1, r5)
            if (r0 == 0) goto L3d
            return r0
        L55:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.WorkQueue.pollWithExclusiveMode(boolean):kotlinx.coroutines.scheduling.Task");
    }

    public final Task add(Task task, boolean z) {
        if (z) {
            return addLast(task);
        }
        Task task2 = (Task) lastScheduledTask$volatile$FU.getAndSet(this, task);
        if (task2 == null) {
            return null;
        }
        return addLast(task2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long trySteal(int i, Ref.ObjectRef<Task> objectRef) {
        T tStealWithExclusiveMode;
        if (i == 3) {
            tStealWithExclusiveMode = pollBuffer();
        } else {
            tStealWithExclusiveMode = stealWithExclusiveMode(i);
        }
        if (tStealWithExclusiveMode != 0) {
            objectRef.element = tStealWithExclusiveMode;
            return -1L;
        }
        return tryStealLastScheduled(i, objectRef);
    }

    private final Task tryExtractFromTheMiddle(int i, boolean z) {
        boolean z2;
        int i2 = i & NitaOptAB.OPEN_ALL;
        Task task = this.buffer.get(i2);
        if (task != null) {
            if (task.taskContext.getTaskMode() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 == z) {
                AtomicReferenceArray<Task> atomicReferenceArray = this.buffer;
                while (!atomicReferenceArray.compareAndSet(i2, task, null)) {
                    if (atomicReferenceArray.get(i2) != task) {
                    }
                }
                if (z) {
                    blockingTasksInBuffer$volatile$FU.decrementAndGet(this);
                }
                return task;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Object, kotlinx.coroutines.scheduling.Task] */
    private final long tryStealLastScheduled(int i, Ref.ObjectRef<Task> objectRef) {
        int i2;
        while (true) {
            ?? r5 = (Task) lastScheduledTask$volatile$FU.get(this);
            if (r5 == 0) {
                return -2L;
            }
            if (r5.taskContext.getTaskMode() == 1) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            if ((i2 & i) == 0) {
                return -2L;
            }
            long jNanoTime = TasksKt.schedulerTimeSource.nanoTime() - r5.submissionTime;
            long j = TasksKt.WORK_STEALING_TIME_RESOLUTION_NS;
            if (jNanoTime < j) {
                return j - jNanoTime;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = lastScheduledTask$volatile$FU;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, r5, null)) {
                if (atomicReferenceFieldUpdater.get(this) != r5) {
                    break;
                }
            }
            objectRef.element = r5;
            return -1L;
        }
    }
}
