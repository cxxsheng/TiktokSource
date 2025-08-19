package com.ss.android.ugc.aweme.tools.infini.imageadjust;

import X.C2182821AOf;
import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniImageAdjustComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<C2182821AOf, Unit> {
    public InfiniImageAdjustComponent$sceneActions$1$3(Object obj) {
        super(1, obj, InfiniImageAdjustComponent.class, "changeDisplayParams", "changeDisplayParams(Lcom/ss/android/ugc/aweme/tools/infini/imageadjust/InfiniImageAdjustStates$DisplayParams;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2182821AOf c2182821AOf) {
        invoke2(c2182821AOf);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2182821AOf c2182821AOf) {
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        uIStateComponent.setState(new ALambdaS902S0100000_18(c2182821AOf, 672));
    }
}
