package com.ss.android.ugc.aweme.lego.business.execution;

import X.C2336501GRh;
import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.CpuMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CpuMonitor {
    public static volatile C2336501GRh cpuTracer;
    public static volatile boolean running;
    public static final CpuMonitor INSTANCE = new CpuMonitor();
    public static final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(741));
    public static long expirationTime = -1;
    public static final LinkedBlockingQueue<CpuTracerControl> control = new LinkedBlockingQueue<>();
    public static final ConcurrentHashMap<String, CpuTracer> tracers = new ConcurrentHashMap<>();

    public static final class LoopRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final CpuMonitor monitor;

        public final CpuMonitor getMonitor() {
            return this.monitor;
        }

        @Override // java.lang.Runnable
        public void run() {
            CpuMonitor cpuMonitor = CpuMonitor.INSTANCE;
            cpuMonitor.check();
            if (CpuMonitor.expirationTime >= 0) {
                cpuMonitor.updateOnce();
                cpuMonitor.getHandler().postDelayed(new LoopRunnable(this.monitor), CpuMonitorExperiment.INSTANCE.getInterval());
            } else {
                synchronized (this.monitor) {
                    CpuMonitor.cpuTracer = null;
                    CpuMonitor.running = false;
                }
            }
        }

        public LoopRunnable(CpuMonitor monitor) {
            Intrinsics.checkNotNullParameter(monitor, "monitor");
            this.monitor = monitor;
        }
    }

    public final void updateOnce() {
        NimbleWorker.executeInBackground((Worker<?>) new Worker() { // from class: com.ss.android.ugc.aweme.lego.business.execution.CpuMonitor.updateOnce.1
            @Override // com.ss.android.ugc.nimbleworker.Worker
            public final Worker.Result<Boolean> doWork() {
                boolean z;
                C2336501GRh c2336501GRh;
                synchronized (CpuMonitor.INSTANCE) {
                    z = false;
                    if (CpuMonitor.running && CpuMonitor.cpuTracer == null) {
                        try {
                            CpuMonitor.cpuTracer = new C2336501GRh();
                            z = true;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.bu.execution.CpuMonitor$updateOnce$1", "dowor", "java/lang/Throwable", ProfileManager.VERSION);
                            CpuMonitor cpuMonitor = CpuMonitor.INSTANCE;
                            CpuMonitor.cpuTracer = null;
                        }
                        c2336501GRh = CpuMonitor.cpuTracer;
                    } else {
                        c2336501GRh = CpuMonitor.cpuTracer;
                    }
                }
                if (c2336501GRh != null) {
                    if (z) {
                        try {
                            c2336501GRh.LIZJ();
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.leg1.bu.execution.CpuMonitor$updateOnce$1", "dowor", "java/lang/Throwable", ProfileManager.VERSION);
                            synchronized (CpuMonitor.INSTANCE) {
                                CpuMonitor cpuMonitor2 = CpuMonitor.INSTANCE;
                                CpuMonitor.cpuTracer = null;
                                return null;
                            }
                        }
                    } else {
                        try {
                            c2336501GRh.LIZLLL();
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.leg1.bu.execution.CpuMonitor$updateOnce$1", "dowor", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    try {
                        float fLIZIZ = c2336501GRh.LIZIZ();
                        Set<Map.Entry<String, CpuTracer>> setEntrySet = CpuMonitor.tracers.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            CpuReceiver cpuReceiver = ((CpuTracer) ((Map.Entry) it.next()).getValue()).getCpuReceiver();
                            if (cpuReceiver != null) {
                                cpuReceiver.update(fLIZIZ);
                            }
                        }
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.leg1.bu.execution.CpuMonitor$updateOnce$1", "dowor", "java/lang/Throwable", ProfileManager.VERSION);
                        Set<Map.Entry<String, CpuTracer>> setEntrySet2 = CpuMonitor.tracers.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
                        Iterator<T> it2 = setEntrySet2.iterator();
                        while (it2.hasNext()) {
                            CpuReceiver cpuReceiver2 = ((CpuTracer) ((Map.Entry) it2.next()).getValue()).getCpuReceiver();
                            if (cpuReceiver2 != null) {
                                cpuReceiver2.update(0.0f);
                            }
                        }
                    }
                }
                return null;
            }
        }, ResourceType.LOCAL_IO);
    }

    private final void startLoopLocked() {
        AsyncStackHandler.postAtFrontOfQueue(getHandler(), new LoopRunnable(this));
    }

    public final Handler getHandler() {
        return (Handler) handler$delegate.getValue();
    }

    private final void startLoop() {
        synchronized (this) {
            if (!running) {
                INSTANCE.startLoopLocked();
                running = true;
            }
        }
    }

    public final void check() {
        boolean z = false;
        for (CpuTracerControl cpuTracerControlPoll = control.poll(); cpuTracerControlPoll != null; cpuTracerControlPoll = control.poll()) {
            if (cpuTracerControlPoll.getType() == 1) {
                tracers.put(cpuTracerControlPoll.getCpuTracer().getScene(), cpuTracerControlPoll.getCpuTracer());
            } else if (cpuTracerControlPoll.getType() == 2) {
                tracers.remove(cpuTracerControlPoll.getCpuTracer().getScene());
            }
            z = true;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!z) {
            long j = expirationTime;
            if (j < 0 || jUptimeMillis <= j) {
                return;
            }
        }
        ConcurrentHashMap<String, CpuTracer> concurrentHashMap = tracers;
        if (concurrentHashMap.size() > 0) {
            ArrayList arrayList = new ArrayList();
            Set<Map.Entry<String, CpuTracer>> setEntrySet = concurrentHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            Object value = null;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (jUptimeMillis > ((CpuTracer) entry.getValue()).getExpiration()) {
                    arrayList.add(((CpuTracer) entry.getValue()).getScene());
                } else if (value == null || ((CpuTracer) value).getExpiration() > ((CpuTracer) entry.getValue()).getExpiration()) {
                    value = entry.getValue();
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                tracers.remove(it2.next());
            }
            CpuTracer cpuTracer2 = (CpuTracer) value;
            if (cpuTracer2 != null) {
                expirationTime = cpuTracer2.getExpiration();
                return;
            } else {
                expirationTime = -1L;
                tracers.clear();
                return;
            }
        }
        expirationTime = -1L;
    }

    public final void stop(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (CpuMonitorExperiment.INSTANCE.getInterval() <= 0) {
            return;
        }
        control.offer(new CpuTracerControl(2, new CpuTracer(scene, 0L, null)));
    }

    public final void start(String scene, CpuReceiver cpuReceiver) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(cpuReceiver, "cpuReceiver");
        start(scene, cpuReceiver, 36000000L);
    }

    public final void start(String scene, CpuReceiver cpuReceiver, long j) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(cpuReceiver, "cpuReceiver");
        if (CpuMonitorExperiment.INSTANCE.getInterval() <= 0) {
            return;
        }
        if (j > 36000000) {
            j = 36000000;
        } else if (j <= 0) {
            return;
        }
        control.offer(new CpuTracerControl(1, new CpuTracer(scene, SystemClock.uptimeMillis() + j, cpuReceiver)));
        startLoop();
    }
}
