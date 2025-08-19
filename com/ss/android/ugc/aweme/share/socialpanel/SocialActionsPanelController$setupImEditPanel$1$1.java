package com.ss.android.ugc.aweme.share.socialpanel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes18.dex */
public final /* synthetic */ class SocialActionsPanelController$setupImEditPanel$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public SocialActionsPanelController$setupImEditPanel$1$1(Object obj) {
        super(1, obj, SocialActionsPanelController.class, "shareProcedure", "shareProcedure(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((SocialActionsPanelController) this.receiver).shareProcedure(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
