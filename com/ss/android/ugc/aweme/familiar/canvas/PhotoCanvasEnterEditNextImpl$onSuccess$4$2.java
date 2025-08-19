package com.ss.android.ugc.aweme.familiar.canvas;

import X.InterfaceC692890Qzs;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class PhotoCanvasEnterEditNextImpl$onSuccess$4$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public PhotoCanvasEnterEditNextImpl$onSuccess$4$2(Object obj) {
        super(1, obj, InterfaceC692890Qzs.class, "changeLoadingStatus", "changeLoadingStatus(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((InterfaceC692890Qzs) this.receiver).ng1(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
