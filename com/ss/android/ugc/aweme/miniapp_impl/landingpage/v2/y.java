package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class y implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MiniAppLandingPageActivityV2 a;

    public y(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.a = miniAppLandingPageActivityV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LandingPageNestedScrollView landingPageNestedScrollView = this.a.f;
        if (landingPageNestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            landingPageNestedScrollView = null;
        }
        landingPageNestedScrollView.scrollTo(0, 0);
    }
}
