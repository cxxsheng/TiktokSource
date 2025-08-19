package com.ss.android.ugc.aweme.familiar.performance.lego;

import X.C986103ma;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTPortraitExp;
import com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes17.dex */
public final class FamiliarFragmentPreloadLogoTask implements LegoTask {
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
    public final String key() {
        return "FamiliarFragmentPreloadLogoTask";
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

    public final void LIZ(String str) {
        C986103ma.LIZ("FamiliarFragmentPreloadLogoTask", str);
    }

    public final void LIZJ(boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "familiar_preload");
        eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_preload_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarFragmentPreloadLogoTask", "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarFragmentPreloadLogoTask", "mobPreload", "(Z)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (FTPortraitExp.LIZ() && FTPortraitBuildManager.LJI()) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FamiliarFragmentPreloadLogoTask_run");
        transmitHandler.post(new Runnable() { // from class: X.19dt
            public CallbackRunnable _d_p;

            /* JADX WARN: Code restructure failed: missing block: B:41:0x0110, code lost:
            
                if (r9 == null) goto L49;
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x0112, code lost:
            
                r3 = (java.lang.Integer) com.bytedance.common.utility.reflect.Reflect.on(r8).field("mContainerId", new java.lang.Class[0]).get();
             */
            /* JADX WARN: Code restructure failed: missing block: B:43:0x0124, code lost:
            
                if (r3 == null) goto L49;
             */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x012a, code lost:
            
                if (r3.intValue() == 0) goto L49;
             */
            /* JADX WARN: Code restructure failed: missing block: B:46:0x012c, code lost:
            
                r2 = new com.ss.android.ugc.aweme.familiar.multitab.ui.FamiliarFragment();
                com.bytedance.common.utility.reflect.Reflect.on(r9).set("fragment", r2);
                r1 = r7.beginTransaction();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "beginTransaction(...)");
                r1.add(r3.intValue(), r2, r4);
                r1.detach(r2);
                r1.commitAllowingStateLoss();
                r6.LIZ("完成预加载 FamiliarFragment");
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 401
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21628219dt.run():void");
            }
        });
    }
}
