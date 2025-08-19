package com.ss.android.ugc.aweme.ruler_adapter_impl;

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
public final class WriteSettingsToLocalTask implements LegoTask {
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
        return WorkType.BACKGROUND;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(android.content.Context r9) {
        /*
            r8 = this;
            java.lang.Class<com.ss.android.ugc.aweme.ruler_adapter_impl.WriteSettingsToLocalTask> r0 = com.ss.android.ugc.aweme.ruler_adapter_impl.WriteSettingsToLocalTask.class
            kotlin.reflect.KClass r7 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            monitor-enter(r7)
            com.google.gson.JsonObject r5 = X.C714802jv.LIZ()     // Catch: java.lang.Throwable -> Lb5
            r6 = 0
            if (r5 == 0) goto Lf
            goto L11
        Lf:
            r2 = r6
            goto L1e
        L11:
            java.lang.String r0 = "signature"
            com.google.gson.JsonElement r0 = r5.get(r0)     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto Lf
            java.lang.String r2 = r0.getAsString()     // Catch: java.lang.Throwable -> L4e
        L1e:
            com.google.gson.JsonObject r1 = com.ss.android.ugc.aweme.ruler_adapter_impl.SettingsAndLocalStrategyProvider.LIZJ     // Catch: java.lang.Throwable -> L4e
            if (r1 == 0) goto L34
            java.lang.String r0 = "signature"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L34
            java.lang.String r1 = r0.getAsString()     // Catch: java.lang.Throwable -> L4e
        L2f:
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L4e
            goto L36
        L34:
            r1 = r6
            goto L2f
        L36:
            if (r0 == 0) goto L3a
            monitor-exit(r7)
            return
        L3a:
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L4e
            if (r0 != 0) goto L48
            boolean r0 = android.text.TextUtils.equals(r2, r1)     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L48
            monitor-exit(r7)
            return
        L48:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4e
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4e
            goto L62
        L4e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.rul.wri1"
            java.lang.String r2 = "ru"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lb5
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> Lb5
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb5
        L62:
            android.os.SystemClock.currentThreadTimeMillis()     // Catch: java.lang.Throwable -> Lb5
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb5
            if (r5 == 0) goto L95
            X.C717902kQ.LIZ(r5)     // Catch: java.lang.Throwable -> L99
            com.ss.android.ugc.aweme.ruler_adapter_impl.WriteSettingsToLocalTask$run$1$2$1$1 r0 = new com.ss.android.ugc.aweme.ruler_adapter_impl.WriteSettingsToLocalTask$run$1$2$1$1     // Catch: java.lang.Throwable -> L99
            r0.<init>()     // Catch: java.lang.Throwable -> L99
            com.ss.android.ugc.aweme.ruler_adapter_impl.WriteSettingsToLocalTask$run$1$2$1$1 r0 = (com.ss.android.ugc.aweme.ruler_adapter_impl.WriteSettingsToLocalTask$run$1$2$1$1) r0     // Catch: java.lang.Throwable -> L99
            X.C717902kQ.LIZJ(r5, r0)     // Catch: java.lang.Throwable -> L99
            com.ss.android.ugc.aweme.ruler_adapter_impl.SettingsAndLocalStrategyProvider r0 = com.ss.android.ugc.aweme.ruler_adapter_impl.SettingsAndLocalStrategyProvider.LIZ     // Catch: java.lang.Throwable -> L99
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ruler_adapter_impl.SettingsAndLocalStrategyProvider.LIZIZ     // Catch: java.lang.Throwable -> L99
            java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Throwable -> L99
            X.02lP r2 = (X.InterfaceC724002lP) r2     // Catch: java.lang.Throwable -> L99
            if (r2 == 0) goto L90
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Throwable -> L99
            if (r1 != 0) goto L8b
            java.lang.String r1 = ""
        L8b:
            java.lang.String r0 = "content"
            r2.putString(r0, r1)     // Catch: java.lang.Throwable -> L99
        L90:
            com.bytedance.ruler.strategy.StrategyCenter.LIZLLL()     // Catch: java.lang.Throwable -> L99
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L99
        L95:
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L99
            goto Lad
        L99:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.rul.wri1"
            java.lang.String r2 = "ru"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lb5
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> Lb5
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb5
        Lad:
            android.os.SystemClock.currentThreadTimeMillis()     // Catch: java.lang.Throwable -> Lb5
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb5
            monitor-exit(r7)
            return
        Lb5:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ruler_adapter_impl.WriteSettingsToLocalTask.run(android.content.Context):void");
    }
}
