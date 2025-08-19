package com.ss.android.ugc.aweme.tools.infini.text;

import X.C0T61;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$8(Object obj) {
        super(0, obj, InfiniEditTextPanelTopAreaComponent.class, "onMentionClick", "onMentionClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniEditTextPanelTopAreaComponent infiniEditTextPanelTopAreaComponent = (InfiniEditTextPanelTopAreaComponent) this.receiver;
        CreativeMonitorExperiment.LJFF("click_at_entrance", C0T61.LIZJ(infiniEditTextPanelTopAreaComponent.getCreationData()), new ALambdaS900S0100000_16(infiniEditTextPanelTopAreaComponent, 1131));
    }
}
