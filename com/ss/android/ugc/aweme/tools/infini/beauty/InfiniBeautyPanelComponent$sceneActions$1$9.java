package com.ss.android.ugc.aweme.tools.infini.beauty;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBeautyPanelComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniBeautyPanelComponent$sceneActions$1$9(Object obj) {
        super(1, obj, InfiniBeautyPanelComponent.class, "dealSeekBarShowOrHide", "dealSeekBarShowOrHide(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniBeautyPanelComponent infiniBeautyPanelComponent = (InfiniBeautyPanelComponent) this.receiver;
        if (infiniBeautyPanelComponent.v != z) {
            infiniBeautyPanelComponent.v = z;
            infiniBeautyPanelComponent.D0();
        }
    }
}
