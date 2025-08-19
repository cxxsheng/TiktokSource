package com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity;

import android.view.animation.Animation;
import android.widget.LinearLayout;

/* loaded from: classes36.dex */
public final class u implements Animation.AnimationListener {
    public final /* synthetic */ LinearLayout a;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    public u(LinearLayout linearLayout) {
        this.a = linearLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }
}
