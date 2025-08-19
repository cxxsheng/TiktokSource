package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* loaded from: classes20.dex */
public final class MoreExecutors {
    public static Executor directExecutor() {
        return DirectExecutor.INSTANCE;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DirectExecutor implements Executor {
        public static final /* synthetic */ DirectExecutor[] $VALUES;
        public static final DirectExecutor INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "MoreExecutors.directExecutor()";
        }

        static {
            DirectExecutor directExecutor = new DirectExecutor();
            INSTANCE = directExecutor;
            $VALUES = new DirectExecutor[]{directExecutor};
        }

        public static DirectExecutor[] values() {
            return (DirectExecutor[]) $VALUES.clone();
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }

        public static DirectExecutor valueOf(String str) {
            return (DirectExecutor) Enum.valueOf(DirectExecutor.class, str);
        }
    }
}
