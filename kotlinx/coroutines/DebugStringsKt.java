package kotlinx.coroutines;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;

/* loaded from: classes6.dex */
public final class DebugStringsKt {
    public static final String getClassSimpleName(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String getHexAddress(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String toDebugString(Continuation<?> continuation) {
        Object objCreateFailure;
        if (continuation instanceof DispatchedContinuation) {
            return continuation.toString();
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(continuation);
            sb.append('@');
            sb.append(getHexAddress(continuation));
            objCreateFailure = StringBuilderCache.release(sb);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(continuation.getClass().getName());
            sb2.append('@');
            sb2.append(getHexAddress(continuation));
            objCreateFailure = StringBuilderCache.release(sb2);
        }
        return (String) objCreateFailure;
    }
}
