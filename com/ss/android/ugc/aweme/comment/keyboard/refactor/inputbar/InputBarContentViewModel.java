package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar;

import X.C08TW;
import X.C1055690dTA;
import X.C961860b1p;
import X.InterfaceC1036970cyy;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InputBarContentViewModel extends StateViewModel<C961860b1p> implements InterfaceC1036970cyy {
    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1036970cyy
    public final void Fm0() {
        oL();
    }

    @Override // X.InterfaceC1036970cyy
    public final void oL() {
        ll1(AFLambdaS381S0000000_23.get$arr$(189));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputBarContentViewModel(C1055690dTA inputContext, C961860b1p initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
    }
}
