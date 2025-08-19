package com.ss.android.ugc.aweme.lego;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.condition.AppBackgroundCondition;
import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.aweme.lego.condition.MainIdleCondition;
import com.ss.android.ugc.aweme.lego.processor.ServiceProcessor;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public interface LegoService extends LegoComponent {
    Worker.Result doWork();

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    Condition getCondition();

    @Override // com.ss.android.ugc.nimbleworker.Task
    ResourceType getResourceType();

    @Override // com.ss.android.ugc.nimbleworker.Task
    ScheduleType getScheduleType();

    void init(Context context);

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    void run(Context context);

    WorkType type();

    /* renamed from: com.ss.android.ugc.aweme.lego.LegoService$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType;

        static {
            int[] iArr = new int[WorkType.values().length];
            $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType = iArr;
            try {
                iArr[WorkType.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.LegoService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.LegoService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.SPARSE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.leg1.LegoService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.BOOT_FINISH.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.leg1.LegoService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.IDLE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.leg1.LegoService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[WorkType.APP_BACKGROUND.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.leg1.LegoService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.lego.LegoService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$run(LegoService legoService, Context context) {
        }

        public static Worker.Result $default$doWork(LegoService legoService) {
            ServiceProcessor.INSTANCE.initService(legoService.key());
            return Worker.Result.success();
        }

        public static ResourceType $default$getResourceType(LegoService legoService) {
            if (legoService.type() == WorkType.MAIN) {
                return ResourceType.MAIN;
            }
            return ResourceType.MIXED;
        }

        public static Condition $default$getCondition(LegoService legoService) {
            int i = AnonymousClass1.$SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[legoService.type().ordinal()];
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                        return null;
                    }
                    return AppBackgroundCondition.INSTANCE;
                }
                return MainIdleCondition.INSTANCE;
            }
            return BootFinishCondition.INSTANCE;
        }

        public static ScheduleType $default$getScheduleType(LegoService legoService) {
            switch (AnonymousClass1.$SwitchMap$com$ss$android$ugc$aweme$lego$WorkType[legoService.type().ordinal()]) {
                case 1:
                case 2:
                    return ScheduleType.IMMEDIATELY;
                case 3:
                case 4:
                    return ScheduleType.NORMAL_DEFAULT;
                case 5:
                case 6:
                    return ScheduleType.NORMAL_LOW;
                default:
                    return ScheduleType.NORMAL_DEFAULT;
            }
        }
    }
}
