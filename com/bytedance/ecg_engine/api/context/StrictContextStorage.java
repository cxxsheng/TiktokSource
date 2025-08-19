package com.bytedance.ecg_engine.api.context;

import X.C11U4;
import X.C1A42;
import X.C1A44;
import X.C1A49;
import X.C1G62;
import com.bytedance.ecg_engine.api.context.StrictContextStorage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/* loaded from: classes41.dex */
public final class StrictContextStorage implements C1A44, AutoCloseable {
    public static final Logger c = Logger.getLogger(StrictContextStorage.class.getName());
    public final C1A44 a;
    public final C1A42 b = new C1A42(new ConcurrentHashMap());

    @Override // X.C1A44
    public final C1G62 root() {
        return C11U4.LIZIZ;
    }

    @Override // X.C1A44
    public final C1G62 current() {
        return this.a.current();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        C1A42 c1a42 = this.b;
        while (true) {
            Reference<? extends C1A49> referencePoll = c1a42.poll();
            if (referencePoll == null) {
                break;
            } else {
                c1a42.a.remove(referencePoll);
            }
        }
        C1A42 c1a422 = this.b;
        List list = (List) c1a422.c.values().stream().filter(new Predicate() { // from class: X.1A43
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return !((StrictContextStorage.CallerStackTrace) obj).closed;
            }
        }).collect(Collectors.toList());
        c1a422.c.clear();
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                c.log(Level.SEVERE, "Multiple scopes leaked - first will be thrown as an error.");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    c.log(Level.SEVERE, "Scope leaked", (Throwable) LIZ((CallerStackTrace) it.next()));
                }
            }
            throw LIZ((CallerStackTrace) list.get(0));
        }
    }

    public StrictContextStorage(C1A44 c1a44) {
        this.a = c1a44;
    }

    public static class CallerStackTrace extends Throwable {
        public volatile boolean closed;
        public final C1G62 context;
        public final long threadId;
        public final String threadName;

        /* JADX WARN: Illegal instructions before constructor call */
        public CallerStackTrace(C1G62 c1g62) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Thread [");
            sb.append(ThreadMethodProxy.currentThread().getName());
            sb.append("] opened scope for ");
            sb.append(c1g62);
            sb.append(" here:");
            super(StringBuilderCache.release(sb));
            this.threadName = ThreadMethodProxy.currentThread().getName();
            this.threadId = ThreadMethodProxy.currentThread().getId();
            this.context = c1g62;
        }
    }

    public static AssertionError LIZ(CallerStackTrace callerStackTrace) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Thread [");
        sb.append(callerStackTrace.threadName);
        sb.append("] opened a scope of ");
        sb.append(callerStackTrace.context);
        sb.append(" here:");
        AssertionError assertionError = new AssertionError(StringBuilderCache.release(sb));
        assertionError.setStackTrace(callerStackTrace.getStackTrace());
        return assertionError;
    }
}
