package com.bytedance.minigame.merge.appbase.base.thread;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;

/* loaded from: classes43.dex */
public class ThreadPools {
    public static final SchedulerCreator justCreator = new JustSchedulerCreator();
    public static final SchedulerCreator uiCreator = new UISchedulerCreator();
    public static final SchedulerCreator defaultCreator = new DefaultCreator();
    public static final SchedulerCreator longIOCreator = new LongIOCreator();
    public static final SchedulerCreator backgroundCreator = new BackGroundCreator();
    public static final SchedulerCreator singleCreator = new SingleCreator();
    public static final SchedulerCreator timerCreator = new TimerCreator();

    public static final class BackGroundHolder {
        public static final Scheduler DEFAULT = new BackGroundScheduler();
    }

    public static final class DefaultHolder {
        public static final Scheduler DEFAULT = new DefaultScheduler();
    }

    public static final class JustHolder {
        public static final Scheduler DEFAULT = new JustScheduler();
    }

    /* loaded from: classes30.dex */
    public static final class LongIOHolder {
        public static final Scheduler DEFAULT = new LongIOScheduler();
    }

    public static final class SingleHolder {
        public static final Scheduler DEFAULT = new SingleScheduler();
    }

    public static final class TimerHolder {
        public static final Scheduler DEFAULT = new TimerScheduler();
    }

    public static final class UIHolder {
        public static final Scheduler DEFAULT = new UIScheduler();
    }

    public static class BackGroundCreator implements SchedulerCreator {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.SchedulerCreator
        public Scheduler create() {
            return BackGroundHolder.DEFAULT;
        }
    }

    public static class DefaultCreator implements SchedulerCreator {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.SchedulerCreator
        public Scheduler create() {
            return DefaultHolder.DEFAULT;
        }
    }

    public static class JustSchedulerCreator implements SchedulerCreator {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.SchedulerCreator
        public Scheduler create() {
            return JustHolder.DEFAULT;
        }
    }

    /* loaded from: classes30.dex */
    public static class LongIOCreator implements SchedulerCreator {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.SchedulerCreator
        public Scheduler create() {
            return LongIOHolder.DEFAULT;
        }
    }

    public static class SingleCreator implements SchedulerCreator {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.SchedulerCreator
        public Scheduler create() {
            return SingleHolder.DEFAULT;
        }
    }

    public static class TimerCreator implements SchedulerCreator {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.SchedulerCreator
        public Scheduler create() {
            return TimerHolder.DEFAULT;
        }
    }

    public static class UISchedulerCreator implements SchedulerCreator {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.SchedulerCreator
        public Scheduler create() {
            return UIHolder.DEFAULT;
        }
    }

    public static class JustScheduler implements Scheduler {
        public JustScheduler() {
        }

        @Override // com.bytedance.minigame.merge.appbase.base.thread.Scheduler
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    public static Scheduler backGround() {
        return backgroundCreator.create();
    }

    public static Scheduler defaults() {
        return defaultCreator.create();
    }

    public static Scheduler just() {
        return justCreator.create();
    }

    public static Scheduler longIO() {
        return longIOCreator.create();
    }

    public static Scheduler single() {
        return singleCreator.create();
    }

    public static Scheduler timer() {
        return timerCreator.create();
    }

    public static Scheduler ui() {
        return uiCreator.create();
    }

    public static class BackGroundScheduler implements Scheduler {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.Scheduler
        public void execute(Runnable runnable) {
            BdpPool.execute(runnable);
        }
    }

    public static class DefaultScheduler implements Scheduler {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.Scheduler
        public void execute(Runnable runnable) {
            BdpPool.execute(runnable);
        }
    }

    public static class SingleScheduler implements Scheduler {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.Scheduler
        public void execute(Runnable runnable) {
            BdpPool.postLogic(runnable);
        }
    }

    public static class TimerScheduler implements Scheduler {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.Scheduler
        public void execute(Runnable runnable) {
            BdpPool.execute(runnable);
        }
    }

    public static class UIScheduler implements Scheduler {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.Scheduler
        public void execute(Runnable runnable) {
            BdpPool.runOnMain(runnable);
        }
    }

    /* loaded from: classes30.dex */
    public static class LongIOScheduler implements Scheduler {
        @Override // com.bytedance.minigame.merge.appbase.base.thread.Scheduler
        public void execute(Runnable runnable) {
            BdpPool.execute(BdpTask.TaskType.IO, runnable);
        }
    }
}
