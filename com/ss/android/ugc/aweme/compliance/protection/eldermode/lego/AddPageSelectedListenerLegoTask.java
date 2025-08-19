package com.ss.android.ugc.aweme.compliance.protection.eldermode.lego;

import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C11EJ;
import X.InterfaceC1690550tz8;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.FeedSlideTriggerOptAb;
import com.ss.android.ugc.aweme.feed.trigger.FeedSlideTrigger;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoService;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.ALambdaS869S0100000_38;

/* loaded from: classes21.dex */
public final class AddPageSelectedListenerLegoTask implements LegoService {
    @Override // com.ss.android.ugc.aweme.lego.LegoService, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoService.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoService.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return Task.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoService.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoService.CC.$default$getScheduleType(this);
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

    @Override // com.ss.android.ugc.aweme.lego.LegoService, com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ void run(Context context) {
        LegoService.CC.$default$run(this, context);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService
    public final void init(Context context) {
        CommonFeedServiceImpl.LJJJ().LJIL(new InterfaceC1690550tz8() { // from class: com.ss.android.ugc.aweme.compliance.protection.eldermode.lego.AddPageSelectedListenerLegoTask.init.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1690550tz8
            public final void LIZ(int i) {
                if (((Number) FeedSlideTriggerOptAb.LIZ.getValue()).intValue() == 2) {
                    if (i == 0) {
                        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
                        PopViewManager.LIZ.getClass();
                        PopViewManager.LIZIZ().LJFF.execute(C11EJ.a);
                        return;
                    }
                    return;
                }
                if (i == 0) {
                    return;
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if ((currentActivity instanceof IMainActivity) && (currentActivity instanceof LifecycleOwner) && !currentActivity.isFinishing()) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("position", i);
                    C112J c112jLIZ = C112K.LIZ(C112J.LIZJ, currentActivity, (LifecycleOwner) currentActivity);
                    LifecycleOwner lifecycleOwner = c112jLIZ.LIZIZ;
                    FeedSlideTrigger feedSlideTrigger = FeedSlideTrigger.LIZ;
                    feedSlideTrigger.getClass();
                    PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(feedSlideTrigger)}, new ALambdaS869S0100000_38(bundle, 158));
                    PopViewManager.LJIIJJI(c112jLIZ, feedSlideTrigger);
                }
            }
        });
    }
}
