package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C1371900lhB;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Boolean> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$4(Object obj) {
        super(0, obj, NewInfiniSubtitleViewComponent.class, "switchPlayState", "switchPlayState()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        if (newInfiniSubtitleViewComponent.O0().isPlaying()) {
            newInfiniSubtitleViewComponent.O0().mj(C1371900lhB.LIZIZ);
            newInfiniSubtitleViewComponent.X0("pause");
            newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(401));
            z = false;
        } else {
            newInfiniSubtitleViewComponent.Z0();
            newInfiniSubtitleViewComponent.X0("play");
            newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(402));
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
