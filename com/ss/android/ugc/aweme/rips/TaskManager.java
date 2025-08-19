package com.ss.android.ugc.aweme.rips;

import X.C0MRO;
import X.C1737900vDV;
import X.C19527011Ld;
import X.InterfaceC1728480uyJ;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.TaskManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes46.dex */
public final class TaskManager {
    public final LinkedList<C0MRO> LIZ;
    public final LinkedList<C0MRO> LIZIZ;
    public int LIZJ;
    public final Object LIZLLL;
    public final Set<Thread> LJ;
    public final ThreadLocal<List<String>> LJFF;
    public final int LJI;
    public final boolean LJII;
    public final C19527011Ld LJIIIIZZ;

    public final void LJ() {
        C1737900vDV.LIZ();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        BuildersKt__BuildersKt.runBlocking$default(null, new TaskManager$processBlockMain2$1(this, null), 1, null);
        this.LJIIIIZZ.LIZLLL(SystemClock.elapsedRealtime() - jElapsedRealtime, "main");
    }

    public final void LIZLLL() {
        C1737900vDV.LIZ();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.LJI;
        for (int i2 = 0; i2 < i; i2++) {
            InterfaceC1728480uyJ.LIZ.LIZ().execute(new Runnable() { // from class: X.1E5v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TaskManager taskManager;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    synchronized (this.a) {
                        if (this.a.LIZIZ.isEmpty()) {
                            if (this.a.LIZ.isEmpty()) {
                                return;
                            }
                        }
                        synchronized (this.a.LIZLLL) {
                            taskManager = this.a;
                            taskManager.LIZJ++;
                        }
                        taskManager.LJFF.set(new ArrayList());
                        TaskManager taskManager2 = this.a;
                        int iLIZJ = taskManager2.LIZJ(0, taskManager2.LIZIZ) + taskManager2.LIZJ(0, taskManager2.LIZ);
                        synchronized (this.a.LIZLLL) {
                            r1.LIZJ--;
                            this.a.LIZLLL.notify();
                        }
                        C19527011Ld c19527011Ld = this.a.LJIIIIZZ;
                        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                        String name = threadCurrentThread.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
                        c19527011Ld.LIZLLL(SystemClock.elapsedRealtime() - jElapsedRealtime2, name);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ripsPerf, cost time = ");
                        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime2);
                        sb.append(", work size = ");
                        sb.append(iLIZJ);
                        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
                        List<String> list = this.a.LJFF.get();
                        if (list != null) {
                            for (String str : list) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("ripsPerf, ");
                                sb2.append(str);
                                C1737900vDV.LIZIZ(StringBuilderCache.release(sb2));
                            }
                        }
                    }
                }
            });
        }
        this.LJFF.set(new ArrayList());
        int iLIZJ = LIZJ(0, this.LIZIZ) + LIZJ(0, this.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ripsPerf, cost time = ");
        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        sb.append(", work size = ");
        sb.append(iLIZJ);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        List<String> list = this.LJFF.get();
        if (list != null) {
            for (String str : list) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ripsPerf, ");
                sb2.append(str);
                C1737900vDV.LIZIZ(StringBuilderCache.release(sb2));
            }
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        this.LJIIIIZZ.LIZLLL(jElapsedRealtime2 - jElapsedRealtime, "main");
        synchronized (this.LIZLLL) {
            while (this.LIZJ != 0) {
                this.LIZLLL.wait();
            }
        }
        C1737900vDV.LIZIZ("ripsPerf, wait time end ");
        C19527011Ld c19527011Ld = this.LJIIIIZZ;
        int size = this.LJ.size();
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
        long j = c19527011Ld.LIZJ;
        long j2 = j - c19527011Ld.LIZLLL;
        c19527011Ld.LIZ.put("rips_vm_dry_run", String.valueOf(j2));
        c19527011Ld.LIZ.put("rips_vm_main_thread_wait_time", String.valueOf(jElapsedRealtime3));
        c19527011Ld.LIZ.put("rips_vm_dry_run_percent", String.valueOf(j2 / j));
        c19527011Ld.LIZ.put("rips_vm_hard_worker_size", String.valueOf(size));
    }

    public final void LIZ(List<? extends C0MRO> tasks) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        synchronized (this) {
            if (!(!this.LIZIZ.isEmpty()) && !(!this.LIZ.isEmpty())) {
                LinkedList<C0MRO> linkedList = this.LIZIZ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : tasks) {
                    if (((C0MRO) obj).getTaskPriority() == TaskPriority.High) {
                        arrayList.add(obj);
                    }
                }
                linkedList.addAll(arrayList);
                this.LIZ.addAll(CollectionsKt___CollectionsKt.minus((Iterable) tasks, (Iterable) this.LIZIZ));
                this.LJIIIIZZ.LIZ.put("rips_task_cnt", String.valueOf(tasks.size()));
            } else {
                throw new RuntimeException("TaskManager add task error");
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ripsPerf, addTasks size = ");
        sb.append(tasks.size());
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public final void LIZIZ(CoroutineScope coroutineScope, LinkedList<C0MRO> linkedList) {
        C0MRO next;
        Iterator<C0MRO> it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C0MRO c0mro = next;
                if (!this.LJII && !c0mro.LIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0MRO c0mro2 = next;
        if (c0mro2 != null) {
            linkedList.remove(c0mro2);
            BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new TaskManager$asyncTask$1(this, c0mro2, null), 2, null);
            LIZIZ(coroutineScope, linkedList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int LIZJ(int i, List list) {
        C0MRO c0mro;
        List<String> list2;
        C1737900vDV.LIZIZ("infiniteWork begin");
        synchronized (this) {
            c0mro = null;
            if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C0MRO c0mro2 = (C0MRO) next;
                    if (!this.LJII && !c0mro2.LIZ()) {
                        c0mro = next;
                        break;
                    }
                }
                c0mro = c0mro;
                if (c0mro != null) {
                    TypeIntrinsics.asMutableCollection(list).remove(c0mro);
                }
            } else if (!list.isEmpty()) {
                c0mro = (C0MRO) CollectionsKt__MutableCollectionsKt.removeFirst(list);
            }
        }
        if (c0mro != null) {
            Set<Thread> set = this.LJ;
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            set.add(threadCurrentThread);
            String strRun = c0mro.run();
            if (strRun != null && (list2 = this.LJFF.get()) != null) {
                list2.add(strRun);
            }
            return LIZJ(i + 1, list);
        }
        C1737900vDV.LIZIZ("infiniteWork end");
        return i;
    }

    public TaskManager(int i, boolean z, C19527011Ld ripsTimeStatistics) {
        Intrinsics.checkNotNullParameter(ripsTimeStatistics, "ripsTimeStatistics");
        this.LJI = i;
        this.LJII = z;
        this.LJIIIIZZ = ripsTimeStatistics;
        this.LIZ = new LinkedList<>();
        this.LIZIZ = new LinkedList<>();
        this.LIZLLL = new Object();
        this.LJ = new LinkedHashSet();
        this.LJFF = new ThreadLocal<>();
    }
}
