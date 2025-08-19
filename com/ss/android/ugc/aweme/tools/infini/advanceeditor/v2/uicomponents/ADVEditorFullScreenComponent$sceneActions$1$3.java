package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C1373030lj0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorFullScreenComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public ADVEditorFullScreenComponent$sceneActions$1$3(Object obj) {
        super(1, obj, ADVEditorFullScreenComponent.class, "onUserTouchProgress", "onUserTouchProgress(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ADVEditorFullScreenComponent aDVEditorFullScreenComponent = (ADVEditorFullScreenComponent) this.receiver;
        aDVEditorFullScreenComponent.getClass();
        if (z) {
            aDVEditorFullScreenComponent.setState(AFLambdaS373S0000000_17.get$arr$(117));
            aDVEditorFullScreenComponent.s0().mj(C1373030lj0.LIZIZ);
        } else {
            aDVEditorFullScreenComponent.setState(AFLambdaS373S0000000_17.get$arr$(118));
            aDVEditorFullScreenComponent.s0().rW(C1373030lj0.LIZIZ);
        }
    }
}
