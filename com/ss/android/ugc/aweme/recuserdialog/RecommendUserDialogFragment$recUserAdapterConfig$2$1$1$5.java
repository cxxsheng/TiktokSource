package com.ss.android.ugc.aweme.recuserdialog;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public /* synthetic */ class RecommendUserDialogFragment$recUserAdapterConfig$2$1$1$5 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public RecommendUserDialogFragment$recUserAdapterConfig$2$1$1$5(Object obj) {
        super(1, obj, RecommendUserDialogFragment.class, "interactActionPreventExit", "interactActionPreventExit(I)V", 0);
    }

    public final void invoke(int i) {
        ((RecommendUserDialogFragment) this.receiver).interactActionPreventExit(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
