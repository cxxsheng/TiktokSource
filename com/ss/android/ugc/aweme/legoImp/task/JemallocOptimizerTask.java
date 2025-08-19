package com.ss.android.ugc.aweme.legoImp.task;

import X.C1289240jXr;
import X.C1289540jYL;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.sysoptimizer.JemallocAllocatorOptimizer;
import com.bytedance.sysoptimizer.JemallocSettingResult;
import com.bytedance.sysoptimizer.NativeAllocatorOptimizer;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes21.dex */
public class JemallocOptimizerTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    /* loaded from: classes.dex */
    public static abstract class BootFinishTask implements LegoTask {
        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Condition getCondition() {
            return LegoTask.CC.$default$getCondition(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ int getPriority() {
            return LegoTask.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ResourceType getResourceType() {
            return LegoTask.CC.$default$getResourceType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ScheduleType getScheduleType() {
            return LegoTask.CC.$default$getScheduleType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ int getState() {
            return LegoTask.CC.$default$getState(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Worker getWorker() {
            LegoComponent.CC.$default$getWorker(this);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ String key() {
            return getClass().getSimpleName();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ ProcessType process() {
            return ProcessType.MAIN;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ boolean serialExecute() {
            return LegoTask.CC.$default$serialExecute(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final int targetProcess() {
            return 1;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            return WorkType.BOOT_FINISH;
        }

        public BootFinishTask() {
        }

        public /* synthetic */ BootFinishTask(int i) {
            this();
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    public static void LIZ(BootFinishTask bootFinishTask) {
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) bootFinishTask);
        transaction.commit();
    }

    public static void LIZJ(JemallocSettingResult jemallocSettingResult) {
        C1289540jYL c1289540jYL = new C1289540jYL();
        c1289540jYL.LIZIZ("option", jemallocSettingResult.optionName);
        c1289540jYL.LIZIZ("origin_value", jemallocSettingResult.rawValue);
        c1289540jYL.LIZIZ("setting_value", jemallocSettingResult.settingValue);
        c1289540jYL.LIZIZ("result", String.valueOf(jemallocSettingResult.exitCode));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("android_jemalloc_setting_result", c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask", "com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask", "uploadSettingResultToApplog", "(Lcom/bytedance/sysoptimizer/JemallocSettingResult;)V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        final C1289240jXr c1289240jXr;
        if (!Keva.getRepo("jemalloc_repo").getBoolean("have_is_jemalloc_cache", false)) {
            LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask.7
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    NativeAllocatorOptimizer.isJemallocAllocator(context2);
                    Keva.getRepo("jemalloc_repo").storeBoolean("have_is_jemalloc_cache", true);
                }
            });
            return;
        }
        if (NativeAllocatorOptimizer.isJemallocAllocator(context) && (c1289240jXr = (C1289240jXr) ABManager.getInstance().getValueSafely(true, "jemalloc_all_scenes_settings", 31744, C1289240jXr.class, null)) != null) {
            ArrayList arrayList = new ArrayList();
            if (c1289240jXr.LIZ) {
                arrayList.add(JemallocAllocatorOptimizer.doJemallocThreadTcacheEnabled(context, true));
            }
            int i = c1289240jXr.LJ;
            if (i != Integer.MIN_VALUE) {
                if (c1289240jXr.LJFF) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask.1
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            JemallocOptimizerTask.LIZJ(JemallocAllocatorOptimizer.doJemallocArenaDecayTime(context2, c1289240jXr.LJ));
                        }
                    });
                } else {
                    arrayList.add(JemallocAllocatorOptimizer.doJemallocArenaDecayTime(context, i));
                }
            }
            if (!"null".equals(c1289240jXr.LJI)) {
                arrayList.add(JemallocAllocatorOptimizer.doJemallocArenaDss(context, c1289240jXr.LJI));
            }
            int i2 = c1289240jXr.LJII;
            if (i2 != Integer.MIN_VALUE) {
                arrayList.add(JemallocAllocatorOptimizer.doJemallocArenaLgDirtyMult(context, i2));
            }
            int i3 = c1289240jXr.LJIIIIZZ;
            if (i3 != Integer.MIN_VALUE) {
                if (c1289240jXr.LJFF) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask.2
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            JemallocOptimizerTask.LIZJ(JemallocAllocatorOptimizer.doJemallocArenaDirtyDecayMs(context2, c1289240jXr.LJIIIIZZ));
                        }
                    });
                } else {
                    arrayList.add(JemallocAllocatorOptimizer.doJemallocArenaDirtyDecayMs(context, i3));
                }
            }
            int i4 = c1289240jXr.LJIIIZ;
            if (i4 != Integer.MIN_VALUE) {
                if (c1289240jXr.LJFF) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask.3
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            JemallocOptimizerTask.LIZJ(JemallocAllocatorOptimizer.doJemallocArenaMuzzyDecayMs(context2, c1289240jXr.LJIIIZ));
                        }
                    });
                } else {
                    arrayList.add(JemallocAllocatorOptimizer.doJemallocArenaMuzzyDecayMs(context, i4));
                }
            }
            int i5 = c1289240jXr.LJIIJ;
            if (i5 != Integer.MIN_VALUE) {
                arrayList.add(JemallocAllocatorOptimizer.doJemallocArenaRetainGrowLimit(context, i5));
            }
            int i6 = c1289240jXr.LJIIJJI;
            if (i6 != Integer.MIN_VALUE) {
                arrayList.add(JemallocAllocatorOptimizer.doJemallocArenasLgDirtyMult(context, i6));
            }
            int i7 = c1289240jXr.LIZIZ;
            if (i7 != Integer.MIN_VALUE) {
                if (c1289240jXr.LJFF) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask.4
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            JemallocOptimizerTask.LIZJ(JemallocAllocatorOptimizer.doJemallocArenasDecayTime(context2, c1289240jXr.LIZIZ));
                        }
                    });
                } else {
                    arrayList.add(JemallocAllocatorOptimizer.doJemallocArenasDecayTime(context, i7));
                }
            }
            int i8 = c1289240jXr.LIZJ;
            if (i8 != Integer.MIN_VALUE) {
                if (c1289240jXr.LJFF) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask.5
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            JemallocOptimizerTask.LIZJ(JemallocAllocatorOptimizer.doJemallocArenasDirtyDecayMs(context2, c1289240jXr.LIZJ));
                        }
                    });
                } else {
                    arrayList.add(JemallocAllocatorOptimizer.doJemallocArenasDirtyDecayMs(context, i8));
                }
            }
            int i9 = c1289240jXr.LIZLLL;
            if (i9 != Integer.MIN_VALUE) {
                if (c1289240jXr.LJFF) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask.6
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            JemallocOptimizerTask.LIZJ(JemallocAllocatorOptimizer.doJemallocArenasMuzzyDecayMs(context2, c1289240jXr.LIZLLL));
                        }
                    });
                } else {
                    arrayList.add(JemallocAllocatorOptimizer.doJemallocArenasMuzzyDecayMs(context, i9));
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                JemallocSettingResult jemallocSettingResult = (JemallocSettingResult) it.next();
                C1289540jYL c1289540jYL = new C1289540jYL();
                c1289540jYL.LIZIZ("option", jemallocSettingResult.optionName);
                c1289540jYL.LIZIZ("setting_value", jemallocSettingResult.settingValue);
                c1289540jYL.LIZIZ("origin_value", jemallocSettingResult.rawValue);
                c1289540jYL.LIZIZ("result", String.valueOf(jemallocSettingResult.exitCode));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("android_jemalloc_setting_result", c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask", "com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask", "trySettingJemallocOptions", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/legoImp/task/JemallocOptimizerTask$JemallocOptions;)V", ProfileManager.VERSION);
            }
        }
    }
}
