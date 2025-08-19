package com.bytedance.creativex.recorder.beauty;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class RecordBeautyPanelComponent$beautyPanelShow$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public RecordBeautyPanelComponent$beautyPanelShow$1(Object obj) {
        super(1, obj, RecordBeautyPanelComponent.class, "onPanelShowStateChange", "onPanelShowStateChange(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((RecordBeautyPanelComponent) this.receiver).i.setValue(Boolean.valueOf(z));
    }
}
