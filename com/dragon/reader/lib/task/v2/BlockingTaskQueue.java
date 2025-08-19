package com.dragon.reader.lib.task.v2;

import Y.AActionS605S0100000_47;
import Y.AFunctionS478S0100000_47;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.task.v2.LayoutTaskV2;
import com.dragon.reader.lib.util.log.LogHelper;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.ALambdaS878S0100000_47;

/* loaded from: classes43.dex */
public final class BlockingTaskQueue {
    public LayoutTaskV2 LIZ;
    public LayoutTaskV2 LIZIZ;
    public final ReentrantLock LIZJ;
    public final Condition LIZLLL;
    public boolean LJ;

    public BlockingTaskQueue() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LIZJ = reentrantLock;
        this.LIZLLL = reentrantLock.newCondition();
    }

    public final void LIZIZ() {
        ReentrantLock reentrantLock = this.LIZJ;
        ALambdaS878S0100000_47 aLambdaS878S0100000_47 = new ALambdaS878S0100000_47(this, 118);
        reentrantLock.lock();
        try {
            Object objInvoke = aLambdaS878S0100000_47.invoke();
            reentrantLock.unlock();
            List list = (List) objInvoke;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((LayoutTaskV2) it.next()).LIZ();
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void LIZ(LayoutTaskV2 layoutTaskV2) {
        this.LIZ = layoutTaskV2;
        AtomicReference<LayoutTaskV2.State> atomicReference = layoutTaskV2.LIZLLL;
        LayoutTaskV2.State state = LayoutTaskV2.State.Initial;
        LayoutTaskV2.State state2 = LayoutTaskV2.State.Running;
        while (!atomicReference.compareAndSet(state, state2)) {
            if (atomicReference.get() != state) {
                return;
            }
        }
        LogHelper logHelper = layoutTaskV2.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(layoutTaskV2);
        sb.append(" execute delayed:");
        sb.append(System.currentTimeMillis() - layoutTaskV2.LJII);
        logHelper.info(StringBuilderCache.release(sb));
        layoutTaskV2.LJ = layoutTaskV2.LJFF.subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS478S0100000_47(layoutTaskV2, 11)).doFinally(new AActionS605S0100000_47(layoutTaskV2, 4)).subscribe();
    }
}
