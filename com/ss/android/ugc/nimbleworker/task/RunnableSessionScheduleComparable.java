package com.ss.android.ugc.nimbleworker.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes21.dex */
public class RunnableSessionScheduleComparable extends RunnableSessionScheduleWrapper implements Comparable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Object origin = getOrigin();
        if (origin instanceof Comparable) {
            if (obj instanceof Wrapper) {
                return ((Comparable) origin).compareTo(((Wrapper) obj).getOrigin());
            }
            return ((Comparable) origin).compareTo(obj);
        }
        return 0;
    }

    public RunnableSessionScheduleComparable(String str, Runnable runnable, long j, long j2, long j3, long j4, int i) {
        super(str, runnable, j, j2, j3, j4, i);
    }
}
