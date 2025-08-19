package com.bytedance.ecg_engine.api.context;

import X.C11U4;
import X.C1A44;
import X.C1A49;
import X.C1G62;
import com.bytedance.ecg_engine.api.context.ThreadLocalContextStorage;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes41.dex */
public final class ThreadLocalContextStorage implements C1A44 {
    public static final /* synthetic */ ThreadLocalContextStorage[] $VALUES;
    public static final ThreadLocalContextStorage INSTANCE;
    public static final ThreadLocal<C1G62> THREAD_LOCAL_STORAGE;
    public static final Logger logger;

    @Override // X.C1A44
    public C1G62 root() {
        return C11U4.LIZIZ;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NoopScope implements C1A49 {
        public static final /* synthetic */ NoopScope[] $VALUES;
        public static final NoopScope INSTANCE;

        @Override // java.lang.AutoCloseable
        public void close() {
        }

        static {
            NoopScope noopScope = new NoopScope();
            INSTANCE = noopScope;
            $VALUES = new NoopScope[]{noopScope};
        }

        public static NoopScope[] values() {
            return (NoopScope[]) $VALUES.clone();
        }

        public static NoopScope valueOf(String str) {
            return (NoopScope) Enum.valueOf(NoopScope.class, str);
        }
    }

    public static ThreadLocalContextStorage[] values() {
        return (ThreadLocalContextStorage[]) $VALUES.clone();
    }

    @Override // X.C1A44
    public C1G62 current() {
        return THREAD_LOCAL_STORAGE.get();
    }

    static {
        ThreadLocalContextStorage threadLocalContextStorage = new ThreadLocalContextStorage();
        INSTANCE = threadLocalContextStorage;
        $VALUES = new ThreadLocalContextStorage[]{threadLocalContextStorage};
        logger = Logger.getLogger(ThreadLocalContextStorage.class.getName());
        THREAD_LOCAL_STORAGE = new ThreadLocal<>();
    }

    public static ThreadLocalContextStorage valueOf(String str) {
        return (ThreadLocalContextStorage) Enum.valueOf(ThreadLocalContextStorage.class, str);
    }

    public C1A49 attach(final C1G62 c1g62) {
        if (c1g62 == null) {
            return NoopScope.INSTANCE;
        }
        final C1G62 c1g62Current = current();
        if (c1g62 == c1g62Current) {
            return NoopScope.INSTANCE;
        }
        THREAD_LOCAL_STORAGE.set(c1g62);
        return new C1A49(c1g62Current, c1g62) { // from class: X.1A48
            public final C1G62 a;
            public final C1G62 b;
            public boolean c;

            @Override // java.lang.AutoCloseable
            public final void close() {
                if (!this.c && this.d.current() == this.b) {
                    this.c = true;
                    ThreadLocalContextStorage.THREAD_LOCAL_STORAGE.set(this.a);
                } else {
                    ThreadLocalContextStorage.logger.log(Level.FINE, " Trying to close scope which does not represent current context. Ignoring the call.");
                }
            }

            {
                this.a = c1g62Current;
                this.b = c1g62;
            }
        };
    }
}
