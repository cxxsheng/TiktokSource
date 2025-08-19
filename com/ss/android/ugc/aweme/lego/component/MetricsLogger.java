package com.ss.android.ugc.aweme.lego.component;

/* loaded from: classes21.dex */
public interface MetricsLogger<T> {
    void end(T t2);

    void start(T t2);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void end$default(MetricsLogger metricsLogger, Object obj, int i, Object obj2) {
            if (obj2 == null) {
                if ((i & 1) != 0) {
                    obj = null;
                }
                metricsLogger.end(obj);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: end");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void start$default(MetricsLogger metricsLogger, Object obj, int i, Object obj2) {
            if (obj2 == null) {
                if ((i & 1) != 0) {
                    obj = null;
                }
                metricsLogger.start(obj);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }
    }
}
