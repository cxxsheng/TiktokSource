package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes29.dex */
public /* synthetic */ class PkCellUI$onCreateView$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public PkCellUI$onCreateView$1$1(Object obj) {
        super(0, obj, PkCellUI.class, "onPKClick", "onPKClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((PkCellUI) this.receiver).onPKClick();
    }
}
