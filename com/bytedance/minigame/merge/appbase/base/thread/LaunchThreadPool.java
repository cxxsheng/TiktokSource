package com.bytedance.minigame.merge.appbase.base.thread;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;

/* loaded from: classes4.dex */
public class LaunchThreadPool implements Scheduler {

    public static class Holder {
        public static LaunchThreadPool sInstance = new LaunchThreadPool();
    }

    public LaunchThreadPool() {
    }

    public static LaunchThreadPool getInst() {
        return Holder.sInstance;
    }

    @Override // com.bytedance.minigame.merge.appbase.base.thread.Scheduler
    public void execute(Runnable runnable) {
        BdpPool.execute(BdpTask.TaskType.OWN, runnable);
    }
}
