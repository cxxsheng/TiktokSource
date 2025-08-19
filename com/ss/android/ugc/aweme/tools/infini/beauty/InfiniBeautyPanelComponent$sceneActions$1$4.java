package com.ss.android.ugc.aweme.tools.infini.beauty;

import X.InterfaceC1391590mCw;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBeautyPanelComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniBeautyPanelComponent$sceneActions$1$4(Object obj) {
        super(1, obj, InfiniBeautyPanelComponent.class, "compare", "compare(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniBeautyPanelComponent infiniBeautyPanelComponent = (InfiniBeautyPanelComponent) this.receiver;
        infiniBeautyPanelComponent.getClass();
        if (BeautyArchitectureTransformation.LIZ()) {
            infiniBeautyPanelComponent.u0().LIZJ().LIZIZ(z);
        } else {
            ((InterfaceC1391590mCw) infiniBeautyPanelComponent.o.getValue()).ti(z);
        }
    }
}
