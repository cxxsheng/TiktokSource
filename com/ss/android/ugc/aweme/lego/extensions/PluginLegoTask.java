package com.ss.android.ugc.aweme.lego.extensions;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.AppBackgroundCondition;
import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.aweme.lego.condition.MainIdleCondition;
import com.ss.android.ugc.aweme.lego.processor.TaskProcessor;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public abstract class PluginLegoTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public int getPriority() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public Worker getWorker() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public boolean serialExecute() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public int targetProcess() {
        return 233832311;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public Worker.Result doWork() {
        TaskProcessor.INSTANCE.runTask(this);
        return Worker.Result.success();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public int getState() {
        Condition condition = getCondition();
        if (condition != null) {
            return condition.getState();
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public Condition getCondition() {
        int i = AnonymousClass1.$SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[type().ordinal()];
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    return null;
                }
                return BootFinishCondition.INSTANCE;
            }
            return AppBackgroundCondition.INSTANCE;
        }
        return MainIdleCondition.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public ResourceType getResourceType() {
        if (type() == WorkType.MAIN) {
            return ResourceType.MAIN;
        }
        if (serialExecute()) {
            return ResourceType.LOCAL_IO;
        }
        return ResourceType.MIXED;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public ScheduleType getScheduleType() {
        int i = AnonymousClass1.$SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[type().ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                return ScheduleType.NORMAL_DEFAULT;
            }
            return ScheduleType.NORMAL_LOW;
        }
        return ScheduleType.IMMEDIATELY;
    }

    /* renamed from: com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType;

        static {
            int[] iArr = new int[WorkType.values().length];
            $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType = iArr;
            try {
                iArr[WorkType.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ext5.PluginLegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.ext5.PluginLegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.leg1.ext5.PluginLegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.APP_BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.leg1.ext5.PluginLegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.BOOT_FINISH.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.leg1.ext5.PluginLegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.SPARSE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.leg1.ext5.PluginLegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }
}
