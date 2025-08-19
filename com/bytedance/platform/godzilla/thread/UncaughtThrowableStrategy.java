package com.bytedance.platform.godzilla.thread;

/* loaded from: classes3.dex */
public interface UncaughtThrowableStrategy {
    public static final UncaughtThrowableStrategy DEFAULT;
    public static final UncaughtThrowableStrategy IGNORE = new UncaughtThrowableStrategy() { // from class: com.bytedance.platform.godzilla.thread.UncaughtThrowableStrategy.1
        @Override // com.bytedance.platform.godzilla.thread.UncaughtThrowableStrategy
        public void handle(Throwable th) {
        }
    };
    public static final UncaughtThrowableStrategy LOG;
    public static final UncaughtThrowableStrategy THROW;

    void handle(Throwable th);

    static {
        UncaughtThrowableStrategy uncaughtThrowableStrategy = new UncaughtThrowableStrategy() { // from class: com.bytedance.platform.godzilla.thread.UncaughtThrowableStrategy.2
            @Override // com.bytedance.platform.godzilla.thread.UncaughtThrowableStrategy
            public void handle(Throwable th) {
            }
        };
        LOG = uncaughtThrowableStrategy;
        THROW = new UncaughtThrowableStrategy() { // from class: com.bytedance.platform.godzilla.thread.UncaughtThrowableStrategy.3
            @Override // com.bytedance.platform.godzilla.thread.UncaughtThrowableStrategy
            public void handle(Throwable th) {
                if (th == null) {
                } else {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        };
        DEFAULT = uncaughtThrowableStrategy;
    }
}
