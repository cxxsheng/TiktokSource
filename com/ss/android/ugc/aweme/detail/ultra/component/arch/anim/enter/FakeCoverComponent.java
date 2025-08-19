package com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.enter;

import X.C0LOB;
import X.C1681590tkg;
import X.C2029707qW;
import com.ss.android.ugc.aweme.detail.widget.FakeCoverTransitionView;
import com.ss.android.ugc.aweme.detail.widget.HideReason;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FakeCoverComponent extends C0LOB {
    public final Lazy b = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 195));
    public final Lazy c = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 194));

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        FakeCoverTransitionView fakeCoverTransitionView = (FakeCoverTransitionView) this.c.getValue();
        if (fakeCoverTransitionView != null) {
            fakeCoverTransitionView.c = C2029707qW.LIZ(LJIILL().getActivity());
            FakeCoverTransitionView fakeCoverTransitionView2 = (FakeCoverTransitionView) this.c.getValue();
            if (fakeCoverTransitionView2 != null) {
                fakeCoverTransitionView2.LIZ(LJIILL().LJJIL());
            }
        }
    }

    @Override // X.C0LOB
    public final void LJIJ(C1681590tkg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        FakeCoverTransitionView fakeCoverTransitionView = (FakeCoverTransitionView) this.c.getValue();
        if (fakeCoverTransitionView != null) {
            fakeCoverTransitionView.LIZIZ(HideReason.FIRST_FRAME);
        }
    }
}
