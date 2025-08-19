package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$64 extends FunctionReferenceImpl implements Function1<SlotsType, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$64(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "changeSlotsType", "changeSlotsType(Lcom/ss/android/ugc/aweme/tools/infini/subtitle/ui/v2/SlotsType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SlotsType slotsType) {
        invoke2(slotsType);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SlotsType p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        uIStateComponent.setState(new ALambdaS913S0100000_29(p0, 1062));
    }
}
