package com.ss.android.ugc.aweme.tools.infini.cover.text;

import X.InterfaceC766270Tuw;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTextRootComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public CoverTextRootComponent$sceneActions$1$5(Object obj) {
        super(1, obj, CoverTextRootComponent.class, "showOrHideShadow", "showOrHideShadow(Z)V", 0);
    }

    public final void invoke(boolean z) {
        InterfaceC766270Tuw interfaceC766270TuwX0 = ((CoverTextRootComponent) this.receiver).x0();
        if (interfaceC766270TuwX0 != null) {
            interfaceC766270TuwX0.ih1(z);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
