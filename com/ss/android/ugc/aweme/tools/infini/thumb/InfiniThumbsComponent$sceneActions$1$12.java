package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEnterMethod;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniVideoTransNoteData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniThumbsComponent$sceneActions$1$12 extends FunctionReferenceImpl implements Function1<InterfaceC741680SwN, Unit> {
    public InfiniThumbsComponent$sceneActions$1$12(Object obj) {
        super(1, obj, InfiniThumbsComponent.class, "onSelectFrameBubbleClick", "onSelectFrameBubbleClick(Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC741680SwN interfaceC741680SwN) {
        invoke2(interfaceC741680SwN);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC741680SwN p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniThumbsComponent infiniThumbsComponent = (InfiniThumbsComponent) this.receiver;
        infiniThumbsComponent.getClass();
        InfiniVideoTransNoteData videoTransNoteData = p0.getData().getVideoTransNoteData();
        if (videoTransNoteData != null && videoTransNoteData.getFrameTimeInVideo() != null) {
            CreativeMonitorExperiment.LJII("click_select_frame", new ALambdaS902S0100000_18(infiniThumbsComponent, 791));
            infiniThumbsComponent.N0(p0.getData().getVideoTransNoteData(), InfiniSelectFrameEnterMethod.CHOOSE_FRAME_BY_BUBBLE, 10104);
        }
    }
}
