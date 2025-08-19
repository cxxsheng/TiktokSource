package com.bytedance.ttnet.config;

import X.C1A5C;
import X.C1A5D;
import X.C2177611A4e;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.asynctask.NetworkAsyncTaskType;
import com.bytedance.frameworks.baselib.network.http.exception.DroppedByThrottleControlException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsRunnable;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes41.dex */
public final class TTHttpCallThrottleControl implements IHttpCallThrottleControl {
    public static volatile TTHttpCallThrottleControl LJIILIIL;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final Map<String, C2177611A4e> LIZIZ = new ConcurrentHashMap();
    public volatile C2177611A4e LIZJ = new C2177611A4e();
    public final Lock LIZLLL;
    public final Lock LJ;
    public final Set<Request> LJFF;
    public final Set<Request> LJI;
    public final AtomicLong LJII;
    public final Set<Request> LJIIIIZZ;
    public final Map<Runnable, Executor> LJIIIZ;
    public final Lock LJIIJ;
    public final Lock LJIIJJI;
    public final Condition LJIIL;

    public enum DelayMode {
        NO_DELAY,
        BLACK_LIST,
        WHITE_LIST,
        RUNTIME,
        NOT_REACHED
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final /* synthetic */ Request setOriginalRequestProperties(Request request) {
        IHttpCallThrottleControl.CC.$default$setOriginalRequestProperties(this, request);
        return request;
    }

    public static TTHttpCallThrottleControl LIZIZ() {
        if (LJIILIIL == null) {
            synchronized (TTHttpCallThrottleControl.class) {
                if (LJIILIIL == null) {
                    LJIILIIL = new TTHttpCallThrottleControl();
                }
            }
        }
        return LJIILIIL;
    }

    public final boolean LJFF() {
        if (System.currentTimeMillis() - this.LJII.get() > this.LIZJ.LJIILIIL || ((CopyOnWriteArraySet) this.LJIIIIZZ).size() <= 0) {
            return true;
        }
        return false;
    }

    public TTHttpCallThrottleControl() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.LIZLLL = reentrantReadWriteLock.readLock();
        this.LJ = reentrantReadWriteLock.writeLock();
        this.LJFF = new CopyOnWriteArraySet();
        this.LJI = new CopyOnWriteArraySet();
        this.LJII = new AtomicLong(0L);
        this.LJIIIIZZ = new CopyOnWriteArraySet();
        this.LJIIIZ = new ConcurrentHashMap();
        this.LJIIJ = new ReentrantReadWriteLock().writeLock();
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LJIIJJI = reentrantLock;
        this.LJIIL = reentrantLock.newCondition();
    }

