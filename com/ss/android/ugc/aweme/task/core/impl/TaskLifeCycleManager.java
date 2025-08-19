package com.ss.android.ugc.aweme.task.core.impl;

import X.InterfaceC1102450ega;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS144S0400000_25;

/* loaded from: classes19.dex */
public final class TaskLifeCycleManager {
    public final HashMap<ITask, ArrayList<InterfaceC1102450ega>> LIZ = new HashMap<>();
    public final ITask.Lifecycle[][] LIZIZ;

    public TaskLifeCycleManager() {
        ITask.Lifecycle lifecycle = ITask.Lifecycle.EXPIRED;
        this.LIZIZ = new ITask.Lifecycle[][]{new ITask.Lifecycle[]{ITask.Lifecycle.ACTIVE, lifecycle}, new ITask.Lifecycle[]{lifecycle}};
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049 A[Catch: all -> 0x0073, TryCatch #0 {, blocks: (B:4:0x000d, B:6:0x0014, B:9:0x002b, B:15:0x003c, B:17:0x0041, B:18:0x0043, B:20:0x0049, B:22:0x0053, B:21:0x0050), top: B:28:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x000d, B:6:0x0014, B:9:0x002b, B:15:0x003c, B:17:0x0041, B:18:0x0043, B:20:0x0049, B:22:0x0053, B:21:0x0050), top: B:28:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.task.core.api.ITask r8, com.ss.android.ugc.aweme.task.core.api.ITask.Lifecycle r9) {
        /*
            r7 = this;
            java.lang.String r0 = "task"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "destLifecycle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.task.core.api.ITask$Lifecycle[][] r3 = r7.LIZIZ
            monitor-enter(r3)
            com.ss.android.ugc.aweme.task.core.api.ITask$Lifecycle r5 = r8.LIZ()     // Catch: java.lang.Throwable -> L73
            r6 = 1
            if (r5 != r9) goto L2b
            java.lang.String r2 = "TaskLifeCycleManager"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = "origin lifecycle equals dest lifecycle, ignore "
            r1.append(r0)     // Catch: java.lang.Throwable -> L73
            r1.append(r5)     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L73
            com.ss.android.agilelogger.ALog.d(r2, r0)     // Catch: java.lang.Throwable -> L73
            monitor-exit(r3)
            return r6
        L2b:
            int[] r1 = X.C1102430egY.LIZ     // Catch: java.lang.Throwable -> L73
            int r0 = r5.ordinal()     // Catch: java.lang.Throwable -> L73
            r1 = r1[r0]     // Catch: java.lang.Throwable -> L73
            r4 = 0
            if (r1 == r6) goto L3b
            r0 = 2
            if (r1 != r0) goto L50
            r2 = 1
            goto L3c
        L3b:
            r2 = 0
        L3c:
            com.ss.android.ugc.aweme.task.core.api.ITask$Lifecycle[][] r1 = r7.LIZIZ     // Catch: java.lang.Throwable -> L73
            int r0 = r1.length     // Catch: java.lang.Throwable -> L73
            if (r2 >= r0) goto L50
            r0 = r1[r2]     // Catch: java.lang.Throwable -> L73
        L43:
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r9)     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L53
            r8.LJ(r9)     // Catch: java.lang.Throwable -> L73
            r7.LIZIZ(r8, r5, r9)     // Catch: java.lang.Throwable -> L73
            goto L71
        L50:
            com.ss.android.ugc.aweme.task.core.api.ITask$Lifecycle[] r0 = new com.ss.android.ugc.aweme.task.core.api.ITask.Lifecycle[r4]     // Catch: java.lang.Throwable -> L73
            goto L43
        L53:
            java.lang.String r2 = "TaskLifeCycleManager"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = "illegal lifecycle change from "
            r1.append(r0)     // Catch: java.lang.Throwable -> L73
            r1.append(r5)     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = " -> "
            r1.append(r0)     // Catch: java.lang.Throwable -> L73
            r1.append(r9)     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L73
            com.ss.android.agilelogger.ALog.w(r2, r0)     // Catch: java.lang.Throwable -> L73
            r6 = 0
        L71:
            monitor-exit(r3)
            return r6
        L73:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.core.impl.TaskLifeCycleManager.LIZ(com.ss.android.ugc.aweme.task.core.api.ITask, com.ss.android.ugc.aweme.task.core.api.ITask$Lifecycle):boolean");
    }

    public final void LIZIZ(ITask iTask, ITask.Lifecycle lifecycle, ITask.Lifecycle lifecycle2) {
        ArrayList arrayList;
        synchronized (this.LIZ) {
            ArrayList<InterfaceC1102450ega> arrayList2 = this.LIZ.get(iTask);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            arrayList = new ArrayList(arrayList2);
        }
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS144S0400000_25 aLambdaS144S0400000_25 = new ALambdaS144S0400000_25(iTask, (ITask) lifecycle, lifecycle2, (ITask.Lifecycle) arrayList, (ArrayList<InterfaceC1102450ega>) 5);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS144S0400000_25);
    }
}
