package com.bytedance.libcore.runnable;

import X.C1273340j8D;
import X.C1273370j8G;
import X.C440310H8g;
import X.InterfaceC1257740ij3;
import X.RunnableC1252240iaB;
import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.RunnableType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScalpelRunnableCollector {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(207));
    public static final ConcurrentHashMap<Integer, C1273340j8D> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, RunnableC1252240iaB> LIZJ = new ConcurrentHashMap<>();
    public static final AtomicInteger LIZLLL = new AtomicInteger(0);
    public static final AtomicInteger LJ = new AtomicInteger(0);
    public static boolean LJFF;

    @JvmStatic
    public static final void LIZIZ(int i) {
        int value;
        Handler handlerLIZ;
        if (LIZLLL.get() <= 0) {
            return;
        }
        ConcurrentHashMap<Integer, C1273340j8D> concurrentHashMap = LIZIZ;
        if (!concurrentHashMap.containsKey(Integer.valueOf(i))) {
            return;
        }
        C1273340j8D c1273340j8DRemove = concurrentHashMap.remove(Integer.valueOf(i));
        RunnableC1252240iaB runnableC1252240iaBRemove = LIZJ.remove(Integer.valueOf(i));
        if (runnableC1252240iaBRemove != null && (handlerLIZ = C440310H8g.LIZ.LIZ()) != null) {
            QmiHandler.removeCallbacks2(handlerLIZ, runnableC1252240iaBRemove);
        }
        if (c1273340j8DRemove != null) {
            c1273340j8DRemove.LJIIIZ = true;
            c1273340j8DRemove.LIZLLL = SystemClock.uptimeMillis();
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            c1273340j8DRemove.LJFF = jCurrentThreadTimeMillis;
            c1273340j8DRemove.LJI = jCurrentThreadTimeMillis - c1273340j8DRemove.LJ;
            c1273340j8DRemove.LJII = c1273340j8DRemove.LIZLLL - c1273340j8DRemove.LIZJ;
            Lazy lazy = ScalpelRunnableTagHelper.LIZ;
            if (c1273340j8DRemove.LJII >= 300) {
                value = RunnableTag.RT_TC.getValue();
            } else if (((CopyOnWriteArrayList) ScalpelRunnableTagHelper.LIZLLL.getValue()).contains(c1273340j8DRemove.LIZ)) {
                value = RunnableTag.RT_HF.getValue();
            } else if (((ConcurrentHashMap) ScalpelRunnableTagHelper.LIZJ.getValue()).containsKey(c1273340j8DRemove.LIZ)) {
                value = RunnableTag.RT_NORMAL.getValue();
            } else {
                value = RunnableTag.RT_DEFAULT.getValue();
            }
            c1273340j8DRemove.LJIIIIZZ = value;
            if (LJFF) {
                long j = c1273340j8DRemove.LJII;
                if (j < 150 && j > 10) {
                    if (!((CopyOnWriteArrayList) ScalpelRunnableTagHelper.LIZLLL.getValue()).contains(c1273340j8DRemove.LIZ)) {
                        Lazy lazy2 = ScalpelRunnableTagHelper.LIZIZ;
                        Long l = (Long) ((ConcurrentHashMap) lazy2.getValue()).get(c1273340j8DRemove.LIZ);
                        if (l == null) {
                            l = 0L;
                        }
                        ((ConcurrentHashMap) lazy2.getValue()).put(c1273340j8DRemove.LIZ, Long.valueOf(l.longValue() + 1));
                    }
                    Lazy lazy3 = ScalpelRunnableTagHelper.LIZJ;
                    if (!((ConcurrentHashMap) lazy3.getValue()).containsKey(c1273340j8DRemove.LIZ)) {
                        Lazy lazy4 = ScalpelRunnableTagHelper.LIZ;
                        if (!((ConcurrentHashMap) lazy4.getValue()).containsKey(c1273340j8DRemove.LIZ)) {
                            ((ConcurrentHashMap) lazy4.getValue()).put(c1273340j8DRemove.LIZ, new CopyOnWriteArrayList());
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((ConcurrentHashMap) lazy4.getValue()).get(c1273340j8DRemove.LIZ);
                        if (copyOnWriteArrayList != null) {
                            copyOnWriteArrayList.add(Long.valueOf(c1273340j8DRemove.LJII));
                            if (copyOnWriteArrayList.size() >= 3) {
                                try {
                                    ((ConcurrentHashMap) lazy3.getValue()).put(c1273340j8DRemove.LIZ, Long.valueOf((CollectionsKt___CollectionsKt.sumOfLong(copyOnWriteArrayList) / copyOnWriteArrayList.size()) / 2));
                                    copyOnWriteArrayList.clear();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.lib.run.ScalpelRunnableTagHelper", "recordRunnableInfo", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        }
                    }
                }
            }
            Iterator it = ((CopyOnWriteArrayList) LIZ.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1257740ij3) it.next()).LIZ(c1273340j8DRemove, c1273340j8DRemove.LJII, c1273340j8DRemove.LJI);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZ(int i, String name, boolean z, RunnableType subType) {
        Handler handlerLIZ;
        long jLongValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(subType, "subType");
        if (LIZLLL.get() <= 0) {
            return;
        }
        ConcurrentHashMap<Integer, C1273340j8D> concurrentHashMap = LIZIZ;
        if (concurrentHashMap.containsKey(Integer.valueOf(i))) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        String name2 = ThreadMethodProxy.currentThread().getName();
        Intrinsics.checkNotNullExpressionValue(name2, "currentThread().name");
        C1273370j8G.LIZ.getClass();
        C1273340j8D c1273340j8D = new C1273340j8D(name, name2, jUptimeMillis, jCurrentThreadTimeMillis, subType, C1273370j8G.LIZ(), SAppContext.LIZ.LJ());
        concurrentHashMap.put(Integer.valueOf(i), c1273340j8D);
        if (LJFF && (handlerLIZ = C440310H8g.LIZ.LIZ()) != null) {
            final WeakReference weakReference = new WeakReference(ThreadMethodProxy.currentThread());
            final WeakReference weakReference2 = new WeakReference(c1273340j8D);
            Runnable runnable = new Runnable(weakReference, weakReference2) { // from class: X.0iaB
                public CallbackRunnable _d_p;
                public final WeakReference<Thread> a;
                public final WeakReference<C1273340j8D> b;

                /* JADX WARN: Removed duplicated region for block: B:34:0x0072  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
                    /*
                        r9 = this;
                        java.lang.ref.WeakReference<X.0j8D> r0 = r9.b
                        java.lang.Object r0 = r0.get()
                        X.0j8D r0 = (X.C1273340j8D) r0
                        r8 = 0
                        if (r0 == 0) goto L7e
                        boolean r0 = r0.LJIIIZ
                        if (r0 != 0) goto L7e
                        java.lang.ref.WeakReference<java.lang.Thread> r0 = r9.a
                        java.lang.Object r0 = r0.get()
                        java.lang.Thread r0 = (java.lang.Thread) r0
                        if (r0 == 0) goto L7e
                        java.lang.Thread$State r1 = r0.getState()
                        if (r1 == 0) goto L7e
                        java.lang.Thread$State r0 = java.lang.Thread.State.TERMINATED
                        if (r1 == r0) goto L7e
                        boolean r0 = com.bytedance.jarvis.stacktrace.JavaStack.LIZ
                        java.lang.ref.WeakReference<java.lang.Thread> r0 = r9.a
                        java.lang.Object r1 = r0.get()
                        java.lang.Thread r1 = (java.lang.Thread) r1
                        if (r1 == 0) goto L7e
                        java.lang.ref.WeakReference<X.0j8D> r0 = r9.b
                        java.lang.Object r7 = r0.get()
                        X.0j8D r7 = (X.C1273340j8D) r7
                        if (r7 == 0) goto L7e
                        long[] r0 = com.bytedance.jarvis.stacktrace.JavaStack.LIZ(r1)
                        if (r0 == 0) goto L78
                        java.lang.String[] r6 = com.bytedance.jarvis.stacktrace.JavaStack.LIZJ(r0)
                        if (r6 == 0) goto L72
                        java.util.ArrayList r5 = new java.util.ArrayList
                        r5.<init>()
                        int r4 = r6.length
                        r3 = 0
                    L4c:
                        if (r3 >= r4) goto L66
                        r2 = r6[r3]
                        if (r2 == 0) goto L63
                        int r0 = r2.length()
                        if (r0 <= 0) goto L63
                        char r1 = r2.charAt(r8)
                        r0 = 60
                        if (r1 == r0) goto L63
                        r5.add(r2)
                    L63:
                        int r3 = r3 + 1
                        goto L4c
                    L66:
                        java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r5)
                        if (r0 == 0) goto L72
                        java.util.List r0 = kotlin.collections.CollectionsKt.reversed(r0)
                        if (r0 != 0) goto L7c
                    L72:
                        java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                        if (r0 != 0) goto L7c
                    L78:
                        java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                    L7c:
                        r7.LJIIJ = r0
                    L7e:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1252240iaB.run():void");
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "threadRef");
                    Intrinsics.checkNotNullParameter(weakReference2, "runnableInfoRef");
                    this.a = weakReference;
                    this.b = weakReference2;
                }
            };
            Lazy lazy = ScalpelRunnableTagHelper.LIZ;
            Long l = (Long) ((ConcurrentHashMap) ScalpelRunnableTagHelper.LIZJ.getValue()).get(c1273340j8D.LIZ);
            if (l == null) {
                jLongValue = 150;
            } else {
                jLongValue = l.longValue();
            }
            handlerLIZ.postDelayed(runnable, jLongValue);
            ConcurrentHashMap<Integer, RunnableC1252240iaB> concurrentHashMap2 = LIZJ;
            if (concurrentHashMap2.size() >= 256) {
                concurrentHashMap2.clear();
            }
            concurrentHashMap2.put(Integer.valueOf(i), runnable);
        }
    }
}
