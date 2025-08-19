package com.ss.android.ugc.aweme.lego;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.condition.AppBackgroundCondition;
import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.aweme.lego.condition.MainIdleCondition;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import com.ss.android.ugc.aweme.lego.processor.TaskProcessor;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public interface LegoTask extends LegoComponent {
    Worker.Result doWork();

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    Condition getCondition();

    @Override // com.ss.android.ugc.nimbleworker.Task
    int getPriority();

    @Override // com.ss.android.ugc.nimbleworker.Task
    ResourceType getResourceType();

    @Override // com.ss.android.ugc.nimbleworker.Task
    ScheduleType getScheduleType();

    int getState();

    ProcessType process();

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    void run(Context context);

    boolean serialExecute();

    WorkType type();

    /* renamed from: com.ss.android.ugc.aweme.lego.LegoTask$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType;

        static {
            int[] iArr = new int[WorkType.values().length];
            $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType = iArr;
            try {
                iArr[WorkType.BOOT_FINISH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.LegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.APP_BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.LegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.leg1.LegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.MAIN.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.leg1.LegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.BACKGROUND.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.leg1.LegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.SPARSE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.leg1.LegoTask$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.lego.LegoTask$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int $default$getPriority(LegoTask legoTask) {
            return 0;
        }

        public static boolean $default$serialExecute(LegoTask legoTask) {
            return false;
        }

        public static Worker.Result $default$doWork(LegoTask legoTask) {
            TaskProcessor.INSTANCE.runTask(legoTask);
            return Worker.Result.success();
        }

        public static int $default$getState(LegoTask legoTask) {
            Condition condition = legoTask.getCondition();
            if (condition != null) {
                return condition.getState();
            }
            return 1;
        }

        public static Condition $default$getCondition(LegoTask legoTask) {
            int i = AnonymousClass1.$SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[legoTask.type().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return MainIdleCondition.INSTANCE;
                }
                return AppBackgroundCondition.INSTANCE;
            }
            return BootFinishCondition.INSTANCE;
        }

        public static ScheduleType $default$getScheduleType(LegoTask legoTask) {
            switch (AnonymousClass1.$SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[legoTask.type().ordinal()]) {
                case 1:
                case 6:
                    return ScheduleType.NORMAL_DEFAULT;
                case 2:
                case 3:
                    return ScheduleType.NORMAL_LOW;
                case 4:
                case 5:
                    return ScheduleType.IMMEDIATELY;
                default:
                    return ScheduleType.NORMAL_DEFAULT;
            }
        }

        public static ResourceType $default$getResourceType(LegoTask legoTask) {
            WorkType workTypeType = legoTask.type();
            if (workTypeType == WorkType.MAIN) {
                return ResourceType.MAIN;
            }
            if (legoTask.serialExecute()) {
                return ResourceType.LOCAL_IO;
            }
            int i = AnonymousClass1.$SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[workTypeType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && TaskScheduleExperiment.INSTANCE.getIdleResourceNormal()) {
                        return ResourceType.THREAD_NORMAL;
                    }
                } else if (TaskScheduleExperiment.INSTANCE.getAppBackgroundResourceNormal()) {
                    return ResourceType.THREAD_NORMAL;
                }
            } else if (TaskScheduleExperiment.INSTANCE.getBootFinishResourceNormal()) {
                return ResourceType.THREAD_NORMAL;
            }
            return ResourceType.MIXED;
        }
    }
}
