package com.ss.android.ugc.aweme.comment.keyboard.refactor.masktitle;

import X.C08TW;
import X.C1055690dTA;
import X.C961810b1k;
import X.InterfaceC1061180dc1;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import kotlin.jvm.internal.ALambdaS33S0010000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MaskTitleViewModel extends StateViewModel<C961810b1k> implements InterfaceC1061180dc1 {
    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1061180dc1
    public final void qB(boolean z) {
        ll1(new ALambdaS33S0010000_23(z, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskTitleViewModel(C1055690dTA inputContext, C961810b1k initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            StateViewModel.jl1(InterfaceC1061180dc1.class, this, fragment);
        }
    }
}
