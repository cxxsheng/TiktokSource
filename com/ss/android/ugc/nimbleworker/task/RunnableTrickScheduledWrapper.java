package com.ss.android.ugc.nimbleworker.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;

/* loaded from: classes21.dex */
public class RunnableTrickScheduledWrapper extends RunnableTrickRunnableWrapper {
    public CallbackRunnable _d_p;
    public final String delegateName;
    public final Object origin;
    public final long startNanoTime;

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper, com.ss.android.ugc.nimbleworker.core.DelayTime
    public long getStartNanoTime() {
        return this.startNanoTime;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrickRunnableWrapper, com.ss.android.ugc.nimbleworker.task.Wrapper
    public Object getOrigin() {
        Object obj = this.origin;
        if (obj instanceof Wrapper) {
            return ((Wrapper) obj).getOrigin();
        }
        return obj;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrickRunnableWrapper
    public int hashCode() {
        return getOrigin().hashCode();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrickRunnableWrapper, com.ss.android.ugc.nimbleworker.task.Delegate
    public String getDelegatedName() {
        String str = this.delegateName;
        if (str != null) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.origin.getClass().getName());
        sb.append("@");
        sb.append(this.origin.hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrickRunnableWrapper
    public boolean equals(Object obj) {
        if (obj instanceof Wrapper) {
            if (getOrigin() == ((Wrapper) obj).getOrigin()) {
                return true;
            }
            return false;
        }
        if (getOrigin() == obj) {
            return true;
        }
        return false;
    }

    public RunnableTrickScheduledWrapper(String str, String str2, Runnable runnable, long j, Object obj) {
        super(str, runnable);
        this.delegateName = str2;
        this.startNanoTime = j;
        this.origin = obj;
    }

    public static CacheWrapper get(String str, String str2, Runnable runnable, long j, Object obj) {
        if (obj instanceof Comparable) {
            return new RunnableTrickScheduledComparable(str, str2, runnable, j, obj);
        }
        return new RunnableTrickScheduledWrapper(str, str2, runnable, j, obj);
    }
}
