package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C1371900lhB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$5(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "onUserTouchProgress", "onUserTouchProgress(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        if (z) {
            newInfiniSubtitleViewComponent.i = newInfiniSubtitleViewComponent.O0().isPlaying();
            newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(373));
            newInfiniSubtitleViewComponent.O0().mj(C1371900lhB.LIZIZ);
        } else {
            newInfiniSubtitleViewComponent.getClass();
            newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(374));
            if (!newInfiniSubtitleViewComponent.i) {
                return;
            }
            newInfiniSubtitleViewComponent.Z0();
        }
    }
}
