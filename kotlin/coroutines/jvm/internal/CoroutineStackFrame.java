package kotlin.coroutines.jvm.internal;

/* loaded from: classes6.dex */
public interface CoroutineStackFrame {
    CoroutineStackFrame getCallerFrame();

    StackTraceElement getStackTraceElement();
}
