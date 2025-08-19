package com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar;

import X.C08TW;
import X.C1037450czk;
import X.C1037630d02;
import X.C1038620d1d;
import X.C1047690dGG;
import X.C1047950dGg;
import X.C1057430dVy;
import X.InterfaceC1037470czm;
import X.InterfaceC1037640d03;
import kotlin.jvm.internal.ALambdaS38S0001000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentInputBarViewModel extends C1038620d1d<C1037630d02> implements InterfaceC1037640d03 {
    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        if (!C1037450czk.LIZ) {
            return null;
        }
        return this;
    }

    @Override // X.InterfaceC1037640d03
    public final void Df(int i) {
        ll1(new ALambdaS38S0001000_24(0, 5));
    }

    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1047950dGg) {
            kl1(event);
        } else {
            if (!(event instanceof C1057430dVy)) {
                return;
            }
            kl1(event);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentInputBarViewModel(C1047690dGG cmtContext, C1037630d02 initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
    }
}
