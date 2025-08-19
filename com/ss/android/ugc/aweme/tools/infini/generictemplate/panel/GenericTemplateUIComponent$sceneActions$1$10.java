package com.ss.android.ugc.aweme.tools.infini.generictemplate.panel;

import X.C1373030lj0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class GenericTemplateUIComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public GenericTemplateUIComponent$sceneActions$1$10(Object obj) {
        super(1, obj, GenericTemplateUIComponent.class, "onUserTouchProgress", "onUserTouchProgress(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        GenericTemplateUIComponent genericTemplateUIComponent = (GenericTemplateUIComponent) this.receiver;
        genericTemplateUIComponent.getClass();
        if (z) {
            genericTemplateUIComponent.setState(AFLambdaS375S0000000_18.get$arr$(246));
            genericTemplateUIComponent.ik().mj(C1373030lj0.LIZIZ);
        } else {
            genericTemplateUIComponent.setState(AFLambdaS375S0000000_18.get$arr$(247));
            genericTemplateUIComponent.ik().rW(C1373030lj0.LIZIZ);
        }
    }
}
