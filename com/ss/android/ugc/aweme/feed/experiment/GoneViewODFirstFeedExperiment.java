package com.ss.android.ugc.aweme.feed.experiment;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("gone_view_on_demand_first_feed_enable")
/* loaded from: classes.dex */
public final class GoneViewODFirstFeedExperiment {
    public static boolean LIZ = true;

    @JvmStatic
    public static final void LIZ(final int i, final int i2) {
        boolean zAreEqual = Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
        if (LIZ && ((Boolean) GoneViewReportExperiment.LIZ.getValue()).booleanValue() && i > 0) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            final int i3 = zAreEqual ? 1 : 0;
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.feed.experiment.GoneViewODFirstFeedExperiment$reportMainInflateView$1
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
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                /* JADX WARN: Removed duplicated region for block: B:4:0x0003  */
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run(android.content.Context r12) {
                    /*
                        r11 = this;
                        if (r12 == 0) goto L3
                        goto L5
                    L3:
                        r3 = 0
                        goto L11
                    L5:
                        android.content.res.Resources r1 = r12.getResources()     // Catch: java.lang.Throwable -> L3b
                        if (r1 == 0) goto L3
                        int r0 = r1     // Catch: java.lang.Throwable -> L3b
                        java.lang.String r3 = r1.getResourceEntryName(r0)     // Catch: java.lang.Throwable -> L3b
                    L11:
                        java.lang.String r4 = "gone_view_main_inflate"
                        org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3b
                        r5.<init>()     // Catch: java.lang.Throwable -> L3b
                        int r2 = r2     // Catch: java.lang.Throwable -> L3b
                        int r1 = r3     // Catch: java.lang.Throwable -> L3b
                        java.lang.String r0 = "id"
                        r5.put(r0, r3)     // Catch: java.lang.Throwable -> L3b
                        java.lang.String r0 = "type"
                        r5.put(r0, r2)     // Catch: java.lang.Throwable -> L3b
                        java.lang.String r0 = "main"
                        r5.put(r0, r1)     // Catch: java.lang.Throwable -> L3b
                        java.lang.String r6 = "com.ss.android.ugc.aweme.feed.experiment.GoneViewODFirstFeedExperiment"
                        java.lang.String r7 = "com.ss.android.ugc.aweme.feed.experiment.GoneViewODFirstFeedExperiment$reportMainInflateView$1"
                        java.lang.String r8 = "run"
                        java.lang.String r9 = "(Landroid/content/Context;)V"
                        java.lang.String r10 = "0"
                        com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.appLogNewUtilsOnEventV3(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L3b
                        return
                    L3b:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Throwable"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.f.ex.GoneViewODFirstFeedExperiment$reportMainInflateView$1"
                        java.lang.String r0 = "ru"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.experiment.GoneViewODFirstFeedExperiment$reportMainInflateView$1.run(android.content.Context):void");
                }
            });
            transaction.commit();
        }
    }
}
