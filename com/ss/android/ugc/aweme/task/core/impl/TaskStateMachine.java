package com.ss.android.ugc.aweme.task.core.impl;

import X.InterfaceC784100Uib;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS293S0300000_19;

/* loaded from: classes19.dex */
public final class TaskStateMachine {
    public final HashMap<ITask, ArrayList<InterfaceC784100Uib>> LIZ = new HashMap<>();
    public final ITask.State[][] LIZIZ;

    public TaskStateMachine() {
        ITask.State state = ITask.State.START;
        ITask.State state2 = ITask.State.ERROR;
        ITask.State state3 = ITask.State.RUNNING;
        ITask.State state4 = ITask.State.PAUSE;
        ITask.State state5 = ITask.State.STOP;
        ITask.State[] stateArr = {state3, state4, state5, state2};
        ITask.State state6 = ITask.State.FINISH;
        this.LIZIZ = new ITask.State[][]{new ITask.State[]{state, state2}, stateArr, new ITask.State[]{state4, state5, state6, state2}, new ITask.State[]{state3, state5, state2, state6}, new ITask.State[]{state, state2, state6}, new ITask.State[]{ITask.State.SUBMITTING, state2}, new ITask.State[]{ITask.State.SUBMITTED, state2}, new ITask.State[]{state2}};
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036 A[Catch: all -> 0x007b, TryCatch #0 {, blocks: (B:4:0x000d, B:6:0x0013, B:9:0x002a, B:10:0x0033, B:11:0x0036, B:12:0x0038, B:14:0x003e, B:26:0x005c, B:23:0x0054, B:25:0x0059), top: B:32:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059 A[Catch: all -> 0x007b, TryCatch #0 {, blocks: (B:4:0x000d, B:6:0x0013, B:9:0x002a, B:10:0x0033, B:11:0x0036, B:12:0x0038, B:14:0x003e, B:26:0x005c, B:23:0x0054, B:25:0x0059), top: B:32:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.task.core.api.ITask r7, com.ss.android.ugc.aweme.task.core.api.ITask.State r8) {
        /*
            r6 = this;
            java.lang.String r0 = "task"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "destState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.task.core.api.ITask$State[][] r4 = r6.LIZIZ
            monitor-enter(r4)
            com.ss.android.ugc.aweme.task.core.api.ITask$State r5 = r7.LJFF()     // Catch: java.lang.Throwable -> L7b
            if (r5 != r8) goto L2a
            java.lang.String r2 = "TaskStateMachine"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = "same state change, ignore "
            r1.append(r0)     // Catch: java.lang.Throwable -> L7b
            r1.append(r8)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L7b
            com.ss.android.agilelogger.ALog.d(r2, r0)     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r4)
            return
        L2a:
            int[] r1 = X.C1102180eg9.LIZ     // Catch: java.lang.Throwable -> L7b
            int r0 = r5.ordinal()     // Catch: java.lang.Throwable -> L7b
            r0 = r1[r0]     // Catch: java.lang.Throwable -> L7b
            r3 = 0
            switch(r0) {
                case 1: goto L45;
                case 2: goto L47;
                case 3: goto L49;
                case 4: goto L4b;
                case 5: goto L4d;
                case 6: goto L4f;
                case 7: goto L51;
                case 8: goto L53;
                default: goto L36;
            }     // Catch: java.lang.Throwable -> L7b
        L36:
            com.ss.android.ugc.aweme.task.core.api.ITask$State[] r0 = new com.ss.android.ugc.aweme.task.core.api.ITask.State[r3]     // Catch: java.lang.Throwable -> L7b
        L38:
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r8)     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L5c
            r7.LIZIZ(r8)     // Catch: java.lang.Throwable -> L7b
            r6.LIZIZ(r7, r5, r8)     // Catch: java.lang.Throwable -> L7b
            goto L79
        L45:
            r2 = 0
            goto L54
        L47:
            r2 = 1
            goto L54
        L49:
            r2 = 2
            goto L54
        L4b:
            r2 = 3
            goto L54
        L4d:
            r2 = 4
            goto L54
        L4f:
            r2 = 5
            goto L54
        L51:
            r2 = 6
            goto L54
        L53:
            r2 = 7
        L54:
            com.ss.android.ugc.aweme.task.core.api.ITask$State[][] r1 = r6.LIZIZ     // Catch: java.lang.Throwable -> L7b
            int r0 = r1.length     // Catch: java.lang.Throwable -> L7b
            if (r2 >= r0) goto L36
            r0 = r1[r2]     // Catch: java.lang.Throwable -> L7b
            goto L38
        L5c:
            java.lang.String r2 = "TaskStateMachine"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = "illegal state change from "
            r1.append(r0)     // Catch: java.lang.Throwable -> L7b
            r1.append(r5)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = " -> "
            r1.append(r0)     // Catch: java.lang.Throwable -> L7b
            r1.append(r8)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L7b
            com.ss.android.agilelogger.ALog.w(r2, r0)     // Catch: java.lang.Throwable -> L7b
        L79:
            monitor-exit(r4)
            return
        L7b:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.core.impl.TaskStateMachine.LIZ(com.ss.android.ugc.aweme.task.core.api.ITask, com.ss.android.ugc.aweme.task.core.api.ITask$State):void");
    }

    public final void LIZIZ(ITask iTask, ITask.State state, ITask.State state2) {
        ArrayList arrayList;
        synchronized (this.LIZ) {
            ArrayList<InterfaceC784100Uib> arrayList2 = this.LIZ.get(iTask);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            arrayList = new ArrayList(arrayList2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task ");
        sb.append(iTask);
        sb.append(" state change from ");
        sb.append(state);
        sb.append(" to ");
        sb.append(state2);
        ALog.d("TaskStateMachine", StringBuilderCache.release(sb));
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS293S0300000_19 aLambdaS293S0300000_19 = new ALambdaS293S0300000_19(arrayList, (ArrayList<InterfaceC784100Uib>) state, state2, (ITask.State) 13);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS293S0300000_19);
    }
}
