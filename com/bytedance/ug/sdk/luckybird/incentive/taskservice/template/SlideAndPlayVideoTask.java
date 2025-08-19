package com.bytedance.ug.sdk.luckybird.incentive.taskservice.template;

import X.C1137170faa;
import X.C1137200fad;
import X.C1137210fae;
import X.C1137290fam;
import X.InterfaceC1136370fZI;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayBehaviorEvent;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SlideAndPlayVideoTask extends PlayVideoTask {
    public final Function1<LuckyVideoPlayBehaviorEvent, Unit> LJIIJJI;

    @Override // com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask
    public final JsonObject LJIIJJI() {
        JsonObject jsonObjectLJIIJJI = super.LJIIJJI();
        jsonObjectLJIIJJI.addProperty("is_slide_video_task", Boolean.TRUE);
        return jsonObjectLJIIJJI;
    }

    @Override // com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask, X.AbstractC1137330faq, com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask
    public final void release() {
        InterfaceC1136370fZI interfaceC1136370fZILIZJ;
        super.release();
        C1137200fad c1137200fad = C1137210fae.LIZIZ;
        if (c1137200fad != null && (interfaceC1136370fZILIZJ = c1137200fad.LIZJ()) != null) {
            interfaceC1136370fZILIZJ.LIZ(this.LJIIJJI);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideAndPlayVideoTask(C1137290fam taskData) {
        super(taskData);
        Intrinsics.checkNotNullParameter(taskData, "taskData");
        this.LJIIJJI = new ALambdaS498S0200000_25(taskData, this, 9);
    }

    @Override // com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask, X.InterfaceC1137480fb5
    public final void LJIIIIZZ(IBaseTask.STATUS status) {
        InterfaceC1136370fZI interfaceC1136370fZILIZJ;
        Intrinsics.checkNotNullParameter(status, "status");
        super.LJIIIIZZ(status);
        if (status == IBaseTask.STATUS.RUNNING) {
            C1137170faa.LIZ(3, "SlideVideoTask", "initSlideListener");
            C1137200fad c1137200fad = C1137210fae.LIZIZ;
            if (c1137200fad != null && (interfaceC1136370fZILIZJ = c1137200fad.LIZJ()) != null) {
                interfaceC1136370fZILIZJ.LJFF(this.LJIIJJI);
            }
        }
    }
}
