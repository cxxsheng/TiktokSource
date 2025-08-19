package com.ss.android.ugc.bytex.async.stack.delegate;

import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IDelegate;

/* loaded from: classes21.dex */
public final class ThreadPoolComparableRunnable implements Comparable<Object>, Runnable, IDelegate<Runnable> {
    public final Comparable<Object> originComparable;
    public final Runnable runnable;

    @Override // java.lang.Runnable
    public void run() {
        this.runnable.run();
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IDelegate
    public Runnable origin() {
        Runnable runnable = this.runnable;
        if (runnable instanceof IDelegate) {
            Object objOrigin = ((IDelegate) runnable).origin();
            if (!(objOrigin instanceof Runnable)) {
                objOrigin = null;
            }
            Runnable runnable2 = (Runnable) objOrigin;
            if (runnable2 == null) {
                return this.runnable;
            }
            return runnable2;
        }
        return runnable;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof ThreadPoolComparableRunnable) {
            return this.originComparable.compareTo(((ThreadPoolComparableRunnable) obj).originComparable);
        }
        return this.originComparable.compareTo(obj);
    }

    public ThreadPoolComparableRunnable(Comparable<Object> comparable, Runnable runnable) {
        this.originComparable = comparable;
        this.runnable = runnable;
    }
}
