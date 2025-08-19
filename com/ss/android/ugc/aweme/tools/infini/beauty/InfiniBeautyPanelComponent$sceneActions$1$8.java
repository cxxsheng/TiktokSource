package com.ss.android.ugc.aweme.tools.infini.beauty;

import X.C1391640mD1;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniBeautyPanelComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function1<C1391640mD1, Unit> {
    public InfiniBeautyPanelComponent$sceneActions$1$8(Object obj) {
        super(1, obj, InfiniBeautyPanelComponent.class, "showItem", "showItem(Lcom/ss/android/ugc/aweme/data/CXItemBeauty;)V", 0);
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
        if (p0.LJIIZILJ() && !p0.LJIILIIL() && !p0.LJIILLIIL() && !p0.LJ.LJI) {
            if (BeautyArchitectureTransformation.LIZ()) {
                infiniBeautyPanelComponent.bM0().LIZIZ(p0);
            } else {
                InfiniBeautyMobHelper.LJIILLIIL(p0, infiniBeautyPanelComponent.getCreationData());
            }
            p0.LJ.LJI = true;
        }
    }
}
