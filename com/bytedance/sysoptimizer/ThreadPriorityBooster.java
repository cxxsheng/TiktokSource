package com.bytedance.sysoptimizer;

import android.os.Process;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes49.dex */
public class ThreadPriorityBooster {
    public volatile int mBoostToPriority;
    public final ThreadLocal<PriorityState> mThreadState = new ThreadLocal<PriorityState>() { // from class: com.bytedance.sysoptimizer.ThreadPriorityBooster.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public PriorityState initialValue() {
            return new PriorityState();
        }
    };

    public static class PriorityState {
        public int prevPriority;
        public int regionCounter;
        public int tid;

        public PriorityState() {
            this.tid = Process.myTid();
            this.prevPriority = UserPublishActiveness.INVALID_VALUE;
        }
    }

    public void reset() throws SecurityException, IllegalArgumentException {
        int i;
        PriorityState priorityState = this.mThreadState.get();
        int i2 = priorityState.regionCounter - 1;
        priorityState.regionCounter = i2;
        if (i2 == 0 && (i = priorityState.prevPriority) != Integer.MAX_VALUE) {
            Process.setThreadPriority(priorityState.tid, i);
            priorityState.prevPriority = UserPublishActiveness.INVALID_VALUE;
        }
    }

    public void boost() throws SecurityException, IllegalArgumentException {
        int threadPriority;
        PriorityState priorityState = this.mThreadState.get();
        if (priorityState.regionCounter == 0 && (threadPriority = Process.getThreadPriority(priorityState.tid)) > this.mBoostToPriority) {
            Process.setThreadPriority(priorityState.tid, this.mBoostToPriority);
            priorityState.prevPriority = threadPriority;
        }
        priorityState.regionCounter++;
    }

    public ThreadPriorityBooster(int i) {
        this.mBoostToPriority = i;
    }

    public void setBoostToPriority(int i) throws SecurityException, IllegalArgumentException {
        this.mBoostToPriority = i;
        PriorityState priorityState = this.mThreadState.get();
        if (priorityState.regionCounter != 0 && Process.getThreadPriority(priorityState.tid) != i) {
            Process.setThreadPriority(priorityState.tid, i);
        }
    }
}
