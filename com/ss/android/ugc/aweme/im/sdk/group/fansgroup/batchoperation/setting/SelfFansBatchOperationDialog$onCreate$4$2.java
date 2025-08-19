package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class SelfFansBatchOperationDialog$onCreate$4$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public SelfFansBatchOperationDialog$onCreate$4$2(Object obj) {
        super(0, obj, SelfFansBatchOperationDialog.class, "onSelectStateChanged", "onSelectStateChanged()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((SelfFansBatchOperationDialog) this.receiver).onSelectStateChanged();
    }
}
