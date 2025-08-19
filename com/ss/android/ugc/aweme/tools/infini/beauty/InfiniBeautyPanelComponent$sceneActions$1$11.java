package com.ss.android.ugc.aweme.tools.infini.beauty;

import X.C1373590lju;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBeautyPanelComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniBeautyPanelComponent$sceneActions$1$11(Object obj) {
        super(1, obj, InfiniBeautyPanelComponent.class, "dealTouchProgress", "dealTouchProgress(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniBeautyPanelComponent infiniBeautyPanelComponent = (InfiniBeautyPanelComponent) this.receiver;
        infiniBeautyPanelComponent.getClass();
        if (z) {
            infiniBeautyPanelComponent.setState(AFLambdaS387S0000000_29.get$arr$(253));
            infiniBeautyPanelComponent.ik().mj(C1373590lju.LIZIZ);
        } else {
            infiniBeautyPanelComponent.setState(AFLambdaS387S0000000_29.get$arr$(254));
        }
    }
}
