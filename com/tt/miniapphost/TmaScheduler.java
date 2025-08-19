package com.tt.miniapphost;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.thread.Scheduler;

/* loaded from: classes48.dex */
public class TmaScheduler implements Scheduler {

    public static class Holder {
        public static TmaScheduler sInstance = new TmaScheduler();
    }

    public static TmaScheduler getInst() {
        return Holder.sInstance;
    }

    public TmaScheduler() {
    }

    @Override // com.bytedance.bdp.appbase.base.thread.Scheduler
    public void execute(Runnable runnable) {
        BdpPool.execute(BdpTask.TaskType.IO, runnable);
    }
}
