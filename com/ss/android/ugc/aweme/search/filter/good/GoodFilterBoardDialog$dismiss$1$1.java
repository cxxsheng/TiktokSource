package com.ss.android.ugc.aweme.search.filter.good;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes20.dex */
public /* synthetic */ class GoodFilterBoardDialog$dismiss$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public GoodFilterBoardDialog$dismiss$1$1(Object obj) {
        super(0, obj, GoodFilterBoardDialog.class, "internalDismiss", "internalDismiss()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((GoodFilterBoardDialog) this.receiver).internalDismiss();
    }
}
