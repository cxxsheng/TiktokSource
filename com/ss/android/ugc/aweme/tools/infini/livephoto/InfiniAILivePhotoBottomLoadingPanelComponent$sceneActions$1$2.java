package com.ss.android.ugc.aweme.tools.infini.livephoto;

import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S0001000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class InfiniAILivePhotoBottomLoadingPanelComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public InfiniAILivePhotoBottomLoadingPanelComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InfiniAILivePhotoBottomLoadingPanelComponent.class, "updateProgress", "updateProgress(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        uIStateComponent.setState(new ALambdaS24S0001000_9(i, 15));
    }
}
