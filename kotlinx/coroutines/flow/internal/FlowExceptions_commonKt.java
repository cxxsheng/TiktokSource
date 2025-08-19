package kotlinx.coroutines.flow.internal;

/* loaded from: classes6.dex */
public final class FlowExceptions_commonKt {
    public static final void checkOwnership(AbortFlowException abortFlowException, Object obj) {
        if (abortFlowException.owner == obj) {
        } else {
            throw abortFlowException;
        }
    }
}
