package com.ss.android.ugc.aweme.lego;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.common.BootStateMachine;
import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.aweme.lego.condition.DelayIdleCondition;
import com.ss.android.ugc.aweme.lego.processor.RequestProcessor;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public interface LegoRequest extends LegoComponent {
    Worker.Result doWork();

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    Condition getCondition();

    @Override // com.ss.android.ugc.nimbleworker.Task
    int getPriority();

    @Override // com.ss.android.ugc.nimbleworker.Task
    ResourceType getResourceType();

    @Override // com.ss.android.ugc.nimbleworker.Task
    ScheduleType getScheduleType();

    void request(Context context, boolean z);

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    void run(Context context);

    RequestType type();

    /* renamed from: com.ss.android.ugc.aweme.lego.LegoRequest$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$ugc$aweme$lego$RequestType;

        static {
            int[] iArr = new int[RequestType.values().length];
            $SwitchMap$com$ss$android$ugc$aweme$lego$RequestType = iArr;
            try {
                iArr[RequestType.P0.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.LegoRequest$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$RequestType[RequestType.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.LegoRequest$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$RequestType[RequestType.SPARSE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.leg1.LegoRequest$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$RequestType[RequestType.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.leg1.LegoRequest$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.lego.LegoRequest$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$run(LegoRequest legoRequest, Context context) {
        }

        public static Worker.Result $default$doWork(LegoRequest legoRequest) {
            RequestProcessor.INSTANCE.runRequest(legoRequest, BootStateMachine.INSTANCE.isColdBoot());
            return Worker.Result.success();
        }

        public static int $default$getPriority(LegoRequest legoRequest) {
            if (legoRequest.type() == RequestType.IDLE) {
                return 1;
            }
            return 0;
        }

        public static Condition $default$getCondition(LegoRequest legoRequest) {
            int i = AnonymousClass1.$SwitchMap$com$ss$android$ugc$aweme$lego$RequestType[legoRequest.type().ordinal()];
            if (i != 3) {
                if (i != 4) {
                    return null;
                }
                return DelayIdleCondition.INSTANCE;
            }
            return BootFinishCondition.INSTANCE;
        }

        public static ScheduleType $default$getScheduleType(LegoRequest legoRequest) {
            int i = AnonymousClass1.$SwitchMap$com$ss$android$ugc$aweme$lego$RequestType[legoRequest.type().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return ScheduleType.REMOTE_IO_LACK_DEFAULT;
                }
                return ScheduleType.NORMAL_HIGH;
            }
            return ScheduleType.IMMEDIATELY;
        }
    }
}
