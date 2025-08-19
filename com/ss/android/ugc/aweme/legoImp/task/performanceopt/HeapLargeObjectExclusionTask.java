package com.ss.android.ugc.aweme.legoImp.task.performanceopt;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes.dex */
public class HeapLargeObjectExclusionTask implements LegoTask {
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
        return WorkType.BACKGROUND;
    }

    public static void LIZ(Keva keva) {
        keva.storeBoolean("exclude_los_ab", ABManager.getInstance().getBooleanValue(true, "exclude_los_ab", 31744, false));
        keva.storeInt("large_object_threshold_ab", ABManager.getInstance().getIntValue(true, "large_object_threshold_ab", 31744, -1));
        keva.storeBoolean("exclude_los_gc_block_ab", ABManager.getInstance().getBooleanValue(true, "exclude_los_gc_block_ab", 31744, false));
        keva.storeBoolean("exclude_los_new_free_ab", ABManager.getInstance().getBooleanValue(true, "exclude_los_new_free_ab", 31744, false));
        keva.storeBoolean("exclude_los_shadow_hook_ab", ABManager.getInstance().getBooleanValue(true, "exclude_los_shadow_hook_ab", 31744, false));
        keva.storeBoolean("large_object_threshold_ab_15", ABManager.getInstance().getBooleanValue(true, "large_object_threshold_ab_15", 31744, false));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:37|21|24|(1:26)(4:27|(0)|35|36)|39|29|(1:32)|35|36) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.le.ta.per7.hea8", "ru", "java/lang/UnsatisfiedLinkError", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(android.content.Context r10) {
        /*
            r9 = this;
            java.lang.String r0 = "ab_repo_cold_boot"
            com.bytedance.keva.Keva r2 = com.bytedance.keva.Keva.getRepo(r0)
            java.lang.String r0 = "exclude_los_gc_block_ab"
            r1 = 0
            boolean r0 = r2.getBoolean(r0, r1)
            r8 = 1
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/UnsatisfiedLinkError"
            java.lang.String r5 = "ru"
            java.lang.String r4 = "c.s.a.u.aw.le.ta.per7.hea8"
            if (r0 == 0) goto L21
            com.bytedance.common.jato.memory.los.HeapLargeObjectExclusion.needGcBlock(r8)     // Catch: java.lang.UnsatisfiedLinkError -> L1d
            goto L21
        L1d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L21:
            java.lang.String r0 = "exclude_los_new_free_ab"
            boolean r0 = r2.getBoolean(r0, r1)
            if (r0 == 0) goto L31
            com.bytedance.common.jato.memory.los.HeapLargeObjectExclusion.nativeUseNewFree()     // Catch: java.lang.UnsatisfiedLinkError -> L2d
            goto L31
        L2d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L31:
            java.lang.String r0 = "exclude_los_shadow_hook_ab"
            boolean r0 = r2.getBoolean(r0, r1)
            if (r0 == 0) goto L41
            com.bytedance.common.jato.memory.los.HeapLargeObjectExclusion.nativeShadowHookWhenVtableFail()     // Catch: java.lang.UnsatisfiedLinkError -> L3d
            goto L41
        L3d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L41:
            boolean r0 = X.C01EV.LIZIZ()
            if (r0 != 0) goto L4f
            java.lang.String r0 = "exclude_los_ab"
            boolean r0 = r2.getBoolean(r0, r1)
            if (r0 == 0) goto L85
        L4f:
            com.bytedance.common.jato.memory.los.HeapLargeObjectExclusion.nativeExcludeLOS()     // Catch: java.lang.UnsatisfiedLinkError -> L53
            goto L57
        L53:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L57:
            java.lang.String r0 = "large_object_threshold_ab_15"
            boolean r3 = r2.getBoolean(r0, r1)
            boolean r0 = X.C01EV.LIZIZ()
            if (r0 == 0) goto L65
            r2 = 1
            goto L6e
        L65:
            java.lang.String r1 = "large_object_threshold_ab"
            r0 = -1
            int r2 = r2.getInt(r1, r0)
            if (r2 < 0) goto L7e
        L6e:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.UnsatisfiedLinkError -> L7a
            r0 = 34
            if (r1 <= r0) goto L76
            if (r3 == 0) goto L7e
        L76:
            com.bytedance.common.jato.memory.los.HeapLargeObjectExclusion.nativeSetLargeObjectThreshold(r2)     // Catch: java.lang.UnsatisfiedLinkError -> L7a
            goto L7e
        L7a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L7e:
            com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.LargeObjectThresholdAction r0 = com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.LargeObjectThresholdAction.LIZ
            com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.LargeObjectThresholdAction.LIZIZ = r8
            com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.LargeObjectThresholdAction.LIZ()
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.performanceopt.HeapLargeObjectExclusionTask.run(android.content.Context):void");
    }
}
