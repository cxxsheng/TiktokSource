package com.google.common.util.concurrent;

import X.AbstractC2177491A3s;
import X.AbstractC2333461GFp;
import X.C0G4Q;
import X.C2177521A3v;
import X.C2333491GFs;
import X.C2333501GFt;
import X.RunnableC2333471GFq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.AbstractFuture;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes47.dex */
public abstract class AbstractFuture<V> extends C0G4Q<V> {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(AbstractFuture.class.getName());
    public static final AbstractC2177491A3s f;
    public static final Object g;
    public volatile Object a;
    public volatile C2333491GFs b;
    public volatile C2177521A3v c;

    public void LIZIZ() {
    }

    public void LJII() {
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.a instanceof C2333501GFt;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        boolean z;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        return (!(r0 instanceof RunnableC2333471GFq)) & z;
    }

    static {
        AbstractC2177491A3s abstractC2177491A3s;
        Throwable th = null;
        try {
            abstractC2177491A3s = new AbstractC2177491A3s() { // from class: X.1A3q
                public static final Unsafe LIZ;
                public static final long LIZIZ;
                public static final long LIZJ;
                public static final long LIZLLL;
                public static final long LJ;
                public static final long LJFF;

                static {
                    Unsafe unsafe;
                    try {
                        try {
                            unsafe = Unsafe.getUnsafe();
                        } catch (PrivilegedActionException e2) {
                            throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
                        }
                    } catch (SecurityException unused) {
                        unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: X.1A3o
                            @Override // java.security.PrivilegedExceptionAction
                            public final /* bridge */ /* synthetic */ Object run() {
                                return LIZ();
                            }

                            public static Unsafe LIZ() throws IllegalAccessException, SecurityException, IllegalArgumentException {
                                for (Field field : Unsafe.class.getDeclaredFields()) {
                                    field.setAccessible(true);
                                    Object obj = field.get(null);
                                    if (Unsafe.class.isInstance(obj)) {
                                        return (Unsafe) Unsafe.class.cast(obj);
                                    }
                                }
                                throw new NoSuchFieldError("the Unsafe");
                            }
                        });
                    }
                    try {
                        LIZJ = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("c"));
                        LIZIZ = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("b"));
                        LIZLLL = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("a"));
                        LJ = unsafe.objectFieldOffset(C2177521A3v.class.getDeclaredField("LIZ"));
                        LJFF = unsafe.objectFieldOffset(C2177521A3v.class.getDeclaredField("LIZIZ"));
                        LIZ = unsafe;
                    } catch (Exception e3) {
                        Throwables.throwIfUnchecked(e3);
                        throw new RuntimeException(e3);
                    }
                }

                @Override // X.AbstractC2177491A3s
                public final void LIZLLL(C2177521A3v c2177521A3v, C2177521A3v c2177521A3v2) {
                    LIZ.putObject(c2177521A3v, LJFF, c2177521A3v2);
                }

                @Override // X.AbstractC2177491A3s
                public final void LJ(C2177521A3v c2177521A3v, Thread thread) {
                    LIZ.putObject(c2177521A3v, LJ, thread);
                }

                @Override // X.AbstractC2177491A3s
                public final boolean LIZ(AbstractFuture<?> abstractFuture, C2333491GFs c2333491GFs, C2333491GFs c2333491GFs2) {
                    return C2177481A3r.LIZ(LIZ, abstractFuture, LIZIZ, c2333491GFs, c2333491GFs2);
                }

                @Override // X.AbstractC2177491A3s
                public final boolean LIZIZ(AbstractFuture<?> abstractFuture, Object obj, Object obj2) {
                    return C2177481A3r.LIZ(LIZ, abstractFuture, LIZLLL, obj, obj2);
                }

                @Override // X.AbstractC2177491A3s
                public final boolean LIZJ(AbstractFuture<?> abstractFuture, C2177521A3v c2177521A3v, C2177521A3v c2177521A3v2) {
                    return C2177481A3r.LIZ(LIZ, abstractFuture, LIZJ, c2177521A3v, c2177521A3v2);
                }
            };
            th = null;
        } catch (Throwable th2) {
            th = th2;
            try {
                final AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(C2177521A3v.class, Thread.class, "LIZ");
                final AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater2 = AtomicReferenceFieldUpdater.newUpdater(C2177521A3v.class, C2177521A3v.class, "LIZIZ");
                final AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater3 = AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, C2177521A3v.class, "c");
                final AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater4 = AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, C2333491GFs.class, "b");
                final AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater5 = AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "a");
                abstractC2177491A3s = new AbstractC2177491A3s(atomicReferenceFieldUpdaterNewUpdater, atomicReferenceFieldUpdaterNewUpdater2, atomicReferenceFieldUpdaterNewUpdater3, atomicReferenceFieldUpdaterNewUpdater4, atomicReferenceFieldUpdaterNewUpdater5) { // from class: X.1A3t
                    public final AtomicReferenceFieldUpdater<C2177521A3v, Thread> LIZ;
                    public final AtomicReferenceFieldUpdater<C2177521A3v, C2177521A3v> LIZIZ;
                    public final AtomicReferenceFieldUpdater<AbstractFuture, C2177521A3v> LIZJ;
                    public final AtomicReferenceFieldUpdater<AbstractFuture, C2333491GFs> LIZLLL;
                    public final AtomicReferenceFieldUpdater<AbstractFuture, Object> LJ;

                    @Override // X.AbstractC2177491A3s
                    public final void LIZLLL(C2177521A3v c2177521A3v, C2177521A3v c2177521A3v2) {
                        this.LIZIZ.lazySet(c2177521A3v, c2177521A3v2);
                    }

                    @Override // X.AbstractC2177491A3s
                    public final void LJ(C2177521A3v c2177521A3v, Thread thread) {
                        this.LIZ.lazySet(c2177521A3v, thread);
                    }

                    @Override // X.AbstractC2177491A3s
                    public final boolean LIZ(AbstractFuture<?> abstractFuture, C2333491GFs c2333491GFs, C2333491GFs c2333491GFs2) {
                        AtomicReferenceFieldUpdater<AbstractFuture, C2333491GFs> atomicReferenceFieldUpdater = this.LIZLLL;
                        while (!atomicReferenceFieldUpdater.compareAndSet(abstractFuture, c2333491GFs, c2333491GFs2)) {
                            if (atomicReferenceFieldUpdater.get(abstractFuture) != c2333491GFs) {
                                return false;
                            }
                        }
                        return true;
                    }

                    @Override // X.AbstractC2177491A3s
                    public final boolean LIZIZ(AbstractFuture<?> abstractFuture, Object obj, Object obj2) {
                        AtomicReferenceFieldUpdater<AbstractFuture, Object> atomicReferenceFieldUpdater = this.LJ;
                        while (!atomicReferenceFieldUpdater.compareAndSet(abstractFuture, obj, obj2)) {
                            if (atomicReferenceFieldUpdater.get(abstractFuture) != obj) {
                                return false;
                            }
                        }
                        return true;
                    }

                    @Override // X.AbstractC2177491A3s
                    public final boolean LIZJ(AbstractFuture<?> abstractFuture, C2177521A3v c2177521A3v, C2177521A3v c2177521A3v2) {
                        AtomicReferenceFieldUpdater<AbstractFuture, C2177521A3v> atomicReferenceFieldUpdater = this.LIZJ;
                        while (!atomicReferenceFieldUpdater.compareAndSet(abstractFuture, c2177521A3v, c2177521A3v2)) {
                            if (atomicReferenceFieldUpdater.get(abstractFuture) != c2177521A3v) {
                                return false;
                            }
                        }
                        return true;
                    }

                    {
                        this.LIZ = atomicReferenceFieldUpdaterNewUpdater;
                        this.LIZIZ = atomicReferenceFieldUpdaterNewUpdater2;
                        this.LIZJ = atomicReferenceFieldUpdaterNewUpdater3;
                        this.LIZLLL = atomicReferenceFieldUpdaterNewUpdater4;
                        this.LJ = atomicReferenceFieldUpdaterNewUpdater5;
                    }
                };
            } catch (Throwable th3) {
                th = th3;
                abstractC2177491A3s = new AbstractC2177491A3s() { // from class: X.1A3u
                    @Override // X.AbstractC2177491A3s
                    public final void LIZLLL(C2177521A3v c2177521A3v, C2177521A3v c2177521A3v2) {
                        c2177521A3v.LIZIZ = c2177521A3v2;
                    }

                    @Override // X.AbstractC2177491A3s
                    public final void LJ(C2177521A3v c2177521A3v, Thread thread) {
                        c2177521A3v.LIZ = thread;
                    }

                    @Override // X.AbstractC2177491A3s
                    public final boolean LIZ(AbstractFuture<?> abstractFuture, C2333491GFs c2333491GFs, C2333491GFs c2333491GFs2) {
                        synchronized (abstractFuture) {
                            if (abstractFuture.b == c2333491GFs) {
                                abstractFuture.b = c2333491GFs2;
                                return true;
                            }
                            return false;
                        }
                    }

                    @Override // X.AbstractC2177491A3s
                    public final boolean LIZIZ(AbstractFuture<?> abstractFuture, Object obj, Object obj2) {
                        synchronized (abstractFuture) {
                            if (abstractFuture.a == obj) {
                                abstractFuture.a = obj2;
                                return true;
                            }
                            return false;
                        }
                    }

                    @Override // X.AbstractC2177491A3s
                    public final boolean LIZJ(AbstractFuture<?> abstractFuture, C2177521A3v c2177521A3v, C2177521A3v c2177521A3v2) {
                        synchronized (abstractFuture) {
                            if (abstractFuture.c == c2177521A3v) {
                                abstractFuture.c = c2177521A3v2;
                                return true;
                            }
                            return false;
                        }
                    }
                };
            }
        }
        f = abstractC2177491A3s;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.log(level, "UnsafeAtomicHelper is broken!", th);
            logger.log(level, "SafeAtomicHelper is broken!", th);
        }
        g = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String LJIIIZ() {
        String strValueOf;
        Object obj = this.a;
        if (obj instanceof RunnableC2333471GFq) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setFuture=[");
            ListenableFuture<? extends V> listenableFuture = ((RunnableC2333471GFq) obj).b;
            if (listenableFuture == this) {
                strValueOf = "this future";
            } else {
                strValueOf = String.valueOf(listenableFuture);
            }
            sb.append(strValueOf);
            sb.append("]");
            return StringBuilderCache.release(sb);
        }
        if (this instanceof ScheduledFuture) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("remaining delay=[");
            sb2.append(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS));
            sb2.append(" ms]");
            return StringBuilderCache.release(sb2);
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public V get() throws InterruptedException {
        boolean z;
        Object obj;
        boolean z2;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & (!(obj2 instanceof RunnableC2333471GFq))) {
                return (V) LJFF(obj2);
            }
            C2177521A3v c2177521A3v = this.c;
            if (c2177521A3v != C2177521A3v.LIZJ) {
                C2177521A3v c2177521A3v2 = new C2177521A3v();
                do {
                    AbstractC2177491A3s abstractC2177491A3s = f;
                    abstractC2177491A3s.LIZLLL(c2177521A3v2, c2177521A3v);
                    if (!abstractC2177491A3s.LIZJ(this, c2177521A3v, c2177521A3v2)) {
                        c2177521A3v = this.c;
                    } else {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                                if (obj != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                LJIIJ(c2177521A3v2);
                                throw new InterruptedException();
                            }
                        } while (!(z2 & (!(obj instanceof RunnableC2333471GFq))));
                        return (V) LJFF(obj);
                    }
                } while (c2177521A3v != C2177521A3v.LIZJ);
            }
            return (V) LJFF(this.a);
        }
        throw new InterruptedException();
    }

    public final String toString() {
        String strRelease;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            LIZ(sb);
        } else {
            try {
                strRelease = LJIIIZ();
            } catch (RuntimeException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Exception thrown from implementation: ");
                sb2.append(e2.getClass());
                strRelease = StringBuilderCache.release(sb2);
            }
            if (!Strings.isNullOrEmpty(strRelease)) {
                sb.append("PENDING, info=[");
                sb.append(strRelease);
                sb.append("]");
            } else if (isDone()) {
                LIZ(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final class Failure {
        public static final Failure LIZIZ = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.common.util.concurrent.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });
        public final Throwable LIZ;

        public Failure(Throwable th) {
            Preconditions.checkNotNull(th);
            this.LIZ = th;
        }
    }

    public final void LJIIIIZZ(ListenableFuture listenableFuture) {
        boolean z;
        boolean z2 = true;
        if (listenableFuture != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & isCancelled()) {
            Object obj = this.a;
            if (!(obj instanceof C2333501GFt) || !((C2333501GFt) obj).LIZ) {
                z2 = false;
            }
            listenableFuture.cancel(z2);
        }
    }

    public boolean LJIIJJI(V v) {
        if (v == null) {
            v = (V) g;
        }
        if (f.LIZIZ(this, null, v)) {
            LIZJ(this);
            return true;
        }
        return false;
    }

    public boolean LJIIL(Throwable th) {
        Preconditions.checkNotNull(th);
        if (f.LIZIZ(this, null, new Failure(th))) {
            LIZJ(this);
            return true;
        }
        return false;
    }

    public static Object LJFF(Object obj) throws ExecutionException {
        if (!(obj instanceof C2333501GFt)) {
            if (!(obj instanceof Failure)) {
                if (obj == g) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((Failure) obj).LIZ);
        }
        Throwable th = ((C2333501GFt) obj).LIZIZ;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th);
        throw cancellationException;
    }

    public final void LJIIJ(C2177521A3v c2177521A3v) {
        c2177521A3v.LIZ = null;
        while (true) {
            C2177521A3v c2177521A3v2 = this.c;
            if (c2177521A3v2 == C2177521A3v.LIZJ) {
                return;
            }
            C2177521A3v c2177521A3v3 = null;
            while (c2177521A3v2 != null) {
                C2177521A3v c2177521A3v4 = c2177521A3v2.LIZIZ;
                if (c2177521A3v2.LIZ != null) {
                    c2177521A3v3 = c2177521A3v2;
                } else if (c2177521A3v3 != null) {
                    c2177521A3v3.LIZIZ = c2177521A3v4;
                    if (c2177521A3v3.LIZ == null) {
                        break;
                    }
                } else if (!f.LIZJ(this, c2177521A3v2, c2177521A3v4)) {
                    break;
                }
                c2177521A3v2 = c2177521A3v4;
            }
            return;
        }
    }

    public static void LIZJ(AbstractFuture<?> abstractFuture) {
        C2333491GFs c2333491GFs;
        C2333491GFs c2333491GFs2;
        C2333491GFs c2333491GFs3 = null;
        while (true) {
            C2177521A3v c2177521A3v = abstractFuture.c;
            if (f.LIZJ(abstractFuture, c2177521A3v, C2177521A3v.LIZJ)) {
                while (c2177521A3v != null) {
                    Thread thread = c2177521A3v.LIZ;
                    if (thread != null) {
                        c2177521A3v.LIZ = null;
                        LockSupport.unpark(ThreadMethodProxy.getAttachThread(thread));
                    }
                    c2177521A3v = c2177521A3v.LIZIZ;
                }
                abstractFuture.LIZIZ();
                do {
                    c2333491GFs = abstractFuture.b;
                } while (!f.LIZ(abstractFuture, c2333491GFs, C2333491GFs.LIZLLL));
                while (true) {
                    c2333491GFs2 = c2333491GFs3;
                    c2333491GFs3 = c2333491GFs;
                    if (c2333491GFs == null) {
                        break;
                    }
                    c2333491GFs = c2333491GFs.LIZJ;
                    c2333491GFs3.LIZJ = c2333491GFs2;
                }
                while (c2333491GFs2 != null) {
                    c2333491GFs3 = c2333491GFs2.LIZJ;
                    Runnable runnable = c2333491GFs2.LIZ;
                    if (runnable instanceof RunnableC2333471GFq) {
                        RunnableC2333471GFq runnableC2333471GFq = (RunnableC2333471GFq) runnable;
                        abstractFuture = runnableC2333471GFq.a;
                        if (abstractFuture.a == runnableC2333471GFq) {
                            if (f.LIZIZ(abstractFuture, runnableC2333471GFq, LJI(runnableC2333471GFq.b))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        LJ(c2333491GFs2.LIZIZ, runnable);
                    }
                    c2333491GFs2 = c2333491GFs3;
                }
                return;
            }
        }
    }

    public static Object LJI(ListenableFuture<?> listenableFuture) {
        if (listenableFuture instanceof AbstractC2333461GFp) {
            Object obj = ((AbstractFuture) listenableFuture).a;
            if (obj instanceof C2333501GFt) {
                C2333501GFt c2333501GFt = (C2333501GFt) obj;
                if (c2333501GFt.LIZ) {
                    if (c2333501GFt.LIZIZ != null) {
                        return new C2333501GFt(c2333501GFt.LIZIZ, false);
                    }
                    return C2333501GFt.LIZLLL;
                }
                return obj;
            }
            return obj;
        }
        try {
            Object objLIZIZ = Futures.LIZIZ(listenableFuture);
            if (objLIZIZ == null) {
                return g;
            }
            return objLIZIZ;
        } catch (CancellationException e2) {
            return new C2333501GFt(e2, false);
        } catch (ExecutionException e3) {
            return new Failure(e3.getCause());
        } catch (Throwable th) {
            return new Failure(th);
        }
    }

    public final void LIZ(StringBuilder sb) {
        String strValueOf;
        try {
            Object objLIZIZ = Futures.LIZIZ(this);
            sb.append("SUCCESS, result=[");
            if (objLIZIZ != this) {
                strValueOf = String.valueOf(objLIZIZ);
            } else {
                strValueOf = "this future";
            }
            sb.append(strValueOf);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    public boolean LJIILIIL(ListenableFuture<? extends V> listenableFuture) {
        Failure failure;
        Preconditions.checkNotNull(listenableFuture);
        Object obj = this.a;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!f.LIZIZ(this, null, LJI(listenableFuture))) {
                    return false;
                }
                LIZJ(this);
                return true;
            }
            RunnableC2333471GFq runnableC2333471GFq = new RunnableC2333471GFq(this, listenableFuture);
            if (f.LIZIZ(this, null, runnableC2333471GFq)) {
                try {
                    listenableFuture.LIZLLL(MoreExecutors.directExecutor(), runnableC2333471GFq);
                    return true;
                } catch (Throwable th) {
                    try {
                        failure = new Failure(th);
                    } catch (Throwable unused) {
                        failure = Failure.LIZIZ;
                    }
                    f.LIZIZ(this, runnableC2333471GFq, failure);
                    return true;
                }
            }
            obj = this.a;
        }
        if (obj instanceof C2333501GFt) {
            listenableFuture.cancel(((C2333501GFt) obj).LIZ);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x005d, code lost:
    
        return true;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean cancel(boolean r7) {
        /*
            r6 = this;
            java.lang.Object r4 = r6.a
            r5 = 1
            if (r4 != 0) goto L58
            r1 = 1
        L6:
            boolean r0 = r4 instanceof X.RunnableC2333471GFq
            r1 = r1 | r0
            if (r1 == 0) goto L5e
            boolean r0 = com.google.common.util.concurrent.AbstractFuture.d
            if (r0 == 0) goto L50
            X.1GFt r3 = new X.1GFt
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Future.cancel() was called."
            r1.<init>(r0)
            r3.<init>(r1, r7)
        L1b:
            r2 = r6
            r1 = 0
        L1d:
            X.1A3s r0 = com.google.common.util.concurrent.AbstractFuture.f
            boolean r0 = r0.LIZIZ(r2, r4, r3)
            if (r0 == 0) goto L49
            if (r7 == 0) goto L2a
            r2.LJII()
        L2a:
            LIZJ(r2)
            boolean r0 = r4 instanceof X.RunnableC2333471GFq
            if (r0 == 0) goto L5d
            X.1GFq r4 = (X.RunnableC2333471GFq) r4
            com.google.common.util.concurrent.ListenableFuture<? extends V> r2 = r4.b
            boolean r0 = r2 instanceof X.AbstractC2333461GFp
            if (r0 == 0) goto L5a
            com.google.common.util.concurrent.AbstractFuture r2 = (com.google.common.util.concurrent.AbstractFuture) r2
            java.lang.Object r4 = r2.a
            if (r4 != 0) goto L47
            r1 = 1
        L40:
            boolean r0 = r4 instanceof X.RunnableC2333471GFq
            r1 = r1 | r0
            if (r1 == 0) goto L5d
            r1 = 1
            goto L1d
        L47:
            r1 = 0
            goto L40
        L49:
            java.lang.Object r4 = r2.a
            boolean r0 = r4 instanceof X.RunnableC2333471GFq
            if (r0 != 0) goto L1d
            return r1
        L50:
            if (r7 == 0) goto L55
            X.1GFt r3 = X.C2333501GFt.LIZJ
            goto L1b
        L55:
            X.1GFt r3 = X.C2333501GFt.LIZLLL
            goto L1b
        L58:
            r1 = 0
            goto L6
        L5a:
            r2.cancel(r7)
        L5d:
            return r5
        L5e:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.AbstractFuture.cancel(boolean):boolean");
    }

    public static void LJ(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            Logger logger = e;
            Level level = Level.SEVERE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RuntimeException while executing runnable ");
            sb.append(runnable);
            sb.append(" with executor ");
            sb.append(executor);
            logger.log(level, StringBuilderCache.release(sb), (Throwable) e2);
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void LIZLLL(Executor executor, Runnable runnable) {
        Preconditions.checkNotNull(runnable, "Runnable was null.");
        Preconditions.checkNotNull(executor, "Executor was null.");
        C2333491GFs c2333491GFs = this.b;
        if (c2333491GFs != C2333491GFs.LIZLLL) {
            C2333491GFs c2333491GFs2 = new C2333491GFs(executor, runnable);
            do {
                c2333491GFs2.LIZJ = c2333491GFs;
                if (f.LIZ(this, c2333491GFs, c2333491GFs2)) {
                    return;
                } else {
                    c2333491GFs = this.b;
                }
            } while (c2333491GFs != C2333491GFs.LIZLLL);
        }
        LJ(executor, runnable);
    }

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long jNanoTime;
        boolean z2;
        boolean z3;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.a;
            if (obj != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & (!(obj instanceof RunnableC2333471GFq))) {
                return (V) LJFF(obj);
            }
            if (nanos > 0) {
                jNanoTime = System.nanoTime() + nanos;
            } else {
                jNanoTime = 0;
            }
            if (nanos >= 1000) {
                C2177521A3v c2177521A3v = this.c;
                if (c2177521A3v != C2177521A3v.LIZJ) {
                    C2177521A3v c2177521A3v2 = new C2177521A3v();
                    do {
                        AbstractC2177491A3s abstractC2177491A3s = f;
                        abstractC2177491A3s.LIZLLL(c2177521A3v2, c2177521A3v);
                        if (!abstractC2177491A3s.LIZJ(this, c2177521A3v, c2177521A3v2)) {
                            c2177521A3v = this.c;
                        } else {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!(z3 & (!(obj2 instanceof RunnableC2333471GFq)))) {
                                        nanos = jNanoTime - System.nanoTime();
                                    } else {
                                        return (V) LJFF(obj2);
                                    }
                                } else {
                                    LJIIJ(c2177521A3v2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            LJIIJ(c2177521A3v2);
                        }
                    } while (c2177521A3v != C2177521A3v.LIZJ);
                }
                return (V) LJFF(this.a);
            }
            while (nanos > 0) {
                Object obj3 = this.a;
                if (obj3 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 & (!(obj3 instanceof RunnableC2333471GFq))) {
                    return (V) LJFF(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            if (isDone()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Waited ");
                sb.append(j);
                sb.append(" ");
                sb.append(Ascii.toLowerCase(timeUnit.toString()));
                sb.append(" but future completed as timeout expired");
                throw new TimeoutException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Waited ");
            sb2.append(j);
            sb2.append(" ");
            sb2.append(Ascii.toLowerCase(timeUnit.toString()));
            sb2.append(" for ");
            sb2.append(string);
            throw new TimeoutException(StringBuilderCache.release(sb2));
        }
        throw new InterruptedException();
    }
}
