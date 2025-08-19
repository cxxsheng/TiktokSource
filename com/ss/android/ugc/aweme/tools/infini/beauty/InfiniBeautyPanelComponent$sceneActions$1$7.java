package com.ss.android.ugc.aweme.tools.infini.beauty;

import X.C1391640mD1;
import X.InterfaceC1391590mCw;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBeautyPanelComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function1<C1391640mD1, Unit> {
    public InfiniBeautyPanelComponent$sceneActions$1$7(Object obj) {
        super(1, obj, InfiniBeautyPanelComponent.class, "selectItem", "selectItem(Lcom/ss/android/ugc/aweme/data/CXItemBeauty;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1391640mD1 c1391640mD1) {
        invoke2(c1391640mD1);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1391640mD1 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniBeautyPanelComponent infiniBeautyPanelComponent = (InfiniBeautyPanelComponent) this.receiver;
        infiniBeautyPanelComponent.getClass();
        if (BeautyArchitectureTransformation.LIZ()) {
            infiniBeautyPanelComponent.u0().LIZJ().LIZLLL(p0.LJI());
            if (p0.LJIIZILJ() && !p0.LJIILIIL()) {
                if (p0.LJIILLIIL()) {
                    infiniBeautyPanelComponent.bM0().LIZJ(p0);
                    return;
                } else {
                    infiniBeautyPanelComponent.bM0().LJIJI(infiniBeautyPanelComponent.x0(), p0);
                    return;
                }
            }
            String parentId = p0.LIZ.getParentId();
            if (parentId != null && parentId.length() != 0) {
                infiniBeautyPanelComponent.bM0().LJIILLIIL(p0.LJ(infiniBeautyPanelComponent.x0()), p0);
                return;
            } else {
                infiniBeautyPanelComponent.bM0().LIZLLL(p0);
                return;
            }
        }
        ((InterfaceC1391590mCw) infiniBeautyPanelComponent.o.getValue()).i6(p0.LJI());
    }
}
