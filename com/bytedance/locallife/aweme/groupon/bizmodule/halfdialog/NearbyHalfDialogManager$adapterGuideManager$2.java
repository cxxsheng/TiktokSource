package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C980750bWI;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes16.dex */
public /* synthetic */ class NearbyHalfDialogManager$adapterGuideManager$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public NearbyHalfDialogManager$adapterGuideManager$2(Object obj) {
        super(0, obj, C980750bWI.class, "hideDialog", "hideDialog()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((C980750bWI) this.receiver).a.setValue(Boolean.FALSE);
    }
}
