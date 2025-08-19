package kotlinx.coroutines.flow.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.ScopeCoroutine;

/* loaded from: classes54.dex */
public final class SafeCollector_commonKt {
    public static final Job transitiveCoroutineParent(Job job, Job job2) {
        while (job != null) {
            if (job == job2) {
                return job;
            }
            if (!(job instanceof ScopeCoroutine)) {
                return job;
            }
            job = job.getParent();
        }
        return null;
    }

    public static final void checkContext(SafeCollector<?> safeCollector, CoroutineContext coroutineContext) {
        if (((Number) coroutineContext.fold(0, new ALambdaS945S0100000_8(safeCollector, (SafeCollector<?>) 88))).intValue() == safeCollector.collectContextSize) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Flow invariant is violated:\n\t\tFlow was collected in ");
        sb.append(safeCollector.collectContext);
        sb.append(",\n\t\tbut emission happened in ");
        sb.append(coroutineContext);
        sb.append(".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
