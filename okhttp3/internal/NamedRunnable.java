package okhttp3.internal;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes41.dex */
public abstract class NamedRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public final String name;

    public abstract void execute();

    @Override // java.lang.Runnable
    public final void run() {
        String name = ThreadMethodProxy.currentThread().getName();
        ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), this.name);
        try {
            execute();
        } finally {
            ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), name);
        }
    }

    public NamedRunnable(String str, Object... objArr) {
        this.name = Util.format(str, objArr);
    }
}
