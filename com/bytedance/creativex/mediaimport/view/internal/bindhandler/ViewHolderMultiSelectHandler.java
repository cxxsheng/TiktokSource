package com.bytedance.creativex.mediaimport.view.internal.bindhandler;

import X.C0U20;
import X.C1FV6;
import X.C1FVM;
import X.InterfaceC547080LQx;
import X.InterfaceC568000M9j;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class ViewHolderMultiSelectHandler<DATA> implements C1FV6<DATA, C1FVM>, InterfaceC547080LQx<DATA> {
    public final View a;
    public final Lazy b;

    public ViewHolderMultiSelectHandler(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50((ViewHolderMultiSelectHandler) this, 78));
    }

    @Override // X.C1FV6
    public final void LIZ(int i, InterfaceC568000M9j interfaceC568000M9j, Object obj) {
        C1FVM state = (C1FVM) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        C0U20.LIZIZ((View) this.b.getValue(), state.LJFF());
    }
}
