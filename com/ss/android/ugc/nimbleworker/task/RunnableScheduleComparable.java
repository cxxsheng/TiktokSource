package com.ss.android.ugc.nimbleworker.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;

/* loaded from: classes21.dex */
public class RunnableScheduleComparable extends RunnableScheduleWrapper implements Comparable {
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

    public RunnableScheduleComparable(String str, Runnable runnable, ScheduleType scheduleType, ResourceType resourceType, long j, Object obj) {
        super(str, runnable, scheduleType, resourceType, j, obj);
    }
}
