package com.bytedance.ug.sdk.luckybird.incentive.taskservice.template;

import X.AbstractC1137430fb0;
import X.C1137200fad;
import X.C1137210fae;
import X.C1137290fam;
import X.InterfaceC1136370fZI;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayBehaviorEvent;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PlayCompletedVideoTask extends AbstractC1137430fb0 {
    public final Function1<LuckyVideoPlayBehaviorEvent, Unit> LJ;

    @Override // X.InterfaceC1137480fb5
    public final void LIZIZ(C1137290fam c1137290fam) {
    }

    @Override // X.AbstractC1137330faq, com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask
    public final void release() {
        InterfaceC1136370fZI interfaceC1136370fZILIZJ;
        super.release();
        C1137200fad c1137200fad = C1137210fae.LIZIZ;
        if (c1137200fad != null && (interfaceC1136370fZILIZJ = c1137200fad.LIZJ()) != null) {
            interfaceC1136370fZILIZJ.LIZ(this.LJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayCompletedVideoTask(C1137290fam taskData) {
        super(taskData);
        Intrinsics.checkNotNullParameter(taskData, "taskData");
        this.LJ = new ALambdaS909S0100000_25(this, 36);
    }

    @Override // X.InterfaceC1137480fb5
    public final void LJIIIIZZ(IBaseTask.STATUS status) {
        C1137200fad c1137200fad;
        InterfaceC1136370fZI interfaceC1136370fZILIZJ;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == IBaseTask.STATUS.RUNNING && (c1137200fad = C1137210fae.LIZIZ) != null && (interfaceC1136370fZILIZJ = c1137200fad.LIZJ()) != null) {
            interfaceC1136370fZILIZJ.LJFF(this.LJ);
        }
    }
}
