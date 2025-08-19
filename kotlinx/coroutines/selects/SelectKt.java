package kotlinx.coroutines.selects;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS475S0000000_13;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes6.dex */
public final class SelectKt {
    public static final Function3<Object, Object, Object, Object> DUMMY_PROCESS_RESULT_FUNCTION = AFLambdaS475S0000000_13.get$arr$(10);
    public static final Symbol STATE_REG = new Symbol("STATE_REG");
    public static final Symbol STATE_COMPLETED = new Symbol("STATE_COMPLETED");
    public static final Symbol STATE_CANCELLED = new Symbol("STATE_CANCELLED");
    public static final Symbol NO_RESULT = new Symbol("NO_RESULT");
    public static final Symbol PARAM_CLAUSE_0 = new Symbol("PARAM_CLAUSE_0");

    public static final Symbol getPARAM_CLAUSE_0() {
        return PARAM_CLAUSE_0;
    }

    public static final TrySelectDetailedResult TrySelectDetailedResult(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return TrySelectDetailedResult.ALREADY_SELECTED;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected internal result: ");
                    sb.append(i);
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
                return TrySelectDetailedResult.CANCELLED;
            }
            return TrySelectDetailedResult.REREGISTER;
        }
        return TrySelectDetailedResult.SUCCESSFUL;
    }

    public static final boolean tryResume(CancellableContinuation<? super Unit> cancellableContinuation, Function1<? super Throwable, Unit> function1) {
        Object objTryResume = cancellableContinuation.tryResume(Unit.INSTANCE, null, function1);
        if (objTryResume == null) {
            return false;
        }
        cancellableContinuation.completeResume(objTryResume);
        return true;
    }
}
