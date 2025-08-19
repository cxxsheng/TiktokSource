package com.ss.android.ugc.nimbleworker.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes21.dex */
public class RunnableTrickTaskImpl implements RunnableTrickTask {
    public CallbackRunnable _d_p;
    public final String key;
    public Runnable runnable;

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrick
    public String _$Trick$Key() {
        return this.key;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Runnable runnable = this.runnable;
            if (runnable != null) {
                runnable.run();
            }
        } finally {
            this.runnable = null;
        }
    }

    public RunnableTrickTaskImpl(String str, Runnable runnable) {
        this.key = str;
        this.runnable = runnable;
    }
}
