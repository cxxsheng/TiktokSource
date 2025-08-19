package kotlinx.coroutines.internal;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes6.dex */
public final class LimitedDispatcherKt {
    public static final void checkParallelism(int i) {
        if (i >= 1) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected positive parallelism level, but got ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
