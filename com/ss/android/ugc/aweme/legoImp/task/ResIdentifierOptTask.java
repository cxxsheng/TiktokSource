package com.ss.android.ugc.aweme.legoImp.task;

import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes17.dex */
public class ResIdentifierOptTask implements LegoTask {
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

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(android.content.Context r12) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r11 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ResIdentifierCallAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            X.C822170W6y.LIZ = r0
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.experiment.ResIdentifierOptAB.LIZIZ
            java.lang.Object r0 = r1.getValue()
            X.0WjO r0 = (X.C835550WjO) r0
            boolean r0 = r0.LIZ()
            r8 = 1
            r7 = 0
            if (r0 == 0) goto L72
            java.lang.Object r0 = r1.getValue()
            X.0WjO r0 = (X.C835550WjO) r0
            java.lang.String[] r6 = r0.LIZIZ()
            if (r6 == 0) goto L72
            int r0 = r6.length
            if (r0 == 0) goto L72
            int r0 = r6.length
            int r0 = r0 % 3
            if (r0 != 0) goto L72
            java.lang.System.currentTimeMillis()
            java.lang.String r5 = r12.getPackageName()
            r4 = 0
        L3a:
            int r0 = r6.length
            if (r4 >= r0) goto L70
            r3 = r6[r4]
            int r1 = r4 + 2
            r0 = r6[r1]
            int r0 = r0.length()
            if (r0 != r8) goto L6d
            r2 = r5
        L4a:
            java.util.Map<java.lang.String, X.0W6z> r1 = X.C822170W6y.LIZLLL
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r0 = r1.get(r2)
            X.0W6z r0 = (X.C822180W6z) r0
            if (r0 != 0) goto L5e
            X.0W6z r0 = new X.0W6z
            r0.<init>()
            r1.put(r2, r0)
        L5e:
            X.0W6Z r1 = new X.0W6Z
            r1.<init>()
            java.util.Map<java.lang.String, X.0W6Z> r0 = r0.LIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r3, r1)
            int r4 = r4 + 3
            goto L3a
        L6d:
            r2 = r6[r1]
            goto L4a
        L70:
            X.C822170W6y.LIZJ = r8
        L72:
            boolean r0 = X.C822170W6y.LIZJ
            if (r0 == 0) goto Le6
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.experiment.ResIdentifierOptAB.LIZIZ
            java.lang.Object r0 = r1.getValue()
            X.0WjO r0 = (X.C835550WjO) r0
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto Le6
            java.lang.Object r0 = r1.getValue()
            X.0WjO r0 = (X.C835550WjO) r0
            java.lang.String[] r6 = r0.LIZLLL()
            if (r6 == 0) goto Le6
            int r0 = r6.length
            if (r0 == 0) goto Le6
            int r0 = r6.length
            int r0 = r0 % 3
            if (r0 != 0) goto Le6
            java.lang.String r10 = r12.getPackageName()
            android.content.res.Resources r5 = r12.getResources()
            android.content.res.AssetManager r4 = r5.getAssets()
            java.lang.System.currentTimeMillis()
        La7:
            int r0 = r6.length
            if (r7 >= r0) goto Le6
            int r1 = r7 + 2
            r0 = r6[r1]
            int r0 = r0.length()
            if (r0 != r8) goto Le3
            r9 = r10
        Lb5:
            r0 = r6[r7]
            int r3 = r7 + 1
            X.0W6Z r2 = X.C822170W6y.LIZ(r0, r9)
            if (r2 == 0) goto Ld4
            boolean r0 = X.C822170W6y.LIZ
            if (r0 == 0) goto Ld7
            if (r4 == 0) goto Ld7
            r1 = r6[r7]
            r0 = r6[r3]
            int r1 = X.C822170W6y.LIZJ(r4, r1, r0, r9)
            boolean r0 = X.C822170W6y.LIZ
            if (r0 == 0) goto Ld7
            r2.LIZ(r1)
        Ld4:
            int r7 = r7 + 3
            goto La7
        Ld7:
            r1 = r6[r7]
            r0 = r6[r3]
            int r0 = r5.getIdentifier(r1, r0, r9)
            r2.LIZ(r0)
            goto Ld4
        Le3:
            r9 = r6[r1]
            goto Lb5
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.ResIdentifierOptTask.run(android.content.Context):void");
    }
}
