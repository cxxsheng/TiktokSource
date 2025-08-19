package com.ss.android.ugc.nimbleworker.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;

/* loaded from: classes21.dex */
public class RunnableTrickTaskWrapper extends RunnableTrickRunnableWrapper {
    public CallbackRunnable _d_p;

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrickRunnableWrapper, com.ss.android.ugc.nimbleworker.task.Delegate
    public String getDelegatedName() {
        return null;
    }

    public RunnableTrickTaskWrapper(RunnableTrickTask runnableTrickTask) {
        super(runnableTrickTask._$Trick$Key(), runnableTrickTask);
    }

    public static CacheWrapper get(RunnableTrickTask runnableTrickTask) {
        return new RunnableTrickTaskWrapper(runnableTrickTask);
    }
}
