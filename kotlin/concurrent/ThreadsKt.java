package kotlin.concurrent;

import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ThreadsKt {
    public static final <T> T getOrSet(ThreadLocal<T> threadLocal, Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(threadLocal, "<this>");
        Intrinsics.checkNotNullParameter(function0, "default");
        T t2 = threadLocal.get();
        if (t2 == null) {
            T tInvoke = function0.invoke();
            threadLocal.set(tInvoke);
            return tInvoke;
        }
        return t2;
    }

    public static final Thread thread(boolean z, boolean z2, ClassLoader classLoader, String str, int i, final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TransmitThread transmitThread = new TransmitThread() { // from class: kotlin.concurrent.ThreadsKt$thread$thread$1
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    kotlin_concurrent_ThreadsKt$thread$thread$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public void kotlin_concurrent_ThreadsKt$thread$thread$1_fork_by_async_run() {
                block.invoke();
            }
        };
        if (z2) {
            transmitThread.setDaemon(true);
        }
        if (i > 0) {
            ThreadMethodProxy.setPriority(transmitThread, i);
        }
        if (str != null) {
            ThreadMethodProxy.setName(transmitThread, str);
        }
        if (classLoader != null) {
            transmitThread.setContextClassLoader(classLoader);
        }
        if (z) {
            ThreadMethodProxy.start(transmitThread);
        }
        return transmitThread;
    }

    public static /* synthetic */ Thread thread$default(boolean z, boolean z2, ClassLoader classLoader, String str, int i, Function0 function0, int i2, Object obj) {
        int i3 = i;
        ClassLoader classLoader2 = classLoader;
        boolean z3 = z2;
        boolean z4 = z;
        if ((i2 & 1) != 0) {
            z4 = true;
        }
        if ((i2 & 2) != 0) {
            z3 = false;
        }
        String str2 = null;
        if ((i2 & 4) != 0) {
            classLoader2 = null;
        }
        if ((i2 & 8) == 0) {
            str2 = str;
        }
        if ((i2 & 16) != 0) {
            i3 = -1;
        }
        return thread(z4, z3, classLoader2, str2, i3, function0);
    }
}
