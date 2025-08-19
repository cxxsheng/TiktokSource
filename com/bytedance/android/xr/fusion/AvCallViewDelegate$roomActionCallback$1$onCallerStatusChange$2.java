package com.bytedance.android.xr.fusion;

import X.InterfaceC1812020x93;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class AvCallViewDelegate$roomActionCallback$1$onCallerStatusChange$2 extends FunctionReferenceImpl implements Function1<View, Unit> {
    public AvCallViewDelegate$roomActionCallback$1$onCallerStatusChange$2(Object obj) {
        super(1, obj, InterfaceC1812020x93.class, "onInputInviteClick", "onInputInviteClick(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InterfaceC1812020x93) this.receiver).LJIILJJIL(p0);
    }
}
