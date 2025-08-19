package com.ss.android.ugc.aweme.task.commontask.videotask.rule.api;

import X.C1106370emu;
import X.InterfaceC1102410egW;
import X.InterfaceC1104090ejE;
import X.InterfaceC784100Uib;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TestDelegate implements InterfaceC1104090ejE {
    public static final C1106370emu Companion = new Object() { // from class: X.0emu
    };

    @Override // X.InterfaceC1104090ejE
    public void onTriggerDateUpdate(Object obj) {
    }

    @Override // X.InterfaceC1104090ejE
    public void onEnterScene() {
        ALog.i("TestView", "onEnterScene");
    }

    @Override // X.InterfaceC1104090ejE
    public void onExitScene() {
        ALog.i("TestView", "onExitScene");
    }

    @Override // X.InterfaceC1104090ejE
    public void onFinish() {
        ALog.i("TestView", "onFinish");
    }

    @Override // X.InterfaceC1104090ejE
    public void onPause() {
        ALog.i("TestView", "onPause");
    }

    @Override // X.InterfaceC1104090ejE
    public void onStart() {
        ALog.i("TestView", "onStart");
    }

    @Override // X.InterfaceC1104090ejE
    public void onCreate(InterfaceC1102410egW task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ALog.i("TestView", "onCreate");
        TaskServiceImpl.LJJII().LJIIJJI(task, new InterfaceC784100Uib() { // from class: X.0efV
            @Override // X.InterfaceC784100Uib
            public final void LIZ(ITask.State originState, ITask.State destState) {
                Intrinsics.checkNotNullParameter(originState, "originState");
                Intrinsics.checkNotNullParameter(destState, "destState");
                int[] iArr = C1101770efU.LIZ;
                destState.ordinal();
            }
        });
        task.LJIIIIZZ();
    }

    @Override // X.InterfaceC1104090ejE
    public void onUpdateProgress(long j, long j2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateProgress,pass:");
        sb.append(j);
        sb.append(",total:");
        sb.append(j2);
        ALog.i("TestView", StringBuilderCache.release(sb));
    }
}
