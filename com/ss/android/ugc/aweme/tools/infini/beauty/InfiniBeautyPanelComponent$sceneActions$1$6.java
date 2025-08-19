package com.ss.android.ugc.aweme.tools.infini.beauty;

import X.C1391680mD5;
import X.InterfaceC1391590mCw;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBeautyPanelComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<C1391680mD5, Unit> {
    public InfiniBeautyPanelComponent$sceneActions$1$6(Object obj) {
        super(1, obj, InfiniBeautyPanelComponent.class, "selectCategory", "selectCategory(Lcom/ss/android/ugc/aweme/data/CXCategoryBeauty;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1391680mD5 c1391680mD5) {
        invoke2(c1391680mD5);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1391680mD5 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniBeautyPanelComponent infiniBeautyPanelComponent = (InfiniBeautyPanelComponent) this.receiver;
        infiniBeautyPanelComponent.getClass();
        if (BeautyArchitectureTransformation.LIZ()) {
            infiniBeautyPanelComponent.u0().LIZJ().LIZLLL(p0.LIZ.LIZIZ);
        } else {
            ((InterfaceC1391590mCw) infiniBeautyPanelComponent.o.getValue()).i6(p0.LIZ.LIZIZ);
        }
    }
}
