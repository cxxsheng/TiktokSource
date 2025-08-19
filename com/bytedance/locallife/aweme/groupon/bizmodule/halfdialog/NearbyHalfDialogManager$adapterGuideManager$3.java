package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C980750bWI;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes16.dex */
public /* synthetic */ class NearbyHalfDialogManager$adapterGuideManager$3 extends FunctionReferenceImpl implements Function1<Boolean, Boolean> {
    public NearbyHalfDialogManager$adapterGuideManager$3(Object obj) {
        super(1, obj, C980750bWI.class, "isHideDialog", "isHideDialog(Z)Z", 0);
    }

    public final Boolean invoke(boolean z) {
        this.receiver.getClass();
        return Boolean.valueOf(!z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
        return invoke(bool.booleanValue());
    }
}