    public final void LJI() {
        Logger.debug();
        ((ReentrantLock) this.LJIIJJI).lock();
        try {
            this.LJIIL.signalAll();
            ((ReentrantLock) this.LJIIJJI).unlock();
            this.LIZLLL.lock();
            try {
                int i = this.LIZJ.LJIILLIIL;
                int i2 = this.LIZJ.LJIILL;
                this.LIZLLL.unlock();
                this.LJIIJ.lock();
                try {
                    for (Map.Entry entry : ((ConcurrentHashMap) this.LJIIIZ).entrySet()) {
                        final Runnable runnable = (Runnable) entry.getKey();
                        final Executor executor = (Executor) entry.getValue();
                        final int iLIZLLL = LIZLLL(i, i2, true);
                        final long j = iLIZLLL;
                        C1A5C.LIZ(NetworkAsyncTaskType.NETWORK).LIZIZ(new C1A5D(j) { // from class: X.1A4w
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.d.LJIIJ.lock();
                                try {
                                    if (((ConcurrentHashMap) this.d.LJIIIZ).containsKey(runnable)) {
                                        Runnable runnable2 = runnable;
                                        if (runnable2 instanceof SsRunnable) {
                                            RetrofitMetrics retrofitMetrics = ((SsRunnable) runnable2).getRetrofitMetrics();
                                            retrofitMetrics.stateDelayTime = System.currentTimeMillis() - retrofitMetrics.delayStartTimeStamp;
                                            retrofitMetrics.randomSendTime = iLIZLLL;
                                        }
                                        Logger.debug();
                                        executor.execute(runnable);
                                        ((ConcurrentHashMap) this.d.LJIIIZ).remove(runnable);
                                    }
                                } finally {
                                    this.d.LJIIJ.unlock();
                                }
                            }
                        });
                    }
                    this.LJIIJ.unlock();
                    ((CopyOnWriteArraySet) this.LJFF).clear();
                    ((CopyOnWriteArraySet) this.LJI).clear();
                } catch (Throwable th) {
                    this.LJIIJ.unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                this.LIZLLL.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            ((ReentrantLock) this.LJIIJJI).unlock();
            throw th3;
        }
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final void notifyRequestCompleted(final Request request) {
        if ((!this.LIZ.get() && ((CopyOnWriteArraySet) this.LJIIIIZZ).size() <= 0) || request == null) {
            return;
        }
        C1A5C.LIZ(NetworkAsyncTaskType.NETWORK).LIZIZ(new C1A5D() { // from class: X.1A4x
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zRemove = ((CopyOnWriteArraySet) this.b.LJIIIIZZ).remove(request);
                if (Logger.debug()) {
                    request.getMetrics();
                }
                ((CopyOnWriteArraySet) this.b.LJFF).remove(request);
                ((CopyOnWriteArraySet) this.b.LJI).remove(request);
                if (zRemove && ((CopyOnWriteArraySet) this.b.LJIIIIZZ).size() == 0) {
                    Logger.debug();
                    this.b.LJI();
                }
            }
        });
    }

    public final void LJII(String str) {
        LJI();
        C2177611A4e c2177611A4e = (C2177611A4e) ((ConcurrentHashMap) this.LIZIZ).get(str);
        this.LJ.lock();
        try {
            Logger.debug();
            if (c2177611A4e != this.LIZJ) {
                if (c2177611A4e == null) {
                    c2177611A4e = new C2177611A4e();
                }
                this.LIZJ = c2177611A4e;
                if (this.LIZJ.LIZ != DelayMode.NO_DELAY) {
                    C1A5C c1a5cLIZ = C1A5C.LIZ(NetworkAsyncTaskType.NETWORK);
                    final long j = this.LIZJ.LIZLLL;
                    c1a5cLIZ.LIZIZ(new C1A5D(j) { // from class: X.1A4y
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJII("");
                        }
                    });
                }
            }
        } finally {
            this.LJ.unlock();
        }
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final void maybeDropRequestOrBlockingDelay(Request request) {
        if (this.LIZ.get() && request != null && request.getPath() != null && request.getMetrics() != null) {
            this.LIZLLL.lock();
            try {
                try {
                    int iLIZJ = LIZJ(false, this.LIZJ, request);
                    Logger.debug();
                    this.LIZLLL.unlock();
                    if (iLIZJ > 0) {
                        ((CopyOnWriteArraySet) this.LJI).add(request);
                        request.getMetrics().delayStartTimeStamp = System.currentTimeMillis();
                        request.getMetrics().delayedWithState = true;
                        try {
                            try {
                                Thread.sleep(iLIZJ);
                                return;
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ttn.con1.TTHttpCallThrottleControl", "sleepForSpecificTimeMs", "java/lang/InterruptedException", ProfileManager.VERSION);
                                throw new RuntimeException(e);
                            }
                        } finally {
                            request.getMetrics().stateDelayTime = System.currentTimeMillis() - request.getMetrics().delayStartTimeStamp;
                        }
                    }
                    if (iLIZJ == 0) {
                        return;
                    }
                    this.LIZLLL.lock();
                    int i = this.LIZJ.LJIILLIIL;
                    int i2 = this.LIZJ.LJIILL;
                    int i3 = this.LIZJ.LJIILJJIL;
                    try {
                        try {
                            if (this.LIZJ.LIZ == DelayMode.RUNTIME && LIZ(this.LIZJ, request)) {
                                if (!LJFF()) {
                                    this.LIZLLL.unlock();
                                    ((ReentrantLock) this.LJIIJJI).lock();
                                    try {
                                        try {
                                            request.getMetrics().delayStartTimeStamp = SystemClock.uptimeMillis();
                                            ((CopyOnWriteArraySet) this.LJI).add(request);
                                            Logger.debug();
                                            this.LJIIL.await(i3, TimeUnit.MILLISECONDS);
                                            int iLIZLLL = LIZLLL(i, i2, false);
                                            long j = iLIZLLL;
                                            request.getMetrics().randomSendTime = j;
                                            if (iLIZLLL > 0) {
                                                Thread.sleep(j);
                                            }
                                            Logger.debug();
                                            request.getMetrics().stateDelayTime = SystemClock.uptimeMillis() - request.getMetrics().delayStartTimeStamp;
                                            request.getMetrics().delayedWithState = true;
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.ttn.con1.TTHttpCallThrottleControl", "maybeDropRequestOrBlockingDelay", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    } finally {
                                        ((ReentrantLock) this.LJIIJJI).unlock();
                                    }
                                }
                            }
                        } finally {
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ttn.con1.TTHttpCallThrottleControl", "maybeDropRequestOrBlockingDelay", "java/lang/Exception", ProfileManager.VERSION);
                        throw e3;
                    }
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.ttn.con1.TTHttpCallThrottleControl", "maybeDropRequestOrBlockingDelay", "java/lang/Exception", ProfileManager.VERSION);
                    throw e4;
                }
            } finally {
            }
        }
    }

    public static boolean LJ(String str, Set set) {
        if (str == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArraySet) set).iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean LIZ(C2177611A4e c2177611A4e, Request request) {
        if (LJ(request.getPath(), c2177611A4e.LJIIJ)) {
            this.LJII.set(System.currentTimeMillis());
            ((CopyOnWriteArraySet) this.LJIIIIZZ).add(request);
            Logger.debug();
            return false;
        }
        if (((CopyOnWriteArraySet) c2177611A4e.LJIIJJI).size() > 0) {
            return LJ(request.getPath(), c2177611A4e.LJIIJJI);
        }
        if (((CopyOnWriteArraySet) c2177611A4e.LJIIL).size() <= 0) {
            return true;
        }
        return !LJ(request.getPath(), c2177611A4e.LJIIL);
    }

    public final int LIZLLL(int i, int i2, boolean z) {
        if (z) {
            if (((CopyOnWriteArraySet) this.LJFF).size() <= 5) {
                return 0;
            }
        } else if (((CopyOnWriteArraySet) this.LJI).size() <= 5) {
            return 0;
        }
        return new SecureRandom().nextInt((i2 - i) + 1) + i;
    }

    public final int LIZJ(boolean z, C2177611A4e c2177611A4e, Request request) throws DroppedByThrottleControlException {
        request.getMetrics().delayState = c2177611A4e.LIZIZ;
        request.getMetrics().syncDelayCount = ((CopyOnWriteArraySet) this.LJI).size();
        request.getMetrics().asyncDelayCount = ((CopyOnWriteArraySet) this.LJFF).size();
        if (!LJ(request.getPath(), c2177611A4e.LJI)) {
            if (z) {
                if (((CopyOnWriteArraySet) this.LJFF).size() >= c2177611A4e.LJFF) {
                    return 0;
                }
            } else if (((CopyOnWriteArraySet) this.LJI).size() >= c2177611A4e.LJ) {
                return 0;
            }
            DelayMode delayMode = c2177611A4e.LIZ;
            if (delayMode == DelayMode.BLACK_LIST) {
                Map<String, Integer> map = c2177611A4e.LJII;
                String path = request.getPath();
                if (path == null) {
                    return 0;
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
                for (String str : concurrentHashMap.keySet()) {
                    if (path.startsWith(str)) {
                        Integer num = (Integer) concurrentHashMap.get(str);
                        if (num == null) {
                            return 0;
                        }
                        return num.intValue();
                    }
                }
                return 0;
            }
            if (delayMode == DelayMode.WHITE_LIST) {
                if (LJ(request.getPath(), c2177611A4e.LJIIIIZZ)) {
                    return 0;
                }
                return c2177611A4e.LJIIIZ;
            }
            return -1;
        }
        throw new DroppedByThrottleControlException();
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final boolean maybeDropRequestOrAsyncDelay(final Request request, final Executor executor, final Runnable runnable) {
        if (!this.LIZ.get() || request == null || request.getPath() == null || request.getMetrics() == null) {
            return false;
        }
        this.LIZLLL.lock();
        int i = this.LIZJ.LJIILJJIL;
        try {
            try {
                int iLIZJ = LIZJ(true, this.LIZJ, request);
                Logger.debug();
                if (iLIZJ > 0) {
                    LJIIIIZZ(iLIZJ, executor, runnable, request);
                    return true;
                }
                if (iLIZJ == 0 || this.LIZJ.LIZ != DelayMode.RUNTIME || !LIZ(this.LIZJ, request) || LJFF()) {
                    return false;
                }
                this.LIZLLL.unlock();
                this.LJIIJ.lock();
                try {
                    ((CopyOnWriteArraySet) this.LJFF).add(request);
                    Logger.debug();
                    request.getMetrics().delayStartTimeStamp = System.currentTimeMillis();
                    ((ConcurrentHashMap) this.LJIIIZ).put(runnable, executor);
                    request.getMetrics().delayedWithState = true;
                    final long j = i;
                    C1A5C.LIZ(NetworkAsyncTaskType.NETWORK).LIZIZ(new C1A5D(j) { // from class: X.1A4v
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.d.LJIIJ.lock();
                            try {
                                if (((ConcurrentHashMap) this.d.LJIIIZ).containsKey(runnable)) {
                                    Logger.debug();
                                    request.getMetrics().stateDelayTime = System.currentTimeMillis() - request.getMetrics().delayStartTimeStamp;
                                    executor.execute(runnable);
                                    ((ConcurrentHashMap) this.d.LJIIIZ).remove(runnable);
                                }
                            } finally {
                                this.d.LJIIJ.unlock();
                            }
                        }
                    });
                    return true;
                } finally {
                    this.LJIIJ.unlock();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ttn.con1.TTHttpCallThrottleControl", "maybeDropRequestOrAsyncDelay", "java/lang/Exception", ProfileManager.VERSION);
                throw e;
            }
        } finally {
            this.LIZLLL.unlock();
        }
    }

    public final void LJIIIIZZ(final int i, final Executor executor, final Runnable runnable, final Request request) {
        if (i <= 0) {
            return;
        }
        request.getMetrics().delayStartTimeStamp = System.currentTimeMillis();
        request.getMetrics().delayedWithState = true;
        SsRunnable ssRunnable = new SsRunnable() { // from class: X.0jde
            public CallbackRunnable _d_p;

            @Override // com.bytedance.retrofit2.SsRunnable
            public final int getRequestDelayTime() {
                return i;
            }

            @Override // com.bytedance.retrofit2.SsRunnable
            public final RetrofitMetrics getRetrofitMetrics() {
                return request.getMetrics();
            }

            @Override // com.bytedance.retrofit2.SsRunnable
            public final boolean isStreaming() {
                return request.isResponseStreaming();
            }

            @Override // com.bytedance.retrofit2.SsRunnable
            public final int priority() {
                return request.getPriorityLevel();
            }

            @Override // java.lang.Runnable
            public final void run() {
                request.getMetrics().stateDelayTime = System.currentTimeMillis() - request.getMetrics().delayStartTimeStamp;
                executor.execute(runnable);
            }
        };
        ((CopyOnWriteArraySet) this.LJFF).add(request);
        executor.execute(ssRunnable);
    }
}
