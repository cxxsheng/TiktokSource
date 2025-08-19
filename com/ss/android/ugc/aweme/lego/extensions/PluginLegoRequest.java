package com.ss.android.ugc.aweme.lego.extensions;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.common.BootStateMachine;
import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.aweme.lego.condition.DelayIdleCondition;
import com.ss.android.ugc.aweme.lego.processor.RequestProcessor;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public abstract class PluginLegoRequest implements LegoRequest {
    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public Worker getWorker() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent
    public void run(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public int targetProcess() {
        return 233832311;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public ResourceType getResourceType() {
        return ResourceType.REMOTE_IO;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Worker
    public Worker.Result doWork() {
        RequestProcessor.INSTANCE.runRequest(this, BootStateMachine.INSTANCE.isColdBoot());
        return Worker.Result.success();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public int getPriority() {
        if (type() == RequestType.IDLE) {
            return 1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public Condition getCondition() {
        int i = AnonymousClass1.$SwitchMap$com$ss$android$ugc$aweme$lego$RequestType[type().ordinal()];
        if (i != 3) {
            if (i != 4) {
                return null;
            }
            return DelayIdleCondition.INSTANCE;
        }
        return BootFinishCondition.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public ScheduleType getScheduleType() {
        int i = AnonymousClass1.$SwitchMap$com$ss$android$ugc$aweme$lego$RequestType[type().ordinal()];
        if (i != 1) {
            if (i != 2) {
                return ScheduleType.REMOTE_IO_LACK_DEFAULT;
            }
            return ScheduleType.NORMAL_HIGH;
        }
        return ScheduleType.IMMEDIATELY;
    }

    /* renamed from: com.ss.android.ugc.aweme.lego.extensions.PluginLegoRequest$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$ugc$aweme$lego$RequestType;

        static {
            int[] iArr = new int[RequestType.values().length];
            $SwitchMap$com$ss$android$ugc$aweme$lego$RequestType = iArr;
            try {
                iArr[RequestType.P0.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ext5.PluginLegoRequest$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$RequestType[RequestType.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.ext5.PluginLegoRequest$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$RequestType[RequestType.SPARSE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.leg1.ext5.PluginLegoRequest$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$lego$RequestType[RequestType.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.leg1.ext5.PluginLegoRequest$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }
}
