package com.ss.android.ugc.aweme.transition.fragment;

import com.ss.android.ugc.aweme.transition.fragment.RelatedVideoTransitionFragmentV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* loaded from: classes37.dex */
public final class RelatedVideoTransitionFragmentV2$showAnim$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RelatedVideoTransitionFragmentV2 a;

    public RelatedVideoTransitionFragmentV2$showAnim$1(RelatedVideoTransitionFragmentV2 relatedVideoTransitionFragmentV2) {
        this.a = relatedVideoTransitionFragmentV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RelatedVideoTransitionFragmentV2.AsyncDialog asyncDialog = this.a.g;
        if (asyncDialog != null) {
            asyncDialog.performEnterTransition(new ALambdaS835S0100000_4(this.a, 708));
        }
    }
}
