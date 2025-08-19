package com.ttnet.org.chromium.base.task;

import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ttnet.org.chromium.base.TraceEvent;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes48.dex */
public class ChainedTasks {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public volatile boolean mCanceled;
    public boolean mFinalized;
    public final LinkedList<Pair<TaskTraits, Runnable>> mTasks = new LinkedList<>();
    public final Runnable mRunAndPost = new Runnable() { // from class: com.ttnet.org.chromium.base.task.ChainedTasks.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            if (ChainedTasks.this.mCanceled) {
                return;
            }
            Pair<TaskTraits, Runnable> pairPop = ChainedTasks.this.mTasks.pop();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChainedTask.run: ");
            sb.append(pairPop.second.getClass().getName());
            TraceEvent traceEventScoped = TraceEvent.scoped(StringBuilderCache.release(sb));
            try {
                ((Runnable) pairPop.second).run();
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
                if (!ChainedTasks.this.mTasks.isEmpty()) {
                    PostTask.postTask((TaskTraits) ChainedTasks.this.mTasks.peek().first, this);
                }
            } catch (Throwable th) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        }
    };

    public void cancel() {
        synchronized (this.mTasks) {
            this.mFinalized = true;
            this.mCanceled = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0() {
        Iterator<Pair<TaskTraits, Runnable>> it = this.mTasks.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next().second).run();
            if (this.mCanceled) {
                return;
            }
        }
    }

    public void start(boolean z) {
        synchronized (this.mTasks) {
            this.mFinalized = true;
        }
        if (this.mTasks.isEmpty()) {
            return;
        }
        if (z) {
            PostTask.runOrPostTask((TaskTraits) this.mTasks.peek().first, new Runnable() { // from class: X.1HCu
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$start$0();
                }
            });
        } else {
            PostTask.postTask((TaskTraits) this.mTasks.peek().first, this.mRunAndPost);
        }
    }

    public void add(TaskTraits taskTraits, Runnable runnable) {
        synchronized (this.mTasks) {
            this.mTasks.add(new Pair<>(taskTraits, runnable));
        }
    }
}
