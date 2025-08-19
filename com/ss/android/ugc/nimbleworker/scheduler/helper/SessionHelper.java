package com.ss.android.ugc.nimbleworker.scheduler.helper;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.LocalConfig;
import com.ss.android.ugc.nimbleworker.debug.DebugFile;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes21.dex */
public final class SessionHelper {
    public static volatile boolean enable;
    public static volatile boolean enableCache;
    public static volatile Hook hook;
    public static final ConcurrentLinkedQueue<SessionPtr> sessionPtrCache = new ConcurrentLinkedQueue<>();
    public static final ThreadLocal<SessionPtr> sessionLocal = new ThreadLocal<>();
    public static final ThreadLocal<RecordPtr> recordLocal = new ThreadLocal<>();
    public static final AtomicLong autoStart = new AtomicLong(0);
    public static final AtomicLong autoSession = new AtomicLong(0);

    public interface Hook {
        void record(long j, long j2);
    }

    public static class RecordPtr {
        public RecordPtr next;
        public RecordPtr prev;
        public long start = -1;
        public long duration = -1;
        public long cpuDuration = -1;

        public RecordPtr pop() {
            RecordPtr recordPtr = this.prev;
            if (recordPtr == null) {
                return null;
            }
            recordPtr.next = null;
            this.prev = null;
            return recordPtr;
        }

        public void push(RecordPtr recordPtr) {
            recordPtr.prev = this;
            this.next = recordPtr;
        }
    }

    public static class SessionPtr {
        public SessionPtr next;
        public SessionPtr prev;
        public long session = -1;
        public long level = -1;
        public long strategy = -1;

        public SessionPtr pop() {
            SessionPtr sessionPtr = this.prev;
            if (sessionPtr == null) {
                return null;
            }
            sessionPtr.next = null;
            this.prev = null;
            return sessionPtr;
        }

        public void push(SessionPtr sessionPtr) {
            sessionPtr.prev = this;
            this.next = sessionPtr;
        }
    }

    public static SessionPtr sessionLocal() {
        return sessionLocal.get();
    }

    public static SessionPtr sessionEnd() {
        ThreadLocal<SessionPtr> threadLocal = sessionLocal;
        SessionPtr sessionPtr = threadLocal.get();
        if (sessionPtr != null) {
            threadLocal.set(sessionPtr.pop());
        }
        return sessionPtr;
    }

    public static RecordPtr recordEnd() {
        ThreadLocal<RecordPtr> threadLocal = recordLocal;
        RecordPtr recordPtr = threadLocal.get();
        if (recordPtr != null) {
            threadLocal.set(recordPtr.pop());
            if (recordPtr.duration >= 0) {
                recordPtr.duration = SystemClock.uptimeMillis() - recordPtr.duration;
            }
            if (recordPtr.cpuDuration >= 0) {
                recordPtr.cpuDuration = SystemClock.currentThreadTimeMillis() - recordPtr.cpuDuration;
            }
        }
        return recordPtr;
    }

    public static long autoSessionKey() {
        AtomicLong atomicLong = autoStart;
        long jIncrementAndGet = atomicLong.incrementAndGet();
        if (jIncrementAndGet < 0 || jIncrementAndGet > 61439) {
            synchronized (SessionHelper.class) {
                jIncrementAndGet = atomicLong.incrementAndGet();
                if (jIncrementAndGet < 0 || jIncrementAndGet > 61439) {
                    atomicLong.set(0L);
                    jIncrementAndGet = atomicLong.incrementAndGet();
                }
            }
        }
        return jIncrementAndGet << 32;
    }

    public static long autoSessionKey(long j) {
        AtomicLong atomicLong = autoSession;
        long jIncrementAndGet = atomicLong.incrementAndGet();
        if (jIncrementAndGet < 0 || jIncrementAndGet > EnvExperiment.INTERVAL_MASK) {
            synchronized (SessionHelper.class) {
                jIncrementAndGet = atomicLong.incrementAndGet();
                if (jIncrementAndGet < 0 || jIncrementAndGet > EnvExperiment.INTERVAL_MASK) {
                    atomicLong.set(0L);
                    jIncrementAndGet = atomicLong.incrementAndGet();
                }
            }
        }
        return (j & (-65536)) + jIncrementAndGet;
    }

    public static void recycle(SessionPtr sessionPtr) {
        if (!enableCache || sessionPtr == null) {
            return;
        }
        sessionPtr.session = -1L;
        sessionPtr.level = -1L;
        sessionPtr.strategy = -1L;
        sessionPtr.prev = null;
        sessionPtr.next = null;
        ConcurrentLinkedQueue<SessionPtr> concurrentLinkedQueue = sessionPtrCache;
        if (concurrentLinkedQueue.size() < 256) {
            concurrentLinkedQueue.offer(sessionPtr);
        }
    }

    public static RecordPtr recordStart(long j) {
        SessionPtr sessionPtrSessionLocal;
        RecordPtr recordPtr = new RecordPtr();
        long jUptimeMillis = SystemClock.uptimeMillis();
        recordPtr.start = jUptimeMillis;
        recordPtr.duration = jUptimeMillis;
        recordPtr.cpuDuration = SystemClock.currentThreadTimeMillis();
        ThreadLocal<RecordPtr> threadLocal = recordLocal;
        RecordPtr recordPtr2 = threadLocal.get();
        if (recordPtr2 != null) {
            recordPtr2.push(recordPtr);
        }
        threadLocal.set(recordPtr);
        if (LocalConfig.enableDebug && (sessionPtrSessionLocal = sessionLocal()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Running sessionParent(");
            sb.append(sessionPtrSessionLocal.session);
            sb.append("), sessionKey(");
            sb.append(j);
            sb.append(")");
            DebugFile.d("NimbleLocalSession", StringBuilderCache.release(sb));
        }
        return recordPtr;
    }

    public static void hookRecord(long j, long j2) {
        if (hook != null) {
            hook.record(j, j2);
        }
    }

    public static void printSessionStack(String str, long j) {
        if (LocalConfig.enableDebug) {
            int i = 0;
            for (StackTraceElement stackTraceElement : ThreadMethodProxy.currentThread().getStackTrace()) {
                if (stackTraceElement != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sessionKey(");
                    sb.append(j);
                    sb.append(") ");
                    sb.append(i);
                    sb.append(": ");
                    sb.append(stackTraceElement);
                    DebugFile.d(str, StringBuilderCache.release(sb));
                    i++;
                }
            }
        }
    }

    public static SessionPtr create(long j, long j2, long j3) {
        SessionPtr sessionPtrPoll = sessionPtrCache.poll();
        if (sessionPtrPoll == null) {
            sessionPtrPoll = new SessionPtr();
        }
        sessionPtrPoll.session = j;
        sessionPtrPoll.level = j2;
        sessionPtrPoll.strategy = j3;
        return sessionPtrPoll;
    }

    public static SessionPtr sessionStart(long j, long j2, long j3) {
        SessionPtr sessionPtrCreate = create(j, j2, j3);
        ThreadLocal<SessionPtr> threadLocal = sessionLocal;
        SessionPtr sessionPtr = threadLocal.get();
        if (sessionPtr != null) {
            sessionPtr.push(sessionPtrCreate);
        }
        threadLocal.set(sessionPtrCreate);
        return sessionPtrCreate;
    }
}
